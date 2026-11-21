package dev.arakiel.iceandfirecommunitydelight.integration;

import dev.arakiel.iceandfirecommunitydelight.IceAndFireDelight;
import dev.arakiel.iceandfirecommunitydelight.ItemRegistry;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/**
 * JEI integration.
 *
 * <p>JEI is a soft dependency: the library is only on the compile class path and nothing is
 * bundled. JEI finds the plugin on its own - on NeoForge by scanning for the {@link JeiPlugin}
 * annotation, on Fabric through the {@code jei_mod_plugin} entrypoint of {@code fabric.mod.json} -
 * and this class is only loaded while JEI is asking for its plugins, so the mod runs fine without
 * it. This is the whole JEI coupling of the mod; the 1.20.1 sources split it over
 * {@code IceAndFireDelightModJeiInformation} and {@code IceAndFireDelightModBrewingRecipes}.</p>
 *
 * <p>The brewing plugin of the original mod only ever registered an empty recipe list, which has no
 * visible effect, therefore only the ingredient information is ported.</p>
 */
@JeiPlugin
public final class JeiIntegration implements IModPlugin {
    private static final String KEY_PREFIX = "jei.iceandfirecommunitydelight.";

    @Override
    public ResourceLocation getPluginUid() {
        return IceAndFireDelight.id("jei_integration");
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        info(registration, Component.translatable(KEY_PREFIX + "troll_intestines"),
                ItemRegistry.TROLL_INTESTINES);
        info(registration, Component.translatable("jei.farmersdelight.info.knife"),
                ItemRegistry.SILVER_KNIFE,
                ItemRegistry.HYDRA_FANG_KNIFE,
                ItemRegistry.SEA_SERPENT_FANG_KNIFE,
                ItemRegistry.FIRE_DRAGONSTEEL_KNIFE,
                ItemRegistry.ICE_DRAGONSTEEL_KNIFE,
                ItemRegistry.LIGHTNING_DRAGONSTEEL_KNIFE,
                ItemRegistry.DRAGONBONE_KNIFE);
    }

    /** Shows the supplied description on every given item. */
    @SafeVarargs
    private static void info(IRecipeRegistration registration, Component description,
                             Supplier<? extends Item>... items) {
        List<ItemStack> stacks = new ArrayList<>(items.length);
        for (Supplier<? extends Item> item : items) {
            stacks.add(new ItemStack(item.get()));
        }
        registration.addIngredientInfo(stacks, VanillaTypes.ITEM_STACK, description);
    }
}
