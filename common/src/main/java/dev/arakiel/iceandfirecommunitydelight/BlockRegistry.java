package dev.arakiel.iceandfirecommunitydelight;

import dev.arakiel.iceandfirecommunitydelight.block.DragonSpecialPieBlock;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import vectorwing.farmersdelight.common.block.PieBlock;

/** The four Farmer's Delight pies present in 0.2.6. */
public final class BlockRegistry {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(IceAndFireDelight.MOD_ID, Registries.BLOCK);

    public static final RegistrySupplier<Block> FIERY_HOT_PIE = BLOCKS.register(
            IceAndFireDelight.id("fiery_hot_pie"),
            () -> new PieBlock(pieProperties(), () -> ItemRegistry.FIERY_HOT_PIE_SLICE.get()));

    public static final RegistrySupplier<Block> FROST_PIE = BLOCKS.register(
            IceAndFireDelight.id("frost_pie"),
            () -> new PieBlock(pieProperties(), () -> ItemRegistry.FROST_PIE_SLICE.get()));

    public static final RegistrySupplier<Block> ELECTRIC_PIE = BLOCKS.register(
            IceAndFireDelight.id("electric_pie"),
            () -> new PieBlock(pieProperties(), () -> ItemRegistry.ELECTRIC_PIE_SLICE.get()));

    public static final RegistrySupplier<Block> DRAGON_SPECIAL_PIE = BLOCKS.register(
            IceAndFireDelight.id("dragon_special_pie"),
            () -> new DragonSpecialPieBlock(pieProperties(),
                    () -> ItemRegistry.DRAGON_SPECIAL_PIE_SLICE.get()));

    private BlockRegistry() {
    }

    public static void register() {
        BLOCKS.register();
    }

    private static BlockBehaviour.Properties pieProperties() {
        return BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE)
                .noOcclusion()
                .noLootTable();
    }
}
