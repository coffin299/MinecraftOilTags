# UniversalIngredientBridge — JAR audit inventory (read-only, ZipFile OpenRead)

Machine-oriented summary for tag/recipe JSON work. Evidence = `lang:…`, `model:…`, `tag_member:…` only.

---

## ModIds

| jar | modId | version (neoforge.mods.toml) |
|-----|-------|------------------------------|
| FarmersDelight-1.21.1-1.3.4.jar | farmersdelight | 1.3.4 |
| croptopia-neoforge-1.21.1-4.2.4.jar | croptopia | 4.2.4 |
| BrewinAndChewin-neoforge-4.5.0+1.21.1.jar | brewinandchewin | 4.5.0 |
| create-1.21.1-6.0.10.jar | create | 6.0.10 |
| create_ratatouille-1.21.1-1.4.0.jar | ratatouille | 1.4.0 |
| extradelight-2.6.6.jar | extradelight | 2.6.5 (jar filename 2.6.6) |
| bakeries-1.21.1-NeoForge-1.0.4.jar | bakeries | 1.21.1-NeoForge-1.0.4 |
| letsdo-bakery-neoforge-2.1.6.jar | bakery | 2.1.6 |
| letsdo-farm_and_charm-neoforge-1.1.23.jar | farm_and_charm | 1.1.23 |
| kaleidoscopecookery-1.4.1-neoforge+mc1.21.1.jar | kaleidoscope_cookery | 1.4.1-neoforge+mc1.21.1 |
| yeastnfeast-1.0.0-1.21.1+neoforge.jar | yeastnfeast | 1.0.0-1.21.1+neoforge |
| culturaldelights-1.21.1-0.18.1.jar | culturaldelights | 0.18.1 |
| Caupona-1.21.1-0.5.6.jar | caupona | `${file.jarVersion}` → **0.5.6** from jar name |
| Aquaculture-1.21.1-2.7.21.jar | aquaculture | 2.7.21 |
| cookscollection-0.5.8.jar | cookscollection | 0.5.8 |
| hearthandharvest-1.21.1-1.3.4.jar | hearthandharvest | 1.3.4 |
| kaleidoscope_world_liquor-1.1.8-neoforge+1.21.1-feature.jar | kaleidoscope_world_liquor | 1.1.8-neoforge+1.21.1-feature |
| letsdo-herbalbrews-neoforge-1.1.3.jar | herbalbrews | 1.1.3 |

---

## Confirmed Item IDs by category

### farmersdelight
- **dough**: `farmersdelight:wheat_dough`
- **milk** (bottle): `farmersdelight:milk_bottle` — tag `data/c/tags/item/drinks/milk.json`
- **egg**: `farmersdelight:fried_egg`, `farmersdelight:egg_sandwich`, `farmersdelight:bacon_and_eggs`
- **rice**: `farmersdelight:rice`, `farmersdelight:rice_panicle`, `farmersdelight:rice_bale`, `farmersdelight:rice_bag`, `farmersdelight:cooked_rice`, `farmersdelight:fried_rice`, `farmersdelight:mushroom_rice`, `farmersdelight:wild_rice`, `farmersdelight:rice_roll_medley_block`, `farmersdelight:rice_panicles`
- **cheese** (food, not wedge): `farmersdelight:sweet_berry_cheesecake` (block), `farmersdelight:sweet_berry_cheesecake_slice` — lang only; no plain `cheese` item
- **oil/flour/salt/butter/yeast/vinegar**: no standalone ingredient items (only `rich_soil*` blocks — substring false positive if not token-matched)

### croptopia
- **butter**: `croptopia:butter`, `croptopia:peanut_butter`, `croptopia:peanut_butter_and_jam`, `croptopia:peanut_butter_with_celery`
- **cheese**: `croptopia:cheese`, `croptopia:cheese_cake`, `croptopia:cheese_pizza`, `croptopia:grilled_cheese`
- **cooking_oil**: `croptopia:olive_oil` — `data/c/tags/item/olive_oils.json`
- **dough**: `croptopia:dough`
- **flour**: `croptopia:flour` — `data/c/tags/item/flour.json`
- **milk**: `croptopia:milk_bottle`, `croptopia:soy_milk`
- **olive**: `croptopia:olive`, `croptopia:olive_seed`, `croptopia:olive_crop` (block), `croptopia:olive_oil`
- **rice**: `croptopia:rice`, `croptopia:rice_seed`, `croptopia:rice_crop`, `croptopia:steamed_rice`, `croptopia:chicken_and_rice`
- **salt**: `croptopia:salt`, `croptopia:mountain_salt`, `croptopia:salt_ore`
- **egg**: `croptopia:egg_roll`, `croptopia:dragon_egg_omelette`

### brewinandchewin
- **cheese**: `brewinandchewin:flaxen_cheese_wedge`, `brewinandchewin:scarlet_cheese_wedge`, `brewinandchewin:flaxen_cheese_wheel`, `brewinandchewin:scarlet_cheese_wheel`, `brewinandchewin:unripe_flaxen_cheese_wheel`, `brewinandchewin:unripe_scarlet_cheese_wheel`, `brewinandchewin:ham_and_cheese_sandwich`
- **rice** (item jar): `brewinandchewin:rice_wine` (filled bottle item; fluid is `brewinandchewin:rice_wine`)
- **salt** (drink name): `brewinandchewin:salty_folly`
- **egg** (drink): `brewinandchewin:egg_grog`

### create
- **dough**: `create:dough`
- **flour**: `create:wheat_flour` (`c:flours`, `c:flours/wheat`), `create:cinder_flour`

### ratatouille
- **butter**: `ratatouille:cocoa_butter`
- **dough/salt**: `ratatouille:salty_dough`, `ratatouille:salt`
- **egg**: `ratatouille:egg_yolk`, `ratatouille:egg_shell`, `ratatouille:egg_yolk_bucket`

### extradelight (ingredient-grade)
- **cooking_oil**: `extradelight:cooking_oil` — `c:cooking_oil` via cookscollection tag federation
- **oil** (container): `extradelight:oil_fluid_bucket`
- **flour**: `extradelight:flour`, `extradelight:flour_sack`
- **butter**: `extradelight:butter`, `extradelight:cocoa_butter_bottle`, `extradelight:peanut_butter_bottle`, (+ butter blocks/slabs for storage)
- **cheese**: `extradelight:cheese` (+ blocks/slabs; many cheesecake foods)
- **salt**: `extradelight:salt`, `extradelight:salt_block`
- **vinegar**: `extradelight:vinegar`, `extradelight:vinegar_pot`, `extradelight:vinegar_fluid_bucket`
- **yeast**: `extradelight:yeast`, `extradelight:yeast_spread`, `extradelight:yeast_pot`
- **milk** (bottle-like): `extradelight:chocolate_milk`, `extradelight:soy_milk` (+ many milk_chocolate* foods)

### bakeries
- **olive / cooking_oil**: `bakeries:olive`, `bakeries:olive_oil` — **item** `OliveOilItem`, `assets/bakeries/models/item/olive_oil.json` (generated)
- **pineapple_oil**: `bakeries:pineapple_oil` — **block** `bakeries:pineapple_oil` (pile blockstates + loot → item `bakeries:pineapple_oil`); item model parents block mesh
- **flour**: `bakeries:flour`, `bakeries:whole_wheat_flour`, `bakeries:flour_bag`, `bakeries:whole_wheat_flour_bag`
- **dough**: `bakeries:salted_dough`, `bakeries:sweet_dough`, `bakeries:whole_wheat_dough`, + named doughs (`baguette_dough`, etc.)
- **salt**: `bakeries:salt`, `bakeries:raw_salt_block`, `bakeries:salt_ore`, `bakeries:deepslate_salt_ore`
- **butter**: `bakeries:bottle_butter`, `bakeries:butter_cube`, `bakeries:honey_butter`
- **cheese**: `bakeries:cheese_cube`, `bakeries:fresh_cheese_cube`, `bakeries:cheese_cream`
- **milk**: `bakeries:bottle_milk`
- **yeast**: `bakeries:bottle_yeast`
- **egg**: `bakeries:raw_egg`, `bakeries:whole_egg`, `bakeries:egg_tart`, `bakeries:raw_egg_yolk`

### bakery (letsdo)
- **dough**: `bakery:dough`, `bakery:sweet_dough`, `bakery:cake_dough`
- **milk** (food): `bakery:milk_bread`

### farm_and_charm
- **flour**: `farm_and_charm:flour`, `farm_and_charm:flour_bag`
- **dough**: `farm_and_charm:dough`
- **butter**: `farm_and_charm:butter`
- **yeast**: `farm_and_charm:yeast`

### kaleidoscope_cookery
- **oil** (ingredient item): `kaleidoscope_cookery:oil`, `kaleidoscope_cookery:oil_block`, `kaleidoscope_cookery:oil_pot`
- **flour**: `kaleidoscope_cookery:flour`
- **dough**: `kaleidoscope_cookery:raw_dough`, `kaleidoscope_cookery:stuffed_dough_food`, variant `raw_dough_0`…`4`
- **rice**: `kaleidoscope_cookery:rice`, `kaleidoscope_cookery:rice_crop`, `kaleidoscope_cookery:rice_panicle`, + rice bowl meals
- **egg**: `kaleidoscope_cookery:egg`, `kaleidoscope_cookery:fried_egg`, `kaleidoscope_cookery:chorus_fried_egg`, etc.

### yeastnfeast
- **yeast**: `yeastnfeast:yeast`
- **cheese**: `yeastnfeast:cheese_wheel`, `yeastnfeast:cheese_slice`
- **milk**: `yeastnfeast:milk_bottle`

### culturaldelights
- **butter**: `culturaldelights:butter` — `data/c/tags/item/butter.json`
- **cooking_oil** (via tags, optional): `cookscollection:cooking_oil`, `hearthandharvest:cooking_oil` in `culturaldelights` copy of `c:cooking_oil`
- **vinegar**: `culturaldelights:vinegar`
- **dough**: `culturaldelights:corn_dough`
- **cheese**: `culturaldelights:cheese_wedge`, `culturaldelights:cheese_wheel`, `culturaldelights:cheese_block`
- **salt** (optional): `cookscollection:salt` via `c:dusts/salt`
- **egg**: `culturaldelights:egg_roll`, `culturaldelights:pickled_egg`

### caupona
- **vinegar**: `caupona:vinegar_spice_jar` — spice `spice.caupona.vinegar_spice_jar`, recipes `data/caupona/recipe/dolium/vinegar_spice_jar_from_*.json`, tags `caupona:vinegar_fruits`, `caupona:vinegar_fruits_small`
- **oil**: `caupona:oil_bottle`, `caupona:walnut_oil` (lang `item.caupona.walnut_oil`; models `walnut_oil_1`…`4`)
- **stock/broth** (bowl items, fluid sibling `caupona:stock` in stew tag): `caupona:stock`, `caupona:stock_aspic`, `caupona:meat_soup`, `caupona:vegetable_soup`, `caupona:fish_soup`, + loaf variants `*_loaf`
- **milk**: `caupona:milk`, `caupona:scalded_milk`, `caupona:milk_loaf`
- **dough**: `caupona:loaf_dough`
- **salt**: (in spice jars — search separate if needed)
- **rice**: `caupona:rice_pudding`, `caupona:rice_pudding_loaf`

### cookscollection
- **cooking_oil**: `cookscollection:cooking_oil` — `data/c/tags/item/cooking_oil.json`
- **salt**: `cookscollection:salt` — `data/c/tags/item/dusts/salt.json`

### hearthandharvest
- **cooking_oil**: `hearthandharvest:cooking_oil`
- **flour**: `hearthandharvest:flour`, `hearthandharvest:flour_bag`
- **butter**: `hearthandharvest:butter`, `hearthandharvest:peanut_butter`
- **cheese**: `hearthandharvest:cheddar_cheese_wheel`, `hearthandharvest:cheddar_cheese_slice`, `hearthandharvest:goat_cheese_wheel`, `hearthandharvest:goat_cheese_slice`, unripe wheels
- **salt**: `hearthandharvest:salt`, `hearthandharvest:salt_block`, (+ decorative licked salt blocks)
- **milk**: `hearthandharvest:goat_milk_bottle`, `hearthandharvest:chocolate_milk_bottle`
- **sugar**: `hearthandharvest:sugar_cubes`, `hearthandharvest:sugar_bag`

### kaleidoscope_world_liquor
- **sugar** (bucket item only in audit): `kaleidoscope_world_liquor:sugar_cane_bucket`

### herbalbrews
- **milk** (coffee): `herbalbrews:milk_coffee` — block `herbalbrews:milk_coffee_block`
- **tea** (blocks, not fluid_type in jar): `herbalbrews:black_tea_block`, `green_tea_block`, `oolong_tea_block`, `lavender_tea_block`, `rooibos_tea_block`, `yerba_mate_tea_block`, `hibiscus_tea_block`; leaves `item.herbalbrews.dried_*_tea`

### aquaculture
- No cooking **egg** items — only `*_spawn_egg` (exclude from bridge)

---

## Confirmed Fluid IDs

Source = still id; pair with `flowing_*` where tag file lists both.

### brewinandchewin
| fluid tag path | values (source / flowing) |
|--------------|---------------------------|
| `data/brewinandchewin/tags/fluid/beer.json` | `brewinandchewin:beer`, `brewinandchewin:flowing_beer` |
| `data/brewinandchewin/tags/fluid/rice_wine.json` | `brewinandchewin:rice_wine`, `brewinandchewin:flowing_rice_wine` |
| `data/brewinandchewin/tags/fluid/flaxen_cheese.json` | `brewinandchewin:flaxen_cheese`, `brewinandchewin:flowing_flaxen_cheese` |
| `data/brewinandchewin/tags/fluid/scarlet_cheese.json` | `brewinandchewin:scarlet_cheese`, `brewinandchewin:flowing_flaxen_cheese` (**typo in jar**) |
| + mead, vodka, ales, rums, nog, kombucha, honey (`c/tags/fluid/honey.json`) | see `assets/brewinandchewin/lang/en_us.json` keys `fluid_type.brewinandchewin.*` |

**lang `fluid_type.brewinandchewin.milk`** present — no `data/brewinandchewin/tags/fluid/milk.json` in jar.

### extradelight (`fluid_type.extradelight.*` → id before `_fluid` suffix pattern)
- **oil**: `extradelight:oil_fluid`
- **vinegar**: `extradelight:vinegar_fluid`
- **broth**: `extradelight:broth_fluid`
- **tea**: `extradelight:tea_fluid`
- **juice**: `lemon_juice_fluid`, `lime_juice_fluid`, `orange_juice_fluid`, `melon_juice_fluid`, `tomato_juice_fluid`, `sweet_berry_juice_fluid`, `glow_berry_juice_fluid`, `grapefruit_juice_fluid`, `cactus_juice_fluid`, `pickle_juice_fluid`
- **milk-like**: `milkshake_fluid`, `milk_chocolate_syrup_fluid` (chocolate, not plain milk)
- **tags**: `data/extradelight/tags/fluid/lemon_or_lime_juice.json`, `data/c/tags/fluid/chocolate.json`

### hearthandharvest
- **cooking_oil**: `hearthandharvest:cooking_oil`
- **wine**: `blueberry_wine`, `cherry_wine`, `green_grape_wine`, `red_grape_wine`, `raspberry_wine`, `sweet_berry_wine`, `melon_wine`, `glow_berry_wine`
- **juice**: matching `*_juice` ids
- **beer**: `root_beer`; **mead**: `mead`; **cider**: `apple_cider`, `hard_cider`; `moonshine`, `sap`, `syrup`

### create
- **tea** (in jar `c` tag): `create:tea`, `create:flowing_tea` — `data/c/tags/fluid/tea.json`

### caupona (no `fluid_type.caupona.*` lang keys in jar)
- **broth/stews**: `data/caupona/tags/fluid/stews.json` — includes `caupona:stock`, `caupona:meat_soup`, `caupona:vegetable_soup`, `caupona:fish_soup`, `caupona:mushroom_soup`, `caupona:bone_gelatin`, 30+ stew fluids
- **boilable**: `data/caupona/tags/fluid/boilable.json` → `minecraft:water`, `minecraft:milk`, `#caupona:stews`

### bakeries
- `bakeries:salt_water` — `fluid_type` lang only

### kaleidoscope_world_liquor / herbalbrews / farmersdelight / croptopia / culturaldelights / cookscollection
- No confirmed ingredient fluids in audited paths (items only or no fluid registry data in jar).

---

## Recipe override candidates (path, original snippet, target tag)

High-value hardcoded `"item": "mod:id"` (cap 40). Suggested tags are **hints** — confirm against your bridge tag namespace.

```jsonl
{"mod":"bakeries","path":"data/bakeries/recipe/focaccia.json","type":"minecraft:crafting_shaped","hardcoded":["bakeries:olive_oil","bakeries:salted_dough","bakeries:olive"],"suggest":{"bakeries:olive_oil":"c:cooking_oils","bakeries:salted_dough":"c:doughs/wheat","bakeries:olive":"c:olives"},"snippet":"key b: olive_oil, d: salted_dough"}
{"mod":"bakeries","path":"data/bakeries/recipe/flour_bag.json","type":"minecraft:crafting_shapeless","hardcoded":["bakeries:flour"],"suggest":{"bakeries:flour":"c:flours/wheat"}}
{"mod":"bakeries","path":"data/bakeries/recipe/integration/create/mixing/salted_dough.json","type":"create:mixing","hardcoded":["bakeries:flour"],"suggest":{"bakeries:flour":"c:flours/wheat"}}
{"mod":"bakeries","path":"data/bakeries/recipe/integration/create/mixing/butter_flour_sand.json","type":"create:mixing","hardcoded":["bakeries:flour"],"suggest":{"bakeries:flour":"c:flours/wheat"}}
{"mod":"bakeries","path":"data/bakeries/recipe/flour_sieve/salt.json","type":"bakeries:flour_sieve","hardcoded":["bakeries:raw_salt_block"],"suggest":{"bakeries:raw_salt_block":"c:salt"}}
{"mod":"bakeries","path":"data/bakeries/recipe/compat/create/fresh_cheese_cube.json","hardcoded":["bakeries:cheese_cube"],"suggest":{"bakeries:cheese_cube":"c:cheese"}}
{"mod":"farm_and_charm","path":"data/farm_and_charm/recipe/flour_bag.json","type":"minecraft:crafting_shaped","hardcoded":["farm_and_charm:flour"],"suggest":{"farm_and_charm:flour":"c:flours/wheat"}}
{"mod":"extradelight","path":"data/extradelight/recipe/oil_to_bucket.json","type":"minecraft:crafting_shapeless","hardcoded":["extradelight:cooking_oil"],"suggest":{"extradelight:cooking_oil":"c:cooking_oils"}}
{"mod":"extradelight","path":"data/extradelight/recipe/bottle/oil_fluid.json","type":"extradelight:bottle_fluid","hardcoded":["extradelight:cooking_oil"],"fluid":"extradelight:oil_fluid","suggest":{"extradelight:cooking_oil":"c:cooking_oils"}}
{"mod":"extradelight","path":"data/extradelight/recipe/mortar/flour_oil_wheat_seeds.json","type":"extradelight:mortar","hardcoded":["minecraft:wheat_seeds"],"result":"extradelight:flour","fluidOut":"extradelight:oil_fluid"}
{"mod":"extradelight","path":"data/extradelight/recipe/mixing/frosting_red.json","type":"extradelight:mixing_bowl","hardcoded":["extradelight:butter"],"suggest":{"extradelight:butter":"c:butter"}}
{"mod":"kaleidoscope_cookery","path":"data/kaleidoscope_cookery/recipe/oil_block.json","type":"minecraft:crafting_shaped","hardcoded":["kaleidoscope_cookery:oil"],"suggest":{"kaleidoscope_cookery:oil":"c:cooking_oils"}}
{"mod":"kaleidoscope_cookery","path":"data/kaleidoscope_cookery/recipe/stockpot/dumpling_count_8.json","type":"kaleidoscope_cookery:stockpot","hardcoded":["kaleidoscope_cookery:stuffed_dough_food"],"suggest":{"kaleidoscope_cookery:stuffed_dough_food":"c:doughs/wheat"}}
{"mod":"culturaldelights","path":"data/culturaldelights/recipe/butterbeer.json","type":"minecraft:crafting_shapeless","hardcoded":["culturaldelights:butter"],"suggest":{"culturaldelights:butter":"c:butter"}}
{"mod":"culturaldelights","path":"data/culturaldelights/recipe/buttered_toast.json","hardcoded":["culturaldelights:butter"]}
{"mod":"hearthandharvest","path":"data/hearthandharvest/recipe/flour_bag.json","hardcoded":["hearthandharvest:flour"]}
{"mod":"hearthandharvest","path":"data/hearthandharvest/recipe/flour_dough_from_water_bottle.json","hardcoded":["hearthandharvest:flour"]}
{"mod":"hearthandharvest","path":"data/hearthandharvest/recipe/cooking/macaroni_and_cheese.json","type":"farmersdelight:cooking","hardcoded":["hearthandharvest:butter"],"tags":["c:dusts/salt","c:drinks/milk","hearthandharvest:cheese_slices"]}
{"mod":"croptopia","path":"data/croptopia/recipe/nether_star_cake.json","hardcoded":["croptopia:dough"],"suggest":{"croptopia:dough":"c:doughs"}}
{"mod":"bakery","path":"data/bakery/recipe/...","note":"multiple stove recipes hardcode farm_and_charm:yeast + bakery:sweet_dough"}
{"mod":"farm_and_charm","path":"data/farm_and_charm/recipe/stove/...","hardcoded":["farm_and_charm:yeast","farm_and_charm:flour","farm_and_charm:butter"]}
{"mod":"bakeries","path":"data/bakeries/recipe/blender/olive_oil.json","type":"bakeries:blender","output":"bakeries:olive_oil","input":"bakeries:olive"}
{"mod":"bakeries","path":"data/bakeries/recipe/pineapple_oil.json","result":"bakeries:pineapple_oil","tag":"c:butter"} 
```

Full automated scan: **635** hardcoded-ingredient recipe hits in `audit_output/inventory_refined.json` (field `recipesTop40` + re-run script). Prioritize bakeries + extradelight + kaleidoscope + hearthandharvest for dough/flour/oil.

---

## Skip / unconfirmed

- **`brewinandchewin:cheese_wheels/ripe`** — tag path artifact from block tag, not an item id.
- **Aquaculture `*_spawn_egg`** — not culinary eggs.
- **Create `minecraft:sugar_cane`**, **ratatouille `boil_stone`** — matched substring rules; ignore for bridge.
- **kaleidoscope_cookery** `kitchen_shovel_has_oil`, `pot_has_oil`, `oil_in_millstone`, `oil_splashed_fish` — UI/state, not pantry ingredients.
- **Caupona fluids** — stew fluids confirmed only via `data/caupona/tags/fluid/stews.json`; no `fluid_type.caupona.*` lang entries in jar.
- **kaleidoscope_world_liquor** — no `fluid_type` / fluid tags for beer/wine in jar (sugar cane bucket item only).
- **herbalbrews** — teas as **blocks**, not fluid registry ids in jar.
- **farmersdelight** — no wheat flour / cooking oil / vinegar item ids; milk is bottle-only (`farmersdelight:milk_bottle`).
- **Bakeries `pineapple_oil`** — registry id is shared block+item name `bakeries:pineapple_oil`; **olive_oil** is item-first (bottle), not the pile block (no `blockstates/olive_oil` placeable loot separate from item in recipes).
- **Brewin `scarlet_cheese` fluid tag** — jar lists `flowing_flaxen_cheese` for scarlet (likely mod bug); do not invent fix.

---

Raw JSON: `audit_output/inventory_refined.json`  
Audit scripts: `scripts/audit_jars_refined.ps1` (read-only ZipFile).