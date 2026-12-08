package dev.arakiel.iceandfirecommunitydelight;

import dev.arakiel.iceandfirecommunitydelight.item.ConsumableItem;
import dev.arakiel.iceandfirecommunitydelight.item.OnHitKnifeItem;
import dev.arakiel.iceandfirecommunitydelight.util.DragonExplosiveFoodHelper;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

import vectorwing.farmersdelight.common.item.DrinkableItem;
import vectorwing.farmersdelight.common.item.PlaceableItem;

/**
 * Item registry matching Ice and Fire Delight 0.2.6.
 *
 * <p>All consumption effects live in {@link FoodValues} and are rendered automatically by Farmer's
 * Delight's item implementations. The custom consumable subclass remains only for the explosion
 * trigger used by dragon special food.</p>
 */
public final class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(IceAndFireDelight.MOD_ID, Registries.ITEM);

    // Ingredients and meat
    public static final RegistrySupplier<Item> ECTOPLASM_JELLY =
            edible("ectoplasm_jelly", Rarity.COMMON, 64, () -> FoodValues.ECTOPLASM_JELLY);
    public static final RegistrySupplier<Item> DRAGON_OMELET =
            edible("dragon_omelet", Rarity.RARE, 8, () -> FoodValues.DRAGON_OMELET);
    public static final RegistrySupplier<Item> DRAGON_OMELET_SLICE =
            edible("dragon_omelet_slice", Rarity.COMMON, 64, () -> FoodValues.DRAGON_OMELET_SLICE);

    public static final RegistrySupplier<Item> MYRMEX_JUNGLE_RESIN_COOKIE =
            edibleWithTooltip("myrmex_jungle_resin_cookie", Rarity.COMMON, 64,
                    () -> FoodValues.MYRMEX_JUNGLE_RESIN_COOKIE,
                    "item.iceandfirecommunitydelight.tooltip.myrmex_type_jungle");
    public static final RegistrySupplier<Item> MYRMEX_DESERT_RESIN_COOKIE =
            edibleWithTooltip("myrmex_desert_resin_cookie", Rarity.COMMON, 64,
                    () -> FoodValues.MYRMEX_DESERT_RESIN_COOKIE,
                    "item.iceandfirecommunitydelight.tooltip.myrmex_type_desert");
    public static final RegistrySupplier<Item> MYRMEX_JUNGLE_RESIN_JELLY =
            edibleWithTooltip("myrmex_jungle_resin_jelly", Rarity.COMMON, 64,
                    () -> FoodValues.MYRMEX_JUNGLE_RESIN_JELLY,
                    "item.iceandfirecommunitydelight.tooltip.myrmex_type_jungle");
    public static final RegistrySupplier<Item> MYRMEX_DESERT_RESIN_JELLY =
            edibleWithTooltip("myrmex_desert_resin_jelly", Rarity.COMMON, 64,
                    () -> FoodValues.MYRMEX_DESERT_RESIN_JELLY,
                    "item.iceandfirecommunitydelight.tooltip.myrmex_type_desert");
    public static final RegistrySupplier<Item> SHINY_CHIPS =
            edible("shiny_chips", Rarity.COMMON, 64, () -> FoodValues.SHINY_CHIPS);
    public static final RegistrySupplier<Item> SPICY_SHINY_CHIPS =
            edible("spicy_shiny_chips", Rarity.UNCOMMON, 64, () -> FoodValues.SPICY_SHINY_CHIPS);

    public static final RegistrySupplier<Item> SEA_SERPENT_MEAT =
            edible("sea_serpent_meat", Rarity.COMMON, 64, () -> FoodValues.SEA_SERPENT_MEAT);
    public static final RegistrySupplier<Item> COOKED_SEA_SERPENT_MEAT =
            edible("cooked_sea_serpent_meat", Rarity.COMMON, 64, () -> FoodValues.COOKED_SEA_SERPENT_MEAT);
    public static final RegistrySupplier<Item> TROLL_MEAT =
            edible("troll_meat", Rarity.COMMON, 64, () -> FoodValues.TROLL_MEAT);
    public static final RegistrySupplier<Item> COOKED_TROLL_MEAT =
            edible("cooked_troll_meat", Rarity.COMMON, 64, () -> FoodValues.COOKED_TROLL_MEAT);
    public static final RegistrySupplier<Item> CYCLOPS_MEAT =
            edible("cyclops_meat", Rarity.COMMON, 64, () -> FoodValues.CYCLOPS_MEAT);
    public static final RegistrySupplier<Item> CYCLOPS_STEAK =
            edible("cyclops_steak", Rarity.COMMON, 64, () -> FoodValues.CYCLOPS_STEAK);
    public static final RegistrySupplier<Item> HYDRA_MEAT =
            edible("hydra_meat", Rarity.COMMON, 64, () -> FoodValues.HYDRA_MEAT);
    public static final RegistrySupplier<Item> COOKED_HYDRA_MEAT =
            edible("cooked_hydra_meat", Rarity.COMMON, 64, () -> FoodValues.COOKED_HYDRA_MEAT);

    // Meals and snacks
    public static final RegistrySupplier<Item> SEA_SERPENT_FRESH_SOUP =
            bowl("sea_serpent_fresh_soup", Rarity.COMMON, () -> FoodValues.SEA_SERPENT_FRESH_SOUP);
    public static final RegistrySupplier<Item> HONEY_GLAZED_TROLL_MEAT =
            bowl("honey_glazed_troll_meat", Rarity.COMMON, () -> FoodValues.HONEY_GLAZED_TROLL_MEAT);
    public static final RegistrySupplier<Item> FIRE_DRAGON_RAMEN =
            bowl("fire_dragon_ramen", Rarity.UNCOMMON, () -> FoodValues.FIRE_DRAGON_RAMEN);
    public static final RegistrySupplier<Item> EYE_CHOWDER =
            bowl("eye_chowder", Rarity.RARE, () -> FoodValues.EYE_CHOWDER);
    public static final RegistrySupplier<Item> HYDRA_VENOM_SOUP =
            drinkable("hydra_venom_soup", Rarity.UNCOMMON, 16, () -> FoodValues.HYDRA_VENOM_SOUP, Items.BOWL);
    public static final RegistrySupplier<Item> HONEY_GLAZED_CYCLOPS_EYE =
            edible("honey_glazed_cyclops_eye", Rarity.RARE, 64, () -> FoodValues.HONEY_GLAZED_CYCLOPS_EYE);
    public static final RegistrySupplier<Item> FIRE_DRAGON_TACO =
            edible("fire_dragon_taco", Rarity.UNCOMMON, 64, () -> FoodValues.FIRE_DRAGON_TACO);
    public static final RegistrySupplier<Item> COOL_SANDWICH =
            edible("cool_sandwich", Rarity.UNCOMMON, 64, () -> FoodValues.COOL_SANDWICH);
    public static final RegistrySupplier<Item> LIGHTNING_DRAGON_HOTDOG =
            edible("lightning_dragon_hotdog", Rarity.RARE, 64, () -> FoodValues.LIGHTNING_DRAGON_HOTDOG);
    public static final RegistrySupplier<Item> TROLL_INTESTINES =
            simple("troll_intestines", Rarity.COMMON, 64);

    public static final RegistrySupplier<Item> MINCED_FIRE_FLESH =
            simple("minced_fire_flesh", Rarity.COMMON, 64);
    public static final RegistrySupplier<Item> RAW_FIRE_SAUSAGE =
            simple("raw_fire_sausage", Rarity.COMMON, 16);
    public static final RegistrySupplier<Item> FIRE_SAUSAGE =
            edible("fire_sausage", Rarity.RARE, 16, () -> FoodValues.FIRE_SAUSAGE);
    public static final RegistrySupplier<Item> MINCED_ICE_FLESH =
            simple("minced_ice_flesh", Rarity.COMMON, 64);
    public static final RegistrySupplier<Item> RAW_ICE_SAUSAGE =
            simple("raw_ice_sausage", Rarity.COMMON, 16);
    public static final RegistrySupplier<Item> ICE_SAUSAGE =
            edible("ice_sausage", Rarity.RARE, 16, () -> FoodValues.ICE_SAUSAGE);
    public static final RegistrySupplier<Item> MINCED_LIGHTNING_FLESH =
            simple("minced_lightning_flesh", Rarity.COMMON, 64);
    public static final RegistrySupplier<Item> RAW_LIGHTNING_SAUSAGE =
            simple("raw_lightning_sausage", Rarity.COMMON, 16);
    public static final RegistrySupplier<Item> LIGHTNING_SAUSAGE =
            edible("lightning_sausage", Rarity.RARE, 16, () -> FoodValues.LIGHTNING_SAUSAGE);
    public static final RegistrySupplier<Item> RAW_DRAGON_SPECIAL_SAUSAGE =
            simple("raw_dragon_special_sausage", Rarity.COMMON, 16);
    public static final RegistrySupplier<Item> DRAGON_SPECIAL_SAUSAGE =
            explosive("dragon_special_sausage", Rarity.EPIC, 16, () -> FoodValues.DRAGON_SPECIAL_SAUSAGE,
                    "special_sausage", Level.ExplosionInteraction.MOB);

    public static final RegistrySupplier<Item> FIRE_HEART_WITH_POTATOES_IN_MUSHROOM_SAUCE =
            bowl("fire_heart_with_potatoes_in_mushroom_sauce", Rarity.RARE,
                    () -> FoodValues.FIRE_HEART_WITH_POTATOES_IN_MUSHROOM_SAUCE);
    public static final RegistrySupplier<Item> ICE_HEART_WITH_POTATOES_IN_MUSHROOM_SAUCE =
            bowl("ice_heart_with_potatoes_in_mushroom_sauce", Rarity.RARE,
                    () -> FoodValues.ICE_HEART_WITH_POTATOES_IN_MUSHROOM_SAUCE);
    public static final RegistrySupplier<Item> LIGHTNING_HEART_WITH_POTATOES_IN_MUSHROOM_SAUCE =
            bowl("lightning_heart_with_potatoes_in_mushroom_sauce", Rarity.RARE,
                    () -> FoodValues.LIGHTNING_HEART_WITH_POTATOES_IN_MUSHROOM_SAUCE);

    // Extracts and cocktails
    public static final RegistrySupplier<Item> EMPTY_TUBE =
            simple("empty_tube", Rarity.COMMON, 64);
    public static final RegistrySupplier<Item> FIRE_LILY_EXTRACT =
            extract("fire_lily_extract", () -> FoodValues.FIRE_LILY_EXTRACT);
    public static final RegistrySupplier<Item> FROST_LILY_EXTRACT =
            extract("frost_lily_extract", () -> FoodValues.FROST_LILY_EXTRACT);
    public static final RegistrySupplier<Item> LIGHTNING_LILY_EXTRACT =
            extract("lightning_lily_extract", () -> FoodValues.LIGHTNING_LILY_EXTRACT);
    public static final RegistrySupplier<Item> EMPTY_GLASS =
            simple("empty_glass", Rarity.COMMON, 64);
    public static final RegistrySupplier<Item> FIERY_HOT_COCKTAIL =
            cocktail("fiery_hot_cocktail", () -> FoodValues.FIERY_HOT_COCKTAIL);
    public static final RegistrySupplier<Item> FROST_COCKTAIL =
            cocktail("frost_cocktail", () -> FoodValues.FROST_COCKTAIL);
    public static final RegistrySupplier<Item> ELECTRIC_COCKTAIL =
            cocktail("electric_cocktail", () -> FoodValues.ELECTRIC_COCKTAIL);
    public static final RegistrySupplier<Item> SPECIAL_COCKTAIL =
            cocktail("special_cocktail", () -> FoodValues.SPECIAL_COCKTAIL);

    // Pies and pastry ingredients
    public static final RegistrySupplier<Item> DRAGON_PIE_CRUST =
            simple("dragon_pie_crust", Rarity.COMMON, 64);
    public static final RegistrySupplier<Item> FIERY_HOT_PIE =
            placeable("fiery_hot_pie", BlockRegistry.FIERY_HOT_PIE);
    public static final RegistrySupplier<Item> FIERY_HOT_PIE_SLICE =
            edible("fiery_hot_pie_slice", Rarity.RARE, 64, () -> FoodValues.FIERY_HOT_PIE_SLICE);
    public static final RegistrySupplier<Item> FROST_PIE =
            placeable("frost_pie", BlockRegistry.FROST_PIE);
    public static final RegistrySupplier<Item> FROST_PIE_SLICE =
            edible("frost_pie_slice", Rarity.RARE, 64, () -> FoodValues.FROST_PIE_SLICE);
    public static final RegistrySupplier<Item> ELECTRIC_PIE =
            placeable("electric_pie", BlockRegistry.ELECTRIC_PIE);
    public static final RegistrySupplier<Item> ELECTRIC_PIE_SLICE =
            edible("electric_pie_slice", Rarity.RARE, 64, () -> FoodValues.ELECTRIC_PIE_SLICE);
    public static final RegistrySupplier<Item> DRAGON_SPECIAL_PIE =
            placeable("dragon_special_pie", BlockRegistry.DRAGON_SPECIAL_PIE);
    public static final RegistrySupplier<Item> DRAGON_SPECIAL_PIE_SLICE =
            explosive("dragon_special_pie_slice", Rarity.EPIC, 64, () -> FoodValues.DRAGON_SPECIAL_PIE_SLICE,
                    "special_pie_slice", Level.ExplosionInteraction.MOB);

    public static final RegistrySupplier<Item> WITHERBONE_SPICES =
            simple("witherbone_spices", Rarity.COMMON, 64);
    public static final RegistrySupplier<Item> DRAGON_BONE_FLOUR =
            simple("dragon_bone_flour", Rarity.COMMON, 64);
    public static final RegistrySupplier<Item> DRAGON_BONE_DOUGH =
            simple("dragon_bone_dough", Rarity.COMMON, 64);
    public static final RegistrySupplier<Item> DRAGON_BONE_BUN =
            edible("dragon_bone_bun", Rarity.COMMON, 64, () -> FoodValues.DRAGON_BONE_BUN);
    public static final RegistrySupplier<Item> SEA_SERPENT_SLICE =
            edible("sea_serpent_slice", Rarity.COMMON, 64, () -> FoodValues.SEA_SERPENT_SLICE);
    public static final RegistrySupplier<Item> SEA_SERPENT_ROLL =
            edible("sea_serpent_roll", Rarity.COMMON, 64, () -> FoodValues.SEA_SERPENT_ROLL);
    public static final RegistrySupplier<Item> COOKED_SEA_SERPENT_SLICE =
            edible("cooked_sea_serpent_slice", Rarity.COMMON, 64, () -> FoodValues.COOKED_SEA_SERPENT_SLICE);

    // Knives
    public static final RegistrySupplier<Item> SILVER_KNIFE =
            knife("silver_knife", KnifeTiers.SILVER, CombatEffects::silverKnife,
                    "item.iceandfirecommunitydelight.tooltip.silver_knife.hurt");
    public static final RegistrySupplier<Item> HYDRA_FANG_KNIFE =
            knife("hydra_fang_knife", KnifeTiers.HYDRA_FANG, CombatEffects::hydraFangKnife,
                    "item.iceandfirecommunitydelight.tooltip.hydra_fang_knife.hurt");
    public static final RegistrySupplier<Item> SEA_SERPENT_FANG_KNIFE =
            knife("sea_serpent_fang_knife", KnifeTiers.SEA_SERPENT_FANG, null);
    public static final RegistrySupplier<Item> FIRE_DRAGONSTEEL_KNIFE =
            knife("fire_dragonsteel_knife", KnifeTiers.DRAGONSTEEL_FIRE, CombatEffects::igniteFromKnife,
                    "item.iceandfirecommunitydelight.tooltip.fire_dragonsteel_knife.hurt");
    public static final RegistrySupplier<Item> ICE_DRAGONSTEEL_KNIFE =
            knife("ice_dragonsteel_knife", KnifeTiers.DRAGONSTEEL_ICE, CombatEffects::frostbite,
                    "item.iceandfirecommunitydelight.tooltip.ice_dragonsteel_knife.hurt");
    public static final RegistrySupplier<Item> LIGHTNING_DRAGONSTEEL_KNIFE =
            knife("lightning_dragonsteel_knife", KnifeTiers.DRAGONSTEEL_LIGHTNING, CombatEffects::lightningFromKnife,
                    "item.iceandfirecommunitydelight.tooltip.lightning_dragonsteel_knife.hurt");
    public static final RegistrySupplier<Item> DRAGONBONE_KNIFE =
            knife("dragonbone_knife", KnifeTiers.DRAGONBONE, null);

    private ItemRegistry() {
    }

    public static void register() {
        ITEMS.register();
    }

    private static RegistrySupplier<Item> simple(String name, Rarity rarity, int stackSize) {
        return ITEMS.register(IceAndFireDelight.id(name), () -> new Item(properties(rarity, stackSize)));
    }

    private static RegistrySupplier<Item> edible(String name, Rarity rarity, int stackSize, Supplier<FoodProperties> food) {
        return ITEMS.register(IceAndFireDelight.id(name),
                () -> new ConsumableItem(properties(rarity, stackSize).food(food.get())));
    }

    private static RegistrySupplier<Item> edibleWithTooltip(String name, Rarity rarity, int stackSize,
                                                            Supplier<FoodProperties> food, String... tooltips) {
        return ITEMS.register(IceAndFireDelight.id(name),
                () -> new ConsumableItem(properties(rarity, stackSize).food(food.get())).tooltip(tooltips));
    }

    private static RegistrySupplier<Item> bowl(String name, Rarity rarity, Supplier<FoodProperties> food) {
        return ITEMS.register(IceAndFireDelight.id(name), () -> new ConsumableItem(
                properties(rarity, 16).food(food.get()).craftRemainder(Items.BOWL)));
    }

    private static RegistrySupplier<Item> drinkable(String name, Rarity rarity, int stackSize,
                                                    Supplier<FoodProperties> food, Item container) {
        return ITEMS.register(IceAndFireDelight.id(name), () -> new DrinkableItem(
                properties(rarity, stackSize).food(food.get()).craftRemainder(container), true));
    }

    private static RegistrySupplier<Item> extract(String name, Supplier<FoodProperties> food) {
        return ITEMS.register(IceAndFireDelight.id(name), () -> new DrinkableItem(
                properties(Rarity.RARE, 64).food(food.get()).craftRemainder(EMPTY_TUBE.get()), true));
    }

    private static RegistrySupplier<Item> cocktail(String name, Supplier<FoodProperties> food) {
        return ITEMS.register(IceAndFireDelight.id(name), () -> new DrinkableItem(
                properties(Rarity.RARE, 16).food(food.get()).craftRemainder(EMPTY_GLASS.get()), true));
    }

    private static RegistrySupplier<Item> explosive(String name, Rarity rarity, int stackSize,
                                                    Supplier<FoodProperties> food, String configPrefix,
                                                    Level.ExplosionInteraction interaction) {
        return ITEMS.register(IceAndFireDelight.id(name), () -> new ConsumableItem(
                properties(rarity, stackSize).food(food.get())).onEaten(entity -> {
            if (entity instanceof ServerPlayer player) {
                switch (configPrefix) {
                    case "special_pie_slice" -> DragonExplosiveFoodHelper.onEaten(player,
                            CommonConfig.enableExplosionsWhenEatingSpecialPieSlice,
                            CommonConfig.chanceExplosionsWhenEatingSpecialPieSlice,
                            CommonConfig.deathsBeforeExplosionsStopSpecialPieSlice,
                            interaction);
                    case "special_sausage" -> DragonExplosiveFoodHelper.onEaten(player,
                            CommonConfig.enableExplosionsWhenEatingSpecialSausage,
                            CommonConfig.chanceExplosionsWhenEatingSpecialSausage,
                            CommonConfig.deathsBeforeExplosionsStopSpecialSausage,
                            interaction);
                    default -> {
                    }
                }
            }
        }));
    }

    private static RegistrySupplier<Item> placeable(String name, RegistrySupplier<Block> block) {
        return ITEMS.register(IceAndFireDelight.id(name),
                () -> new PlaceableItem(block.get(), new Item.Properties()));
    }

    private static RegistrySupplier<Item> knife(String name, Tier tier, OnHitKnifeItem.HitAction action,
                                                String... tooltips) {
        return ITEMS.register(IceAndFireDelight.id(name),
                () -> new OnHitKnifeItem(tier, 3.0F, -2.0F, action).tooltip(tooltips));
    }

    private static Item.Properties properties(Rarity rarity, int stackSize) {
        return new Item.Properties().stacksTo(stackSize).rarity(rarity);
    }
}
