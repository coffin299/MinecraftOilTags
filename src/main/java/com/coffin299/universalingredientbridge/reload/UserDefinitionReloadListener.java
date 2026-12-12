package com.coffin299.universalingredientbridge.reload;

import com.coffin299.universalingredientbridge.UniversalIngredientBridge;
import com.coffin299.universalingredientbridge.config.ModConfigs;
import com.coffin299.universalingredientbridge.validation.RegistryIdValidator;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.neoforged.fml.loading.FMLPaths;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * config/universalingredientbridge/user_tags.json を読み込み検証する。
 * 標準データパックへは追記せず、診断と将来の動的適用の入口とする。
 * 不正 JSON でもサーバー起動を落とさない。
 */
public class UserDefinitionReloadListener extends SimplePreparableReloadListener<UserDefinitionReloadListener.UserTagDefinitions> {
    // JSON パーサ
    private static final Gson GSON = new Gson();
    // 直近の読み込み結果
    private static volatile UserTagDefinitions lastLoaded = UserTagDefinitions.empty();

    /**
     * ユーザー定義 JSON の絶対パスを返す。
     */
    public static Path userTagsPath() {
        // ゲームディレクトリ配下の config を使う
        return FMLPaths.CONFIGDIR.get()
                .resolve(UniversalIngredientBridge.MOD_ID)
                .resolve("user_tags.json");
    }

    /**
     * 直近のユーザー定義を返す。
     */
    public static UserTagDefinitions getLastLoaded() {
        // スナップショット
        return lastLoaded;
    }

    @Override
    protected UserTagDefinitions prepare(ResourceManager resourceManager, ProfilerFiller profiler) {
        // ゲームディレクトリ基準のパスを構築する
        Path path = userTagsPath();
        // ファイルが無ければ空定義
        if (!Files.isRegularFile(path)) {
            // 初回用テンプレートを可能な範囲で用意する
            tryWriteTemplate(path);
            return UserTagDefinitions.empty();
        }
        // 読み込み
        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            // JSON ルート
            JsonObject root = GSON.fromJson(reader, JsonObject.class);
            // null ルートは空
            if (root == null) {
                UniversalIngredientBridge.LOGGER.warn("[UIB] user_tags.json is empty.");
                return UserTagDefinitions.empty();
            }
            // item_tags / fluid_tags をパースする
            Map<String, List<String>> itemTags = parseTagMap(root.get("item_tags"), false);
            Map<String, List<String>> fluidTags = parseTagMap(root.get("fluid_tags"), true);
            // 結果
            return new UserTagDefinitions(itemTags, fluidTags);
        } catch (IOException | RuntimeException ex) {
            // 破損 JSON / IO 失敗でも起動継続（JsonParseException は RuntimeException 配下）
            UniversalIngredientBridge.LOGGER.error(
                    "[UIB] Failed to parse user_tags.json; ignoring user definitions.", ex
            );
            return UserTagDefinitions.empty();
        }
    }

    @Override
    protected void apply(UserTagDefinitions data, ResourceManager resourceManager, ProfilerFiller profiler) {
        // 直近結果を保存する
        lastLoaded = data;
        // 件数ログ
        UniversalIngredientBridge.LOGGER.info(
                "[UIB] User definitions loaded: itemTagKeys={} fluidTagKeys={}",
                data.itemTags().size(),
                data.fluidTags().size()
        );
        // Debug 時は中身も出す
        if (ModConfigs.CONFIG.debugLogging.get()) {
            // item
            data.itemTags().forEach((tag, ids) ->
                    UniversalIngredientBridge.LOGGER.debug("[UIB] user item tag {} -> {}", tag, ids));
            // fluid
            data.fluidTags().forEach((tag, ids) ->
                    UniversalIngredientBridge.LOGGER.debug("[UIB] user fluid tag {} -> {}", tag, ids));
        }
        // 生成 datapack へ書き出し、次回 /reload または再起動で反映させる
        try {
            // タグ JSON を生成する
            UserTagDatapackWriter.write(data);
            // 案内
            if (!data.itemTags().isEmpty() || !data.fluidTags().isEmpty()) {
                UniversalIngredientBridge.LOGGER.info(
                        "[UIB] Wrote user tags into {}. Run /reload (or restart) to apply.",
                        UserTagPackSupport.PACK_ROOT
                );
            }
        } catch (Exception ex) {
            // 書き込み失敗でも起動継続
            UniversalIngredientBridge.LOGGER.error("[UIB] Failed to write user tag datapack.", ex);
        }
    }

    /**
     * タグマップを検証しながら読み取る。
     */
    private static Map<String, List<String>> parseTagMap(JsonElement element, boolean fluid) {
        // 結果
        Map<String, List<String>> map = new LinkedHashMap<>();
        // 欠落は空
        if (element == null || !element.isJsonObject()) {
            return map;
        }
        // 各エントリ
        JsonObject obj = element.getAsJsonObject();
        // キー走査
        for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
            // タグキー
            String tagKey = entry.getKey();
            // タグ形式チェック
            if (!RegistryIdValidator.isValidTagKey(tagKey)) {
                UniversalIngredientBridge.LOGGER.error("[UIB] Invalid tag key in user_tags.json: {}", tagKey);
                continue;
            }
            // 値は配列必須
            if (!entry.getValue().isJsonArray()) {
                UniversalIngredientBridge.LOGGER.error("[UIB] Tag {} must map to a JSON array.", tagKey);
                continue;
            }
            // ID 収集
            List<String> rawIds = new ArrayList<>();
            // 配列要素
            for (JsonElement idElement : entry.getValue().getAsJsonArray()) {
                // 文字列以外は拒否
                if (!idElement.isJsonPrimitive() || !idElement.getAsJsonPrimitive().isString()) {
                    UniversalIngredientBridge.LOGGER.error("[UIB] Non-string id under tag {}", tagKey);
                    continue;
                }
                // 追加
                rawIds.add(idElement.getAsString());
            }
            // 検証フィルタ
            List<String> valid = RegistryIdValidator.filterValidIds(rawIds, fluid);
            // 空でなければ登録
            if (!valid.isEmpty()) {
                map.put(tagKey, valid);
            }
        }
        // 完了
        return map;
    }

    /**
     * テンプレート JSON を作成する（既存があれば何もしない）。
     */
    private static void tryWriteTemplate(Path path) {
        try {
            // 親ディレクトリ作成
            Path parent = path.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            // 既にあれば終了
            if (Files.exists(path)) {
                return;
            }
            // サンプル内容
            String template = """
                    {
                      "item_tags": {
                        "c:cooking_oil": [
                        ],
                        "c:flours": [
                        ]
                      },
                      "fluid_tags": {
                        "c:cooking_oil": [
                        ]
                      }
                    }
                    """;
            // 書き込み
            Files.writeString(path, template, StandardCharsets.UTF_8);
            // 案内
            UniversalIngredientBridge.LOGGER.info("[UIB] Created template {}", path.toAbsolutePath());
        } catch (IOException ex) {
            // 失敗しても起動継続
            UniversalIngredientBridge.LOGGER.debug("[UIB] Could not write user_tags template: {}", ex.toString());
        }
    }

    /**
     * ユーザー定義の保持型。
     */
    public record UserTagDefinitions(Map<String, List<String>> itemTags, Map<String, List<String>> fluidTags) {
        /**
         * 空定義。
         */
        public static UserTagDefinitions empty() {
            // 空マップ
            return new UserTagDefinitions(Map.of(), Map.of());
        }
    }
}
