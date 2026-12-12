package com.coffin299.universalingredientbridge.validation;

import com.coffin299.universalingredientbridge.UniversalIngredientBridge;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

/**
 * ユーザー定義 JSON の Registry ID / タグ形式を検証する。
 */
public final class RegistryIdValidator {
    private RegistryIdValidator() {
    }

    /**
     * item 用 ID 文字列が妥当か検証する。
     */
    public static boolean isValidItemId(String raw) {
        // 空は不正
        if (raw == null || raw.isBlank()) {
            return false;
        }
        // ResourceLocation としてパースできるか
        ResourceLocation id = ResourceLocation.tryParse(raw);
        // パース失敗は不正
        if (id == null) {
            return false;
        }
        // レジストリ存在は実行時に確認（未導入 MOD は許容し警告）
        if (!BuiltInRegistries.ITEM.containsKey(id)) {
            // 未解決として debug/warn
            UniversalIngredientBridge.LOGGER.warn("[UIB] Unresolved item id in user definition: {}", raw);
        }
        // 形式が正しければ受理（未導入でもクラッシュさせない）
        return true;
    }

    /**
     * fluid 用 ID 文字列が妥当か検証する。
     */
    public static boolean isValidFluidId(String raw) {
        // 空は不正
        if (raw == null || raw.isBlank()) {
            return false;
        }
        // ResourceLocation としてパースできるか
        ResourceLocation id = ResourceLocation.tryParse(raw);
        // パース失敗は不正
        if (id == null) {
            return false;
        }
        // レジストリ存在確認
        if (!BuiltInRegistries.FLUID.containsKey(id)) {
            // 未解決警告
            UniversalIngredientBridge.LOGGER.warn("[UIB] Unresolved fluid id in user definition: {}", raw);
        }
        // 形式 OK なら受理
        return true;
    }

    /**
     * タグキー文字列（namespace:path）が妥当か検証する。
     */
    public static boolean isValidTagKey(String raw) {
        // 空は不正
        if (raw == null || raw.isBlank()) {
            return false;
        }
        // タグ参照の # はキー側では不要
        if (raw.startsWith("#")) {
            return false;
        }
        // ResourceLocation としてパース
        return ResourceLocation.tryParse(raw) != null;
    }

    /**
     * 不正エントリを集めつつ有効 ID だけ返す。
     */
    public static List<String> filterValidIds(List<String> input, boolean fluid) {
        // 結果リスト
        List<String> out = new ArrayList<>();
        // 入力が null なら空
        if (input == null) {
            return out;
        }
        // 各要素を検証する
        for (String raw : input) {
            // 形式チェック
            boolean ok = fluid ? isValidFluidId(raw) : isValidItemId(raw);
            // 有効なら追加
            if (ok) {
                out.add(raw);
            } else {
                // 不正形式をログする
                UniversalIngredientBridge.LOGGER.error("[UIB] Rejected invalid registry id: {}", raw);
            }
        }
        // フィルタ結果
        return out;
    }
}
