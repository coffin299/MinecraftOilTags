package com.coffin299.universalingredientbridge.tags;

import com.coffin299.universalingredientbridge.UniversalIngredientBridge;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;

/**
 * 本 MOD が扱う共通タグキーの定数。
 * データパック側の JSON パスと対応させる。
 */
public final class CommonTagKeys {
    private CommonTagKeys() {
    }

    // ---- Item tags (canonical / ecosystem) ----
    public static final TagKey<Item> COOKING_OIL = item("cooking_oil");
    public static final TagKey<Item> COOKINGOIL = item("cookingoil");
    public static final TagKey<Item> OLIVE_OILS = item("olive_oils");
    public static final TagKey<Item> VEGETABLE_OIL = item("vegetable_oil");
    public static final TagKey<Item> FOODS_COOKING_OIL = item("foods/cooking_oil");
    public static final TagKey<Item> FOODS_VEGETABLE_OIL = item("foods/vegetable_oil");
    public static final TagKey<Item> BUTTER = item("butter");
    public static final TagKey<Item> BUTTERS = item("butters");
    public static final TagKey<Item> FOODS_BUTTER = item("foods/butter");
    public static final TagKey<Item> FLOUR = item("flour");
    public static final TagKey<Item> FLOURS = item("flours");
    public static final TagKey<Item> FLOURS_WHEAT = item("flours/wheat");
    public static final TagKey<Item> FOODS_FLOUR = item("foods/flour");
    public static final TagKey<Item> SALT = item("salt");
    public static final TagKey<Item> SALTS = item("salts");
    public static final TagKey<Item> DUSTS_SALT = item("dusts/salt");
    public static final TagKey<Item> FOODS_SALT = item("foods/salt");
    public static final TagKey<Item> SUGARS = item("sugars");
    public static final TagKey<Item> FOODS_SUGAR = item("foods/sugar");
    public static final TagKey<Item> DOUGHS = item("doughs");
    public static final TagKey<Item> FOODS_DOUGH = item("foods/dough");
    public static final TagKey<Item> VINEGAR = item("vinegar");
    public static final TagKey<Item> FOODS_VINEGAR = item("foods/vinegar");
    public static final TagKey<Item> CHEESE = item("cheese");
    public static final TagKey<Item> CHEESES = item("cheeses");
    public static final TagKey<Item> FOODS_CHEESE = item("foods/cheese");
    public static final TagKey<Item> FOODS_MILK = item("foods/milk");
    public static final TagKey<Item> MILKS = item("milks");
    public static final TagKey<Item> DRINKS_MILK = item("drinks/milk");
    public static final TagKey<Item> EGGS = item("eggs");
    public static final TagKey<Item> FOODS_EGG = item("foods/egg");
    public static final TagKey<Item> FOODS_YEAST = item("foods/yeast");
    public static final TagKey<Item> FOODS_RICE = item("foods/rice");
    public static final TagKey<Item> FOODS_BREAD = item("foods/bread");
    public static final TagKey<Item> FOODS_VEGETABLE = item("foods/vegetable");
    public static final TagKey<Item> FOODS_FRUIT = item("foods/fruit");
    public static final TagKey<Item> FOODS_RAW_MEAT = item("foods/raw_meat");
    public static final TagKey<Item> FOODS_COOKED_MEAT = item("foods/cooked_meat");
    public static final TagKey<Item> FOODS_RAW_FISH = item("foods/raw_fish");
    public static final TagKey<Item> FOODS_COOKED_FISH = item("foods/cooked_fish");
    public static final TagKey<Item> FOODS_MEAT = item("foods/meat");

    // ---- Fluid tags ----
    public static final TagKey<Fluid> FLUID_COOKING_OIL = fluid("cooking_oil");
    public static final TagKey<Fluid> FLUID_VEGETABLE_OIL = fluid("vegetable_oil");
    public static final TagKey<Fluid> FLUID_BUTTER = fluid("butter");
    public static final TagKey<Fluid> FLUID_MILK = fluid("milk");
    public static final TagKey<Fluid> FLUID_VINEGAR = fluid("vinegar");
    public static final TagKey<Fluid> FLUID_BEER = fluid("beer");
    public static final TagKey<Fluid> FLUID_WINE = fluid("wine");
    public static final TagKey<Fluid> FLUID_JUICE = fluid("juice");
    public static final TagKey<Fluid> FLUID_TEA = fluid("tea");
    public static final TagKey<Fluid> FLUID_BROTH = fluid("broth");

    /**
     * c: 名前空間の Item タグを作る。
     */
    private static TagKey<Item> item(String path) {
        // c 名前空間で TagKey を構築する
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", path));
    }

    /**
     * c: 名前空間の Fluid タグを作る。
     */
    private static TagKey<Fluid> fluid(String path) {
        // c 名前空間で TagKey を構築する
        return TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath("c", path));
    }

    /**
     * ログ用に MOD 自身の名前空間タグも必要になった場合のヘルパ。
     */
    public static ResourceLocation uib(String path) {
        // 本 MOD の ResourceLocation
        return ResourceLocation.fromNamespaceAndPath(UniversalIngredientBridge.MOD_ID, path);
    }
}
