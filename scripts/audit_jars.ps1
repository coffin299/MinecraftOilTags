# Read-only JAR audit for UniversalIngredientBridge
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem

$modsDir = 'C:\Users\coffi\AppData\Roaming\.minecraft\mods'
$outDir = 'C:\Users\coffi\cursor\MinecraftOilTags\audit_output'
New-Item -ItemType Directory -Force -Path $outDir | Out-Null

$jars = @(
  'FarmersDelight-1.21.1-1.3.4.jar',
  'croptopia-neoforge-1.21.1-4.2.4.jar',
  'BrewinAndChewin-neoforge-4.5.0+1.21.1.jar',
  'create-1.21.1-6.0.10.jar',
  'create_ratatouille-1.21.1-1.4.0.jar',
  'extradelight-2.6.6.jar',
  'bakeries-1.21.1-NeoForge-1.0.4.jar',
  'letsdo-bakery-neoforge-2.1.6.jar',
  'letsdo-farm_and_charm-neoforge-1.1.23.jar',
  'kaleidoscopecookery-1.4.1-neoforge+mc1.21.1.jar',
  'yeastnfeast-1.0.0-1.21.1+neoforge.jar',
  'culturaldelights-1.21.1-0.18.1.jar',
  'Caupona-1.21.1-0.5.6.jar',
  'Aquaculture-1.21.1-2.7.21.jar',
  'cookscollection-0.5.8.jar',
  'hearthandharvest-1.21.1-1.3.4.jar',
  'kaleidoscope_world_liquor-1.1.8-neoforge+1.21.1-feature.jar',
  'letsdo-herbalbrews-neoforge-1.1.3.jar'
)

$ingredientRe = '(?i)(oil|butter|flour|dough|salt|sugar|cheese|milk|egg|yeast|rice|vinegar|cooking_oil|olive|broth|beer|wine|juice|tea)'

function Get-TomlField($text, $field) {
  if ($text -match "(?m)^\s*$field\s*=\s*""([^""]+)""") { return $Matches[1] }
  if ($text -match "(?m)^\s*$field\s*=\s*'([^']+)'") { return $Matches[1] }
  return $null
}

function Read-ZipText($entry) {
  $sr = New-Object System.IO.StreamReader($entry.Open())
  try { return $sr.ReadToEnd() } finally { $sr.Close() }
}

function Categorize-ItemId($id) {
  $cats = @()
  $low = $id.ToLower()
  if ($low -match 'cooking_oil|vegetable_oil|sunflower_oil|canola|rapeseed|corn_oil|peanut_oil|sesame_oil|chili_oil|palm_oil') { $cats += 'cooking_oil/oil' }
  elseif ($low -match 'olive') { $cats += 'olive' }
  elseif ($low -match 'oil' -and $low -notmatch 'foil|coil|boil|soil|toil') { $cats += 'oil' }
  if ($low -match 'butter' -and $low -notmatch 'fly|flutter|buttermilk') { $cats += 'butter' }
  if ($low -match 'flour') { $cats += 'flour' }
  if ($low -match 'dough') { $cats += 'dough' }
  if ($low -match 'salt' -and $low -notmatch 'basalt') { $cats += 'salt' }
  if ($low -match 'sugar') { $cats += 'sugar' }
  if ($low -match 'cheese') { $cats += 'cheese' }
  if ($low -match 'milk' -and $low -notmatch 'bucket|cauldron') { $cats += 'milk' }
  if ($low -match 'egg' -and $low -notmatch 'eggplant|eggshell_block') { $cats += 'egg' }
  if ($low -match 'yeast') { $cats += 'yeast' }
  if ($low -match 'rice' -and $low -notmatch 'price|licorice') { $cats += 'rice' }
  if ($low -match 'vinegar') { $cats += 'vinegar' }
  return ($cats | Select-Object -Unique)
}

function Find-HardcodedItems($jsonText, $trackedIds) {
  $hits = @()
  if ($jsonText -notmatch '"item"\s*:') { return $hits }
  foreach ($m in [regex]::Matches($jsonText, '"item"\s*:\s*"([^"]+)"')) {
    $itemId = $m.Groups[1].Value
    if ($trackedIds -contains $itemId) {
      $hits += $itemId
    }
  }
  return ($hits | Select-Object -Unique)
}

function Suggest-Tag($itemId) {
  $low = $itemId.Split(':')[-1].ToLower()
  if ($low -match 'flour') { return 'c:flours/wheat' }
  if ($low -match 'dough') { return 'c:doughs/wheat' }
  if ($low -match 'butter') { return 'c:butter' }
  if ($low -match 'salt') { return 'c:salt' }
  if ($low -match 'cheese') { return 'c:cheese' }
  if ($low -match 'sugar') { return 'c:sugar' }
  if ($low -match 'egg') { return 'c:eggs' }
  if ($low -match 'yeast') { return 'c:yeast' }
  if ($low -match 'rice') { return 'c:crops/rice' }
  if ($low -match 'vinegar') { return 'c:vinegar' }
  if ($low -match 'olive') { return 'c:crops/olive' }
  if ($low -match 'oil') { return 'c:cooking_oils' }
  if ($low -match 'milk') { return 'c:milk' }
  return 'c:ingredients'
}

$report = @{
  mods = @()
  recipeCandidates = [System.Collections.Generic.List[object]]::new()
}

foreach ($jarName in $jars) {
  $path = Join-Path $modsDir $jarName
  if (-not (Test-Path $path)) {
    $report.mods += @{ jar = $jarName; error = 'file not found' }
    continue
  }

  $zip = [System.IO.Compression.ZipFile]::OpenRead($path)
  try {
    $modId = $null
    $version = $null
    $tomlEntry = $zip.Entries | Where-Object { $_.FullName -match 'META-INF/neoforge\.mods\.toml$' } | Select-Object -First 1
    if ($tomlEntry) {
      $toml = Read-ZipText $tomlEntry
      $modId = Get-TomlField $toml 'modId'
      $version = Get-TomlField $toml 'version'
    }

    $itemsFromLang = @{}
    $itemsFromModels = [System.Collections.Generic.HashSet[string]]::new()
    $itemsFromTags = [System.Collections.Generic.HashSet[string]]::new()
    $fluidsFromLang = @{}
    $fluidTags = @()
    $fluidDataFiles = @()
    $bakeriesOlive = @()

    foreach ($e in $zip.Entries) {
      $fn = $e.FullName.Replace('\', '/')

      if ($fn -match '^assets/([^/]+)/lang/en_us\.json$') {
        $ns = $Matches[1]
        $langJson = Read-ZipText $e | ConvertFrom-Json
        foreach ($prop in $langJson.PSObject.Properties) {
          $k = $prop.Name
          if ($k -match '^item\.([^\.]+)\.(.+)$' -and $k -match $ingredientRe) {
            $id = "$($Matches[1]):$($Matches[2])"
            if (-not $itemsFromLang.ContainsKey($id)) { $itemsFromLang[$id] = @() }
            $itemsFromLang[$id] += "lang:$k"
          }
          if ($k -match '^block\.([^\.]+)\.(.+)$' -and $k -match $ingredientRe) {
            $id = "$($Matches[1]):$($Matches[2])"
            if (-not $itemsFromLang.ContainsKey($id)) { $itemsFromLang[$id] = @() }
            $itemsFromLang[$id] += "lang:block:$k"
          }
          if ($k -match '^fluid_type\.([^\.]+)\.(.+)$' -and $k -match $ingredientRe) {
            $fid = "$($Matches[1]):$($Matches[2])"
            $fluidsFromLang[$fid] = "lang:$k"
          }
          if ($k -match '^item\.([^\.]+)\.(olive_oil|pineapple_oil)') {
            $bakeriesOlive += "lang $k -> $($Matches[1]):$($Matches[2])"
          }
        }
      }

      if ($fn -match '^assets/([^/]+)/models/item/([^/]+)\.json$' -and $Matches[2] -match $ingredientRe) {
        [void]$itemsFromModels.Add("$($Matches[1]):$($Matches[2])")
      }

      if ($fn -match '^data/([^/]+)/tags/(?:item|items)/.+\.json$') {
        $tagJson = Read-ZipText $e
        if ($tagJson -match $ingredientRe) {
          try {
            $tagObj = $tagJson | ConvertFrom-Json
            if ($tagObj.values) {
              foreach ($v in $tagObj.values) {
                $vid = if ($v -is [string]) { $v } elseif ($v.id) { $v.id } else { $null }
                if ($vid -and $vid -match '^[^:]+:[^#]+' -and $vid -match $ingredientRe) {
                  [void]$itemsFromTags.Add($vid.TrimStart('#'))
                }
              }
            }
          } catch { }
        }
      }

      if ($fn -match '^data/.*/tags/fluid/.+\.json$') {
        $fluidTags += $fn
      }
      if ($fn -match '^data/.*/(fluid|fluids)/.+\.json$' -and $fn -match $ingredientRe) {
        $fluidDataFiles += $fn
      }

      if ($modId -eq 'bakeries' -and $fn -match '(olive_oil|pineapple_oil)') {
        $bakeriesOlive += "path:$fn"
      }
    }

    $allItemIds = [System.Collections.Generic.HashSet[string]]::new()
    foreach ($k in $itemsFromLang.Keys) { [void]$allItemIds.Add($k) }
    foreach ($m in $itemsFromModels) { [void]$allItemIds.Add($m) }
    foreach ($t in $itemsFromTags) { [void]$allItemIds.Add($t) }

    $categorized = @{}
    foreach ($id in ($allItemIds | Sort-Object)) {
      $cats = Categorize-ItemId $id
      if ($cats.Count -eq 0) { continue }
      $evidence = @()
      if ($itemsFromLang.ContainsKey($id)) { $evidence += $itemsFromLang[$id] }
      if ($itemsFromModels.Contains($id)) { $evidence += 'model:assets/*/models/item/' + ($id.Split(':')[1]) + '.json' }
      if ($itemsFromTags.Contains($id)) { $evidence += 'tag:member' }
      foreach ($c in $cats) {
        if (-not $categorized.ContainsKey($c)) { $categorized[$c] = @() }
        $categorized[$c] += @{ id = $id; evidence = ($evidence | Select-Object -Unique) }
      }
    }

    $trackedIds = @($allItemIds | Where-Object { (Categorize-ItemId $_).Count -gt 0 })
    $recipeCount = 0
    foreach ($e in $zip.Entries) {
      $fn = $e.FullName.Replace('\', '/')
      if ($fn -notmatch '^data/[^/]+/recipe(?:s)?/.+\.json$') { continue }
      $rj = Read-ZipText $e
      $hits = Find-HardcodedItems $rj $trackedIds
      if ($hits.Count -eq 0) { continue }
      $recipeCount++
      $type = $null
      if ($rj -match '"type"\s*:\s*"([^"]+)"') { $type = $Matches[1] }
      $snippet = ($rj -replace '\s+', ' ')
      if ($snippet.Length -gt 400) { $snippet = $snippet.Substring(0, 400) + '...' }
      foreach ($hit in $hits) {
        $priority = 0
        if ($hit -match 'oil|flour|butter|salt|dough|cheese') { $priority = 10 }
        elseif ($hit -match 'sugar|egg|yeast|vinegar') { $priority = 5 }
        $report.recipeCandidates.Add([ordered]@{
          jar       = $jarName
          modId     = $modId
          path      = $fn
          type      = $type
          item      = $hit
          suggestTag = Suggest-Tag $hit
          priority  = $priority
          snippet   = $snippet
        })
      }
    }

    $bacFluidTagContents = @()
    if ($modId -eq 'brewinandchewin') {
      foreach ($e in $zip.Entries) {
        $fn = $e.FullName.Replace('\', '/')
        if ($fn -match '^data/.*/tags/fluid/.+\.json$' -and $fn -match '(beer|wine|cheese|alcohol|ferment)') {
          $bacFluidTagContents += @{ path = $fn; content = (Read-ZipText $e) }
        }
      }
    }

    $cauponaBroth = @()
    if ($modId -eq 'caupona') {
      foreach ($e in $zip.Entries) {
        $fn = $e.FullName.Replace('\', '/')
        if ($fn -match '(vinegar|broth)' -and $fn -match '\.(json|toml)$') {
          if ($fn -match 'lang/|tags/|recipe|fluid') {
            $txt = Read-ZipText $e
            if ($txt.Length -gt 2000) { $txt = $txt.Substring(0, 2000) + '...' }
            $cauponaBroth += @{ path = $fn; excerpt = $txt }
          }
        }
      }
    }

    $modReport = @{
      jar                = $jarName
      modId              = $modId
      version            = $version
      itemsByCategory    = $categorized
      fluidsFromLang     = $fluidsFromLang
      fluidTagPaths      = ($fluidTags | Sort-Object)
      fluidDataPaths     = ($fluidDataFiles | Sort-Object)
      bakeriesOliveEvidence = ($bakeriesOlive | Select-Object -Unique)
      brewinFluidTags    = $bacFluidTagContents
      cauponaEvidence    = $cauponaBroth
      recipeHitsInJar    = $recipeCount
    }
    $report.mods += $modReport
  }
  finally {
    $zip.Dispose()
  }
}

$topRecipes = $report.recipeCandidates |
  Sort-Object { -$_.priority }, jar, path |
  Select-Object -First 40

$report.recipeCandidatesTop40 = $topRecipes

$jsonPath = Join-Path $outDir 'full_audit.json'
$report | ConvertTo-Json -Depth 10 | Set-Content -Encoding utf8 $jsonPath
Write-Host "Wrote $jsonPath"
Write-Host "Recipe candidates total: $($report.recipeCandidates.Count), top40: $($topRecipes.Count)"