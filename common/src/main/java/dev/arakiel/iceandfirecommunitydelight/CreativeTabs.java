package dev.arakiel.iceandfirecommunitydelight;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.Arrays;

/** The single creative tab, in the same order as the 0.2.6 registry. */
public final class CreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(IceAndFireDelight.MOD_ID, Registries.CREATIVE_MODE_TAB);

    public static final RegistrySupplier<CreativeModeTab> ICE_AND_FIRE_DELIGHT_CREATIVE_TAB =
            TABS.register(IceAndFireDelight.id("creative_tab"), () -> CreativeModeTab.builder(
                            CreativeModeTab.Row.TOP, 0)
                    .title(Component.translatable("itemGroup.iceandfirecommunitydelight"))
                    .icon(() -> new ItemStack(ItemRegistry.SEA_SERPENT_FRESH_SOUP.get()))
                    .displayItems((parameters, output) -> {
                        var entries = Arrays.asList(
                                ItemRegistry.ECTOPLASM_JELLY,
                                ItemRegistry.DRAGON_OMELET,
                                ItemRegistry.DRAGON_OMELET_SLICE,
                                ItemRegistry.MYRMEX_JUNGLE_RESIN_COOKIE,
                                ItemRegistry.MYRMEX_DESERT_RESIN_COOKIE,
                                ItemRegistry.MYRMEX_JUNGLE_RESIN_JELLY,
                                ItemRegistry.MYRMEX_DESERT_RESIN_JELLY,
                                ItemRegistry.SHINY_CHIPS,
                                ItemRegistry.SPICY_SHINY_CHIPS,
                                ItemRegistry.SEA_SERPENT_MEAT,
                                ItemRegistry.COOKED_SEA_SERPENT_MEAT,
                                ItemRegistry.TROLL_MEAT,
                                ItemRegistry.COOKED_TROLL_MEAT,
                                ItemRegistry.CYCLOPS_MEAT,
                                ItemRegistry.CYCLOPS_STEAK,
                                ItemRegistry.HYDRA_MEAT,
                                ItemRegistry.COOKED_HYDRA_MEAT,
                                ItemRegistry.SEA_SERPENT_FRESH_SOUP,
                                ItemRegistry.HONEY_GLAZED_TROLL_MEAT,
                                ItemRegistry.FIRE_DRAGON_RAMEN,
                                ItemRegistry.EYE_CHOWDER,
                                ItemRegistry.HYDRA_VENOM_SOUP,
                                ItemRegistry.HONEY_GLAZED_CYCLOPS_EYE,
                                ItemRegistry.FIRE_DRAGON_TACO,
                                ItemRegistry.COOL_SANDWICH,
                                ItemRegistry.LIGHTNING_DRAGON_HOTDOG,
                                ItemRegistry.TROLL_INTESTINES,
                                ItemRegistry.MINCED_FIRE_FLESH,
                                ItemRegistry.RAW_FIRE_SAUSAGE,
                                ItemRegistry.FIRE_SAUSAGE,
                                ItemRegistry.MINCED_ICE_FLESH,
                                ItemRegistry.RAW_ICE_SAUSAGE,
                                ItemRegistry.ICE_SAUSAGE,
                                ItemRegistry.MINCED_LIGHTNING_FLESH,
                                ItemRegistry.RAW_LIGHTNING_SAUSAGE,
                                ItemRegistry.LIGHTNING_SAUSAGE,
                                ItemRegistry.RAW_DRAGON_SPECIAL_SAUSAGE,
                                ItemRegistry.DRAGON_SPECIAL_SAUSAGE,
                                ItemRegistry.FIRE_HEART_WITH_POTATOES_IN_MUSHROOM_SAUCE,
                                ItemRegistry.ICE_HEART_WITH_POTATOES_IN_MUSHROOM_SAUCE,
                                ItemRegistry.LIGHTNING_HEART_WITH_POTATOES_IN_MUSHROOM_SAUCE,
                                ItemRegistry.EMPTY_TUBE,
                                ItemRegistry.FIRE_LILY_EXTRACT,
                                ItemRegistry.FROST_LILY_EXTRACT,
                                ItemRegistry.LIGHTNING_LILY_EXTRACT,
                                ItemRegistry.EMPTY_GLASS,
                                ItemRegistry.FIERY_HOT_COCKTAIL,
                                ItemRegistry.FROST_COCKTAIL,
                                ItemRegistry.ELECTRIC_COCKTAIL,
                                ItemRegistry.SPECIAL_COCKTAIL,
                                ItemRegistry.DRAGON_PIE_CRUST,
                                ItemRegistry.FIERY_HOT_PIE,
                                ItemRegistry.FIERY_HOT_PIE_SLICE,
                                ItemRegistry.FROST_PIE,
                                ItemRegistry.FROST_PIE_SLICE,
                                ItemRegistry.ELECTRIC_PIE,
                                ItemRegistry.ELECTRIC_PIE_SLICE,
                                ItemRegistry.DRAGON_SPECIAL_PIE,
                                ItemRegistry.DRAGON_SPECIAL_PIE_SLICE,
                                ItemRegistry.WITHERBONE_SPICES,
                                ItemRegistry.DRAGON_BONE_FLOUR,
                                ItemRegistry.DRAGON_BONE_DOUGH,
                                ItemRegistry.DRAGON_BONE_BUN,
                                ItemRegistry.SEA_SERPENT_SLICE,
                                ItemRegistry.SEA_SERPENT_ROLL,
                                ItemRegistry.COOKED_SEA_SERPENT_SLICE,
                                ItemRegistry.SILVER_KNIFE,
                                ItemRegistry.HYDRA_FANG_KNIFE,
                                ItemRegistry.SEA_SERPENT_FANG_KNIFE,
                                ItemRegistry.FIRE_DRAGONSTEEL_KNIFE,
                                ItemRegistry.ICE_DRAGONSTEEL_KNIFE,
                                ItemRegistry.LIGHTNING_DRAGONSTEEL_KNIFE,
                                ItemRegistry.DRAGONBONE_KNIFE);
                        for (RegistrySupplier<? extends net.minecraft.world.item.Item> entry : entries) {
                            output.accept(entry.get());
                        }
                    })
                    .build());

    private CreativeTabs() {
    }

    public static void register() {
        TABS.register();
    }
}
