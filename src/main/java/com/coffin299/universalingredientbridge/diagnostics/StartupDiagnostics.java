package com.coffin299.universalingredientbridge.diagnostics;

import com.coffin299.universalingredientbridge.UniversalIngredientBridge;
import com.coffin299.universalingredientbridge.config.CompatModule;
import com.coffin299.universalingredientbridge.config.ModConfigs;

/**
 * 起動時の設定状態と互換機能概要をログする。
 */
public final class StartupDiagnostics {
    // データパック側で同梱しているレシピ互換ファイル数（手動メンテ）
    public static final int BUNDLED_RECIPE_COMPAT_COUNT = 52;
    // データパック側で同梱している主要な Item タグファイル数（手動メンテ）
    public static final int BUNDLED_ITEM_TAG_FILE_COUNT = 33;
    // データパック側で同梱している主要な Fluid タグファイル数（手動メンテ）
    public static final int BUNDLED_FLUID_TAG_FILE_COUNT = 10;

    private StartupDiagnostics() {
    }

    /**
     * 設定サマリを起動ログへ出力する。
     */
    public static void logStartupSummary() {
        // Config 参照
        ModConfigs cfg = ModConfigs.CONFIG;
        // マスター
        UniversalIngredientBridge.LOGGER.info(
                "[UIB] enableAll={} itemTags={} fluidTags={} recipeCompat={} debug={}",
                cfg.enableAll.get(),
                cfg.enableItemTagUnification.get(),
                cfg.enableFluidTagUnification.get(),
                cfg.enableRecipeCompatibility.get(),
                cfg.debugLogging.get()
        );
        // 無効モジュールを列挙する
        StringBuilder disabled = new StringBuilder();
        // 全モジュールを確認する
        for (CompatModule module : CompatModule.values()) {
            // 無効なら追記する
            if (!cfg.isModuleEnabled(module)) {
                // 区切り
                if (!disabled.isEmpty()) {
                    disabled.append(", ");
                }
                // ID
                disabled.append(module.id());
            }
        }
        // 無効モジュールログ
        if (disabled.isEmpty()) {
            UniversalIngredientBridge.LOGGER.info("[UIB] All compat modules enabled.");
        } else {
            UniversalIngredientBridge.LOGGER.info("[UIB] Disabled compat modules: {}", disabled);
        }
        // 同梱データ件数（静的）
        UniversalIngredientBridge.LOGGER.info(
                "[UIB] Bundled data: itemTagFiles≈{} fluidTagFiles≈{} recipeCompat≈{}",
                BUNDLED_ITEM_TAG_FILE_COUNT,
                BUNDLED_FLUID_TAG_FILE_COUNT,
                BUNDLED_RECIPE_COMPAT_COUNT
        );
        // タグはデータパックのため Config 即時無効化に限界がある旨
        UniversalIngredientBridge.LOGGER.info(
                "[UIB] Note: recipe overrides honor config via conditions; static tag JSONs always load with the datapack."
        );
    }
}
