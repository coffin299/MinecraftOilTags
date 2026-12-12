package com.coffin299.universalingredientbridge.compat;

import com.coffin299.universalingredientbridge.UniversalIngredientBridge;
import com.coffin299.universalingredientbridge.config.CompatModule;
import com.coffin299.universalingredientbridge.config.ModConfigs;
import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.IModInfo;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 対応対象 MOD の検出とモジュール対応表。
 */
public final class CompatModules {
    // 監視対象 modId → 所属モジュール
    private static final Map<String, CompatModule> TRACKED = new LinkedHashMap<>();

    static {
        // Farmer's Delight
        TRACKED.put("farmersdelight", CompatModule.FARMERSDELIGHT);
        // Croptopia
        TRACKED.put("croptopia", CompatModule.CROPTOPIA);
        // Create 系
        TRACKED.put("create", CompatModule.CREATE);
        TRACKED.put("ratatouille", CompatModule.CREATE);
        TRACKED.put("create_central_kitchen", CompatModule.CREATE);
        // Brewin' And Chewin'
        TRACKED.put("brewinandchewin", CompatModule.BREWINANDCHEWIN);
        // Bakeries
        TRACKED.put("bakeries", CompatModule.BAKERIES);
        // Let's Do
        TRACKED.put("farm_and_charm", CompatModule.LETSDO);
        TRACKED.put("bakery", CompatModule.LETSDO);
        TRACKED.put("herbalbrews", CompatModule.LETSDO);
        // Kaleidoscope
        TRACKED.put("kaleidoscope_cookery", CompatModule.KALEIDOSCOPE);
        TRACKED.put("kaleidoscope_world_liquor", CompatModule.KALEIDOSCOPE);
        TRACKED.put("kaleidoscopetavern", CompatModule.KALEIDOSCOPE);
        // ExtraDelight
        TRACKED.put("extradelight", CompatModule.EXTRADELIGHT);
        // その他料理系
        TRACKED.put("culturaldelights", CompatModule.OTHER);
        TRACKED.put("cookscollection", CompatModule.OTHER);
        TRACKED.put("hearthandharvest", CompatModule.OTHER);
        TRACKED.put("yeastnfeast", CompatModule.OTHER);
        TRACKED.put("caupona", CompatModule.OTHER);
        TRACKED.put("aquaculture", CompatModule.OTHER);
    }

    private CompatModules() {
    }

    /**
     * 検出した対応 MOD とバージョン・モジュール状態をログする。
     */
    public static void logDetectedMods() {
        // ヘッダ
        UniversalIngredientBridge.LOGGER.info("[UIB] Scanning tracked food mods...");
        // 検出数
        int found = 0;
        // 追跡対象を走査する
        for (Map.Entry<String, CompatModule> entry : TRACKED.entrySet()) {
            // modId
            String modId = entry.getKey();
            // モジュール
            CompatModule module = entry.getValue();
            // 導入済みか
            if (ModList.get().isLoaded(modId)) {
                // バージョン取得
                String version = ModList.get().getModContainerById(modId)
                        .map(container -> container.getModInfo())
                        .map(IModInfo::getVersion)
                        .map(Object::toString)
                        .orElse("unknown");
                // モジュール有効状態
                boolean enabled = ModConfigs.CONFIG.isModuleEnabled(module);
                // 検出ログ
                UniversalIngredientBridge.LOGGER.info(
                        "[UIB] Detected mod {} version={} module={} enabled={}",
                        modId, version, module.id(), enabled
                );
                // カウント
                found++;
            } else if (ModConfigs.CONFIG.debugLogging.get()) {
                // Debug 時のみ未検出を出す
                UniversalIngredientBridge.LOGGER.debug("[UIB] Tracked mod not present: {}", modId);
            }
        }
        // 合計
        UniversalIngredientBridge.LOGGER.info("[UIB] Detected {} tracked food mod(s).", found);
    }

    /**
     * 追跡対象テーブルを返す。
     */
    public static Map<String, CompatModule> tracked() {
        // 不変化せず参照のみ（読み取り用途）
        return TRACKED;
    }
}
