package com.coffin299.universalingredientbridge.reload;

import com.coffin299.universalingredientbridge.UniversalIngredientBridge;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * ユーザー定義を generated_datapack 配下のタグ JSON へ書き出す。
 */
public final class UserTagDatapackWriter {
    // 整形 JSON
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private UserTagDatapackWriter() {
    }

    /**
     * Item / Fluid タグファイルを生成する。
     */
    public static void write(UserDefinitionReloadListener.UserTagDefinitions data) throws Exception {
        // pack.mcmeta を確保する
        UserTagPackSupport.ensurePackMeta();
        // 古いユーザー生成タグを掃除してから書き直す
        Path dataRoot = UserTagPackSupport.PACK_ROOT.resolve("data");
        // data ディレクトリ確保
        Files.createDirectories(dataRoot);
        // item tags
        writeTagGroup(dataRoot, "item", data.itemTags());
        // fluid tags
        writeTagGroup(dataRoot, "fluid", data.fluidTags());
    }

    /**
     * タグ種別ごとのファイル群を書く。
     */
    private static void writeTagGroup(Path dataRoot, String registryPath, Map<String, List<String>> tags) throws Exception {
        // 各タグ
        for (Map.Entry<String, List<String>> entry : tags.entrySet()) {
            // タグキーをパースする
            ResourceLocation tagId = ResourceLocation.tryParse(entry.getKey());
            // 不正ならスキップ
            if (tagId == null) {
                continue;
            }
            // 値リスト
            List<String> ids = entry.getValue();
            // 空はスキップ
            if (ids == null || ids.isEmpty()) {
                continue;
            }
            // 出力パス data/<ns>/tags/<item|fluid>/<path>.json
            Path out = dataRoot
                    .resolve(tagId.getNamespace())
                    .resolve("tags")
                    .resolve(registryPath)
                    .resolve(tagId.getPath() + ".json");
            // 親ディレクトリ作成
            Files.createDirectories(out.getParent());
            // JSON 構築
            JsonObject root = new JsonObject();
            // replace しない
            root.addProperty("replace", false);
            // values
            JsonArray values = new JsonArray();
            // 各 ID は optional
            for (String id : ids) {
                // optional オブジェクト
                JsonObject opt = new JsonObject();
                // id
                opt.addProperty("id", id);
                // required false
                opt.addProperty("required", false);
                // 追加
                values.add(opt);
            }
            // values を載せる
            root.add("values", values);
            // 書き込み
            Files.writeString(out, GSON.toJson(root), StandardCharsets.UTF_8);
            // debug
            UniversalIngredientBridge.LOGGER.debug("[UIB] Wrote user tag file {}", out);
        }
    }
}
