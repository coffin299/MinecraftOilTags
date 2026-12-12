# Refined read-only JAR audit — token-boundary ingredient matching
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression.FileSystem

$modsDir = 'C:\Users\coffi\AppData\Roaming\.minecraft\mods'
$outPath = 'C:\Users\coffi\cursor\MinecraftOilTags\audit_output\inventory_refined.json'

$jars = @(
  @{ file = 'FarmersDelight-1.21.1-1.3.4.jar' },
  @{ file = 'croptopia-neoforge-1.21.1-4.2.4.jar' },
  @{ file = 'BrewinAndChewin-neoforge-4.5.0+1.21.1.jar' },
  @{ file = 'create-1.21.1-6.0.10.jar' },
  @{ file = 'create_ratatouille-1.21.1-1.4.0.jar' },
  @{ file = 'extradelight-2.6.6.jar' },
  @{ file = 'bakeries-1.21.1-NeoForge-1.0.4.jar' },
  @{ file = 'letsdo-bakery-neoforge-2.1.6.jar' },
  @{ file = 'letsdo-farm_and_charm-neoforge-1.1.23.jar' },
  @{ file = 'kaleidoscopecookery-1.4.1-neoforge+mc1.21.1.jar' },
  @{ file = 'yeastnfeast-1.0.0-1.21.1+neoforge.jar' },
  @{ file = 'culturaldelights-1.21.1-0.18.1.jar' },
  @{ file = 'Caupona-1.21.1-0.5.6.jar' },
  @{ file = 'Aquaculture-1.21.1-2.7.21.jar' },
  @{ file = 'cookscollection-0.5.8.jar' },
  @{ file = 'hearthandharvest-1.21.1-1.3.4.jar' },
  @{ file = 'kaleidoscope_world_liquor-1.1.8-neoforge+1.21.1-feature.jar' },
  @{ file = 'letsdo-herbalbrews-neoforge-1.1.3.jar' }
)

function Get-TomlField($text, $field) {
  if ($text -match "(?m)^\s*$field\s*=\s*""([^""]+)""") { return $Matches[1] }
  if ($text -match "(?m)^\s*$field\s*=\s*'([^']+)'") { return $Matches[1] }
  return $null
}

function Read-ZipText($entry) {
  $sr = New-Object System.IO.StreamReader($entry.Open())
  try { return $sr.ReadToEnd() } finally { $sr.Close() }
}

function Test-IngredientPath($pathPart) {
  $p = $pathPart.ToLower()
  $tokens = $p -split '_'
  foreach ($t in $tokens) {
    switch ($t) {
      'oil' { return $true }
      'cooking' { if ($p -match 'cooking_oil') { return $true } }
      'olive' { return $true }
      'butter' { if ($p -notmatch 'buttermilk') { return $true } }
      'flour' { return $true }
      'dough' { return $true }
      'salt' { return $true }
      'sugar' { return $true }
      'cheese' { return $true }
      'milk' { return $true }
      'egg' { return $true }
      'yeast' { return $true }
      'rice' { return $true }
      'vinegar' { return $true }
    }
  }
  if ($p -match '^olive' -or $p -match '_olive' -or $p -match 'olive_') { return $true }
  if ($p -match 'cooking_oil|olive_oil|vegetable_oil|sunflower_oil|peanut_oil|sesame_oil|rapeseed_oil|corn_oil') { return $true }
  return $false
}

function Get-Categories($id) {
  $path = ($id -split ':', 2)[1].ToLower()
  $cats = [System.Collections.Generic.List[string]]::new()
  if ($path -match 'cooking_oil|vegetable_oil|sunflower_oil|olive_oil|peanut_oil|rapeseed_oil|corn_oil|sesame_oil|chili_oil|palm_oil') { $cats.Add('cooking_oil') }
  elseif ($path -match '(^|_)oil($|_)' -and $path -notmatch 'foil') { $cats.Add('oil') }
  if ($path -match '(^|_)olive($|_)' -or $path -eq 'olive') { $cats.Add('olive') }
  if ($path -match 'butter' -and $path -notmatch 'buttermilk|flutter') { $cats.Add('butter') }
  if ($path -match 'flour') { $cats.Add('flour') }
  if ($path -match 'dough') { $cats.Add('dough') }
  if ($path -match 'salt' -and $path -notmatch 'basalt') { $cats.Add('salt') }
  if ($path -match 'sugar') { $cats.Add('sugar') }
  if ($path -match 'cheese') { $cats.Add('cheese') }
  if ($path -match 'milk' -and $path -notmatch 'bucket') { $cats.Add('milk') }
  if ($path -match '(^|_)egg($|_)' -or $path -match '^fried_egg|scrambled_eggs|sunny_side') { if ($path -notmatch 'eggplant') { $cats.Add('egg') } }
  if ($path -match 'yeast') { $cats.Add('yeast') }
  if ($path -match 'rice' -and $path -notmatch 'price') { $cats.Add('rice') }
  if ($path -match 'vinegar') { $cats.Add('vinegar') }
  return ($cats | Select-Object -Unique)
}

function Valid-ItemId($id) {
  return $id -match '^[a-z][a-z0-9_]*:[a-z][a-z0-9_/]*$'
}

function Suggest-Tag($itemId) {
  $low = ($itemId -split ':')[-1].ToLower()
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
  if ($low -match 'olive') { return 'c:olives' }
  if ($low -match 'oil|cooking_oil') { return 'c:cooking_oils' }
  if ($low -match 'milk') { return 'c:milk' }
  return 'UNCONFIRMED_TAG'
}

$report = @{ mods = @(); recipesTop40 = @() }
$allRecipeHits = [System.Collections.Generic.List[object]]::new()

foreach ($jar in $jars) {
  $path = Join-Path $modsDir $jar.file
  $zip = [System.IO.Compression.ZipFile]::OpenRead($path)
  try {
    $modId = $null; $version = $null
    $tomlE = $zip.Entries | Where-Object { $_.FullName -match 'neoforge\.mods\.toml$' } | Select-Object -First 1
    if ($tomlE) {
      $toml = Read-ZipText $tomlE
      $modId = Get-TomlField $toml 'modId'
      $version = Get-TomlField $toml 'version'
    }
    if ($jar.file -match 'Caupona') { $version = '0.5.6' }

    $evidence = @{}
    function Add-Ev($id, $src) {
      if (-not (Valid-ItemId $id)) { return }
      if (-not $evidence.ContainsKey($id)) { $evidence[$id] = [System.Collections.Generic.HashSet[string]]::new() }
      [void]$evidence[$id].Add($src)
    }

    $fluids = @{}
    $fluidTags = @{}

    foreach ($e in $zip.Entries) {
      $fn = $e.FullName.Replace('\', '/')

      if ($fn -match '^assets/([^/]+)/lang/en_us\.json$') {
        $lang = Read-ZipText $e | ConvertFrom-Json
        foreach ($prop in $lang.PSObject.Properties) {
          $k = $prop.Name
          if ($k -match '^(item|block)\.([^\.]+)\.(.+)$') {
            $id = "$($Matches[2]):$($Matches[3])"
            if (Test-IngredientPath $Matches[3]) { Add-Ev $id "lang:$k" }
          }
          if ($k -match '^fluid_type\.([^\.]+)\.(.+)$') {
            $fid = "$($Matches[1]):$($Matches[2])"
            $fluids[$fid] = "lang:$k"
          }
        }
      }

      if ($fn -match '^assets/([^/]+)/models/item/([^/]+)\.json$') {
        $id = "$($Matches[1]):$($Matches[2])"
        if (Test-IngredientPath $Matches[2]) { Add-Ev $id "model:$fn" }
      }

      if ($fn -match '^data/([^/]+)/tags/(?:item|items)/([^/]+)/.+\.json$' -or $fn -match '^data/([^/]+)/tags/(?:item|items)/([^/]+)\.json$') {
        $tagJson = Read-ZipText $e
        try {
          $tagObj = $tagJson | ConvertFrom-Json
          foreach ($v in $tagObj.values) {
            $vid = if ($v -is [string]) { $v.TrimStart('#') } elseif ($v.id) { $v.id } else { continue }
            if ($vid -match '^#' -or $vid -notmatch ':') { continue }
            if (Test-IngredientPath (($vid -split ':')[1])) { Add-Ev $vid "tag_member:$fn" }
          }
        } catch { }
      }

      if ($fn -match '^data/.*/tags/fluid/(.+)\.json$') {
        $tagName = $Matches[1]
        $fluidTags[$fn] = Read-ZipText $e
      }
    }

    $byCat = @{}
    foreach ($id in ($evidence.Keys | Sort-Object)) {
      foreach ($c in (Get-Categories $id)) {
        if (-not $byCat.ContainsKey($c)) { $byCat[$c] = @() }
        $byCat[$c] += @{ id = $id; evidence = @($evidence[$id] | Sort-Object) }
      }
    }

    $tracked = @($evidence.Keys | Where-Object { (Get-Categories $_).Count -gt 0 })

    foreach ($e in $zip.Entries) {
      $fn = $e.FullName.Replace('\', '/')
      if ($fn -notmatch '^data/[^/]+/recipe(?:s)?/.+\.json$') { continue }
      $rj = Read-ZipText $e
      if ($rj -notmatch '"item"\s*:') { continue }
      $hits = @()
      foreach ($m in [regex]::Matches($rj, '"item"\s*:\s*"([^"]+)"')) {
        $iid = $m.Groups[1].Value
        if ($tracked -contains $iid) { $hits += $iid }
      }
      $hits = $hits | Select-Object -Unique
      if ($hits.Count -eq 0) { continue }
      $type = if ($rj -match '"type"\s*:\s*"([^"]+)"') { $Matches[1] } else { $null }
      $prio = 0
      foreach ($h in $hits) {
        if ($h -match 'oil|flour|butter|salt|dough|cheese|cooking') { $prio = 10 }
        elseif ($h -match 'sugar|egg|yeast|vinegar|milk') { $prio = 5 }
      }
      $snip = ($rj -replace '\s+', ' ')
      if ($snip.Length -gt 500) { $snip = $snip.Substring(0, 500) }
      foreach ($h in $hits) {
        $allRecipeHits.Add([ordered]@{
          modId = $modId; jar = $jar.file; path = $fn; type = $type
          ingredient = $h; suggestTag = (Suggest-Tag $h); priority = $prio; snippet = $snip
        })
      }
    }

    $report.mods += @{
      jar = $jar.file; modId = $modId; version = $version
      itemsByCategory = $byCat
      fluidTypes = $fluids
      fluidTagFiles = $fluidTags
    }
  }
  finally { $zip.Dispose() }
}

$report.recipesTop40 = @($allRecipeHits | Sort-Object { -$_.priority }, modId, path | Select-Object -First 40)
$report | ConvertTo-Json -Depth 12 | Set-Content -Encoding utf8 $outPath
Write-Host "OK $($report.mods.Count) mods, recipes $($allRecipeHits.Count) -> top $($report.recipesTop40.Count)"