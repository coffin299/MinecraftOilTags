package com.coffin299.universalingredientbridge.conditions;

import com.coffin299.universalingredientbridge.config.CompatModule;
import com.coffin299.universalingredientbridge.config.ModConfigs;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.neoforged.neoforge.common.conditions.ICondition;

/**
 * Config とモジュール設定に基づいてデータファイル読み込みをゲートする条件。
 */
public record ConfigEnabledCondition(String feature, String module) implements ICondition {
    // JSON 用コーデック
    public static final MapCodec<ConfigEnabledCondition> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    // 機能名（recipe_compat / item_tags / fluid_tags / any）
                    Codec.STRING.optionalFieldOf("feature", "any").forGetter(ConfigEnabledCondition::feature),
                    // モジュール ID（省略可）
                    Codec.STRING.optionalFieldOf("module", "").forGetter(ConfigEnabledCondition::module)
            ).apply(instance, ConfigEnabledCondition::new)
    );

    @Override
    public boolean test(IContext context) {
        // モジュール文字列を列挙へ変換する（空なら null）
        CompatModule compatModule = module == null || module.isBlank()
                ? null
                : CompatModule.fromId(module);
        // 不明なモジュール ID は安全側で無効にする
        if (module != null && !module.isBlank() && compatModule == null) {
            return false;
        }
        // Config を参照して可否を返す
        return ModConfigs.CONFIG.isFeatureEnabled(feature, compatModule);
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        // 登録済みコーデックを返す
        return CODEC;
    }
}
