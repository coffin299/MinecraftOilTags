# Universal Ingredient Bridge

異なる料理・農業系 MOD の食材・液体を共通タグで橋渡しし、必要に応じて既存レシピをタグ対応へ上書きする NeoForge 互換 MOD です。上流 MOD の JAR は改変しません。

## 対応バージョン

| 項目 | 値 |
|------|-----|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.x（開発検証: 21.1.268） |
| Java | 21 |
| Mod ID | `universalingredientbridge` |

## 導入方法

1. NeoForge 1.21.1 を導入した Minecraft に本 MOD の JAR を `mods` フォルダへ入れる。
2. 対象の料理 MOD（Farmer's Delight、Croptopia、Create など）を通常どおり導入する。
3. クライアント／専用サーバーの両方で動作する（クライアント専用クラスは使用しない）。

成果物 JAR: `build/libs/universalingredientbridge-1.0.0.jar`

## 対応 MOD 一覧

### タグ互換（JAR 根拠あり・実装済み）

| 表示名 | modId | 主な対応 |
|--------|-------|----------|
| Farmer's Delight | farmersdelight | 生地・ミルク瓶・米 |
| Croptopia | croptopia | 粉・バター・オリーブ油・塩・チーズ・乳・生地 |
| ExtraDelight | extradelight | 調理油・粉・バター・塩・酢・酵母・チーズ・流体油/酢/出汁/茶 |
| Cultural Delights | culturaldelights | バター・酢・コーン生地・チーズ |
| Cooks Collection | cookscollection | 調理油・塩 |
| Hearth and Harvest | hearthandharvest | 調理油・粉・バター・塩・チーズ・流体油 |
| Create | create | 小麦粉・生地・茶流体 |
| Create: Ratatouille | ratatouille | 塩 |
| Brewin' And Chewin' | brewinandchewin | チーズ楔・ビール/酒流体 |
| Bakeries | bakeries | 粉・油・バター・塩・生地・チーズ・酵母瓶・卵 |
| Let's Do Farm & Charm | farm_and_charm | 粉・バター・生地・酵母 |
| Let's Do Bakery | bakery | 生地・パン系 |
| Kaleidoscope Cookery | kaleidoscope_cookery | 油・粉・生地・米・卵 |
| Yeast 'n Feast | yeastnfeast | 酵母・チーズ・ミルク瓶 |
| Caupona | caupona | クルミ油・酢関連（スパイス瓶は非登録）・ストック流体 |
| Aquaculture 2 | aquaculture | 追跡対象（魚タグは既存 c: に依存、無理な追加なし） |

### 参考のみ（素材タグへ無理に追加しない）

Farmers Structures、Potted Delight、Chef's Delight、Autochef's Delight など構造・村・自動化中心の MOD。

### 未対応

| 名称 | 理由 |
|------|------|
| New Year's Delight | ローカル `mods` に JAR なし |
| Gensokyo Delight | 名称一致 JAR なし（`youkaisfeasts` は未取り込み） |
| Create: Central Kitchen | データレシピ無し（Mixin）。タグ側で素材を揃える方針 |
| Create: Ratatouille Fried Delights | 追加調査待ち（タグ共通化の間接効果のみ） |

同環境の **Pantrywork** はタグ橋渡し MOD。本 MOD はハード依存せず、不足エントリ追加と**レシピ互換**で補完する。

## 共通タグ一覧

既存の `c:` エコシステムを優先し、仕様書の `c:foods/*` はエイリアスとして並行定義する。

### Item（主要）

| タグ | 役割 |
|------|------|
| `c:cooking_oil` / `c:cookingoil` / `c:foods/cooking_oil` | 調理用油 |
| `c:vegetable_oil` / `c:foods/vegetable_oil` | 植物油 |
| `c:olive_oils` | オリーブ油 |
| `c:butter` / `c:butters` / `c:foods/butter` | バター（ピーナッツバター等は含めない） |
| `c:flour` / `c:flours` / `c:flours/wheat` / `c:foods/flour` | 小麦粉 |
| `c:salt` / `c:salts` / `c:dusts/salt` / `c:foods/salt` | 塩 |
| `c:sugars` / `c:foods/sugar` | 砂糖 |
| `c:doughs` / `c:foods/dough` | 生地 |
| `c:vinegar` / `c:foods/vinegar` | 酢 |
| `c:cheese` / `c:cheeses` / `c:foods/cheese` | チーズ（楔・キューブ等） |
| `c:foods/milk` / `c:milks` / `c:drinks/milk` | 乳飲料（バケツは混ぜない） |
| `c:eggs` / `c:foods/egg` | 卵 |
| `c:foods/yeast` | 酵母 |
| `c:foods/rice` | 米（穀物） |
| `c:foods/bread` | パン |
| `c:foods/vegetables` / `c:foods/fruits` / `c:foods/meat` | 標準タグへのエイリアス |

### Fluid（Source のみ）

| タグ | 例 |
|------|-----|
| `c:cooking_oil` / `c:vegetable_oil` | ExtraDelight / Hearth and Harvest の油流体 |
| `c:vinegar` | ExtraDelight |
| `c:beer` | Brewin' And Chewin' beer |
| `c:wine` | Brewin' And Chewin' rice_wine |
| `c:tea` | Create tea、ExtraDelight tea_fluid |
| `c:broth` | ExtraDelight broth、Caupona stock |
| `c:butter` / `c:milk` / `c:juice` | 拡張用（根拠のある Source のみ今後追加） |

動物性脂肪（ラード等）は調理油タグへ入れない。

## Item と Fluid の違い

- Item タグと Fluid タグは独立。相互登録しない。
- 液体入りバケツは原則として食材 Item タグへ入れない。
- Fluid は Source Fluid を対象とする。

## 対応済みレシピ互換

同一レシピ ID を上書きし、出力・数量・時間は維持。材料のうち互換可能なものだけをタグ化する。

| 件数 | 内容 |
|------|------|
| 46 | 同梱レシピ互換ファイル数 |

内訳の例:

- Bakeries: focaccia（オリーブ油）、Create mixing（粉）、salted_dough mixing（粉）
- Cultural Delights: butterbeer（バター）
- Hearth and Harvest: 生地クラフト（粉）、macaroni and cheese（バター）
- Ratatouille: salty_dough mixing（小麦粉タグ）
- Croptopia: nether_star_cake（生地）
- Farm & Charm: crafting_bowl dough（粉・酵母）
- ExtraDelight: honey_ham（バター）、frosting_* 16色（バター）
- ExtraDelight × Hearth and Harvest 調理油統合: mixing_bowl 13件 + Create mixing 7件で `extradelight:oil_fluid` を `#c:cooking_oil` に変更（HH の `hearthandharvest:cooking_oil` 流体も同一タグ）
- Create 揚げ物（chips / fries 等 6件）: `extradelight:frying_oil` → `#c:cooking_oil`（Cooks Collection / HH / ED の油瓶が使える）
- `extradelight:frying_oil` タグ自体にも `#c:cooking_oil` を追加

**Create / JEI について:** レシピの**出力**は常に1つの具体 ID で表示されます（タグ出力は不可）。入力側がタグ化されていれば、JEI で油スロットを切替えたときに HH / ED 流体などが順番に見えます。Cooks Collection の `cooking_oil` は**アイテムのみ**（流体なし）のため、Basin の流体スロットには出ず、揚げ物など**アイテムタグ**参照レシピで使えます。

**ExtraDelight `oil_fluid` を使いたい場合（推奨経路）:**
1. HH / Cooks Collection の油瓶 → クラフトで `extradelight:cooking_oil` に変換
2. 油瓶×4 + バケツ → `extradelight:oil_fluid_bucket`（`#c:cooking_oil` 対応）
3. Create Mixer: HH の `cooking_oil` 流体 250mB → `extradelight:oil_fluid` 250mB

Create 本体の dough クラフトは既に `#c:flours/wheat` を使用しているため上書き不要。

## ユーザー定義 JSON

配置先: `config/universalingredientbridge/user_tags.json`

例: [docs/user_tags.example.json](docs/user_tags.example.json)

- 標準定義へ **追加**（replace しない）
- 不正な ID / タグ形式はログしてスキップ（起動は継続）
- 検証後、`config/universalingredientbridge/generated_datapack/` へタグ JSON を書き出し、`/reload` または再起動で反映

## Config

`config/universalingredientbridge-common.toml`（COMMON）

| キー | 説明 |
|------|------|
| `general.enableAll` | マスタースイッチ |
| `general.enableItemTagUnification` | Item タグ関連条件 |
| `general.enableFluidTagUnification` | Fluid タグ関連条件 |
| `general.enableRecipeCompatibility` | レシピ互換の読み込み |
| `general.debugLogging` | 詳細ログ |
| `modules.*` | MOD グループ別スイッチ（farmersdelight, croptopia, create, brewinandchewin, bakeries, letsdo, kaleidoscope, extradelight, other） |

レシピ上書きは `universalingredientbridge:config_enabled` 条件で無効化できる。静的タグ JSON はデータパックとして常に読み込まれる（制限は下記）。

## 既知の制限

- タグの Config 即時無効化はデータパック制約上完全ではない。レシピ互換は条件で確実に切れる。
- パック済み油・塩ブロック化など「特定アイテム専用の梱包レシピ」は互換対象外。
- 特定生地（ベーグル生地等）を汎用生地タグへ置き換えることはしない。
- Pantrywork / Almost Unified と併用時はタグが重複し得るが、`replace=false` のため通常は安全。
- Create Central Kitchen はレシピ JSON が無く、タグ統一が主手段。

## 開発・ビルド方法

```bat
gradlew.bat build
```

開発起動:

```bat
gradlew.bat runClient
gradlew.bat runServer
```

検証手順・結果: [docs/VERIFICATION.md](docs/VERIFICATION.md)

実機確認済み（専用サーバー）: 本MODのみ / Farmer's Delight / Create / FD+Create。タグ解決・レシピクラフト・複数料理MOD一括は未検証。

## GitHub Release

`.github/workflows/release.yml` がビルドした jar を Release に添付します。

- Actions の **Release** で **Run workflow** を押し、タグ名（例: `v1.0.0`）を指定する
- タグを push しても同じ Release が走る

手動実行時は指定タグが作成され、そのタグに Release が作られます。

Actions のタグ入力欄は、この workflow がデフォルトブランチに載ったあとに表示されます。

CI の `./gradlew build` は Maven Central の一時的な 429 に備え、最大 3 回まで再試行します。

## プロジェクト構成

```
src/main/java/com/coffin299/universalingredientbridge/
  UniversalIngredientBridge.java
  compat/ conditions/ config/ diagnostics/ reload/ tags/ validation/
src/main/resources/data/
  c/tags/item|fluid/...
  <modid>/recipe/...   # 互換上書き
```

## ライセンス

Apache License 2.0
