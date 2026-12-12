package com.coffin299.universalingredientbridge.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * UniversalIngredientBridge の共通設定。
 * タグ統一・レシピ互換・モジュール別スイッチを管理する。
 */
public final class ModConfigs {
    // 設定ホルダ
    public static final ModConfigs CONFIG;
    // Spec
    public static final ModConfigSpec SPEC;

    static {
        // Builder と設定ホルダを同時に構築する
        var pair = new ModConfigSpec.Builder().configure(ModConfigs::new);
        CONFIG = pair.getLeft();
        SPEC = pair.getRight();
    }

    // 全機能マスタースイッチ
    public final ModConfigSpec.BooleanValue enableAll;
    // Item タグ統一
    public final ModConfigSpec.BooleanValue enableItemTagUnification;
    // Fluid タグ統一
    public final ModConfigSpec.BooleanValue enableFluidTagUnification;
    // レシピ互換
    public final ModConfigSpec.BooleanValue enableRecipeCompatibility;
    // 詳細ログ
    public final ModConfigSpec.BooleanValue debugLogging;
    // モジュール別スイッチ
    public final ModConfigSpec.BooleanValue moduleFarmersDelight;
    public final ModConfigSpec.BooleanValue moduleCroptopia;
    public final ModConfigSpec.BooleanValue moduleCreate;
    public final ModConfigSpec.BooleanValue moduleBrewinAndChewin;
    public final ModConfigSpec.BooleanValue moduleBakeries;
    public final ModConfigSpec.BooleanValue moduleLetsDo;
    public final ModConfigSpec.BooleanValue moduleKaleidoscope;
    public final ModConfigSpec.BooleanValue moduleExtraDelight;
    public final ModConfigSpec.BooleanValue moduleOther;

    private ModConfigs(ModConfigSpec.Builder builder) {
        // 全体機能
        builder.comment("Universal Ingredient Bridge feature switches").push("general");
        // すべて無効にすると互換データは条件で読み込まれない
        enableAll = builder.comment("Master switch for all bridge features.")
                .define("enableAll", true);
        // Item タグ統一
        enableItemTagUnification = builder.comment("Enable common item tag unification contributions.")
                .define("enableItemTagUnification", true);
        // Fluid タグ統一
        enableFluidTagUnification = builder.comment("Enable common fluid tag unification contributions.")
                .define("enableFluidTagUnification", true);
        // レシピ互換
        enableRecipeCompatibility = builder.comment("Enable recipe overrides that switch hard-coded ingredients to tags.")
                .define("enableRecipeCompatibility", true);
        // Debug
        debugLogging = builder.comment("Emit verbose diagnostic logs.")
                .define("debugLogging", false);
        builder.pop();

        // モジュール別
        builder.comment("Per-mod compatibility modules").push("modules");
        moduleFarmersDelight = builder.define("farmersdelight", true);
        moduleCroptopia = builder.define("croptopia", true);
        moduleCreate = builder.define("create", true);
        moduleBrewinAndChewin = builder.define("brewinandchewin", true);
        moduleBakeries = builder.define("bakeries", true);
        moduleLetsDo = builder.define("letsdo", true);
        moduleKaleidoscope = builder.define("kaleidoscope", true);
        moduleExtraDelight = builder.define("extradelight", true);
        moduleOther = builder.define("other", true);
        builder.pop();
    }

    /**
     * 機能種別とモジュールが有効か判定する。
     */
    public boolean isFeatureEnabled(String feature, CompatModule module) {
        // マスターがオフならすべて無効
        if (!enableAll.get()) {
            return false;
        }
        // 機能別スイッチ
        if ("item_tags".equals(feature) && !enableItemTagUnification.get()) {
            return false;
        }
        if ("fluid_tags".equals(feature) && !enableFluidTagUnification.get()) {
            return false;
        }
        if ("recipe_compat".equals(feature) && !enableRecipeCompatibility.get()) {
            return false;
        }
        // モジュール未指定なら機能スイッチのみ
        if (module == null) {
            return true;
        }
        // モジュール別スイッチ
        return isModuleEnabled(module);
    }

    /**
     * モジュール単体の有効判定。
     */
    public boolean isModuleEnabled(CompatModule module) {
        // モジュールごとに対応する設定を返す
        return switch (module) {
            case FARMERSDELIGHT -> moduleFarmersDelight.get();
            case CROPTOPIA -> moduleCroptopia.get();
            case CREATE -> moduleCreate.get();
            case BREWINANDCHEWIN -> moduleBrewinAndChewin.get();
            case BAKERIES -> moduleBakeries.get();
            case LETSDO -> moduleLetsDo.get();
            case KALEIDOSCOPE -> moduleKaleidoscope.get();
            case EXTRADELIGHT -> moduleExtraDelight.get();
            case OTHER -> moduleOther.get();
        };
    }

    private ModConfigs() {
        throw new UnsupportedOperationException();
    }
}
