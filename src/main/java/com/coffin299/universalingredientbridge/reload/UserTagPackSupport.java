package com.coffin299.universalingredientbridge.reload;

import com.coffin299.universalingredientbridge.UniversalIngredientBridge;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.event.AddPackFindersEvent;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

/**
 * ユーザー定義タグ用の生成 datapack を登録する。
 */
public final class UserTagPackSupport {
    // 生成 datapack のルート（ゲームディレクトリ相対）
    public static final Path PACK_ROOT = FMLPaths.GAMEDIR.get()
            .resolve("config")
            .resolve(UniversalIngredientBridge.MOD_ID)
            .resolve("generated_datapack");

    private UserTagPackSupport() {
    }

    /**
     * AddPackFindersEvent でサーバー datapack として登録する。
     */
    public static void registerPack(AddPackFindersEvent event) {
        // サーバー用のみ
        if (event.getPackType() != PackType.SERVER_DATA) {
            return;
        }
        try {
            // ディレクトリを確保する
            Files.createDirectories(PACK_ROOT);
            // pack.mcmeta が無ければ作る
            ensurePackMeta();
        } catch (Exception ex) {
            // 失敗しても本体は動かす
            UniversalIngredientBridge.LOGGER.error("[UIB] Failed to prepare user tag datapack dir.", ex);
            return;
        }
        // Pack 情報
        PackLocationInfo location = new PackLocationInfo(
                UniversalIngredientBridge.MOD_ID + "_user_tags",
                Component.literal("UIB User Tags"),
                PackSource.BUILT_IN,
                Optional.empty()
        );
        // 選択設定（必須・デフォルト有効・隠さない）
        PackSelectionConfig selection = new PackSelectionConfig(true, Pack.Position.TOP, false);
        // パス供給
        Pack.ResourcesSupplier supplier = new PathPackResources.PathResourcesSupplier(PACK_ROOT);
        // Pack 生成
        Pack pack = Pack.readMetaAndCreate(location, supplier, PackType.SERVER_DATA, selection);
        // 成功時のみ追加
        if (pack != null) {
            event.addRepositorySource(consumer -> consumer.accept(pack));
            UniversalIngredientBridge.LOGGER.info("[UIB] Registered user tag datapack at {}", PACK_ROOT);
        }
    }

    /**
     * pack.mcmeta を最低限用意する。
     */
    public static void ensurePackMeta() throws Exception {
        // meta パス
        Path meta = PACK_ROOT.resolve("pack.mcmeta");
        // 既存なら終了
        if (Files.isRegularFile(meta)) {
            return;
        }
        // 内容
        String json = """
                {
                  "pack": {
                    "description": "Universal Ingredient Bridge user tag definitions",
                    "pack_format": 34
                  }
                }
                """;
        // 書き込み
        Files.writeString(meta, json);
    }
}
