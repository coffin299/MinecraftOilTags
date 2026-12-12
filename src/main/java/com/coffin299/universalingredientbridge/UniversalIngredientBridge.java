package com.coffin299.universalingredientbridge;

import com.coffin299.universalingredientbridge.compat.CompatModules;
import com.coffin299.universalingredientbridge.conditions.ConfigEnabledCondition;
import com.coffin299.universalingredientbridge.config.ModConfigs;
import com.coffin299.universalingredientbridge.diagnostics.StartupDiagnostics;
import com.coffin299.universalingredientbridge.reload.UserDefinitionReloadListener;
import com.coffin299.universalingredientbridge.reload.UserTagPackSupport;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.slf4j.Logger;

/**
 * UniversalIngredientBridge のエントリポイント。
 * タグ統一・レシピ互換・ユーザー拡張・診断を束ねる。
 */
@Mod(UniversalIngredientBridge.MOD_ID)
public class UniversalIngredientBridge {
    // mods.toml と一致させる Mod ID
    public static final String MOD_ID = "universalingredientbridge";
    // 共通ロガー
    public static final Logger LOGGER = LogUtils.getLogger();

    // 条件コーデック登録用 DeferredRegister
    private static final DeferredRegister<MapCodec<? extends ICondition>> CONDITION_CODECS =
            DeferredRegister.create(NeoForgeRegistries.Keys.CONDITION_CODECS, MOD_ID);

    static {
        // Config ゲート条件を登録する
        CONDITION_CODECS.register("config_enabled", () -> ConfigEnabledCondition.CODEC);
    }

    public UniversalIngredientBridge(IEventBus modEventBus, ModContainer modContainer) {
        // 条件コーデックをイベントバスへ登録する
        CONDITION_CODECS.register(modEventBus);
        // 共通セットアップ
        modEventBus.addListener(this::commonSetup);
        // ユーザー定義 datapack を登録する
        modEventBus.addListener(this::onAddPackFinders);
        // サーバー設定を登録する
        modContainer.registerConfig(ModConfig.Type.COMMON, ModConfigs.SPEC);
        // リロードリスナーをゲームバスへ接続する
        NeoForge.EVENT_BUS.addListener(this::onAddReloadListeners);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // 起動診断はメインスレッドで実行する
        event.enqueueWork(() -> {
            // 検出モジュールをログへ出す
            CompatModules.logDetectedMods();
            // 設定と互換機能の概要を出す
            StartupDiagnostics.logStartupSummary();
        });
    }

    private void onAddReloadListeners(AddReloadListenerEvent event) {
        // ユーザー定義 JSON の読み込みをリロード対象へ追加する
        event.addListener(new UserDefinitionReloadListener());
    }

    private void onAddPackFinders(AddPackFindersEvent event) {
        // ユーザー定義から生成した datapack をサーバー側へ公開する
        UserTagPackSupport.registerPack(event);
    }
}
