# 検証手順と結果

## ビルド

```bat
gradlew.bat build
```

| 項目 | 結果 |
|------|------|
| `gradlew.bat build` | **成功**（2026-12-13） |
| 成果物 | `build/libs/universalingredientbridge-1.0.0.jar` |
| sources | `build/libs/universalingredientbridge-1.0.0-sources.jar` |

## 起動テスト（開発環境 `runServer`）

対象 MOD は `C:\Users\coffi\AppData\Roaming\.minecraft\mods` から `run/mods` へコピーして検証。

| ID | 内容 | 結果 |
|----|------|------|
| T1 | 本 MOD のみ専用サーバー起動 | **成功** — `[UIB] Detected 0 tracked food mod(s).` / `Done` |
| T2 | Farmer's Delight 同梱 | **成功** — `farmersdelight 1.3.4` 検出 / `Done` |
| T3 | Create 同梱 | **成功** — `create 6.0.10` 検出 / `Done` |
| T4 | FD + Create | **成功** — 両 MOD 検出 / `Done` |
| T5 | BAC / Croptopia / 複数料理 MOD | **未検証**（時間都合。JAR はローカルに存在） |
| T6 | タグ解決（`/reload`・ゲーム内確認） | **未検証** |
| T7 | レシピ互換（EMI/クラフト） | **未検証**（ED/HH 調理油のタグ化上書きは追加済み・実機未確認） |
| T8 | ユーザー JSON・Config 無効・不正 JSON | **未検証**（テンプレート生成は T1 で確認） |
| T9 | `gradlew build` | **成功** |

### T1 補足

- ユーザータグ datapack 登録ログあり
- `config/universalingredientbridge/user_tags.json` テンプレート自動生成を確認

対象 MOD 無しのクライアント実機クラフト確認は未実施。未検証項目を「動作確認済み」とはしない。
