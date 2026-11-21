package dev.arakiel.iceandfirecommunitydelight.block;

import dev.arakiel.iceandfirecommunitydelight.CommonConfig;
import dev.arakiel.iceandfirecommunitydelight.util.DragonExplosiveFoodHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import vectorwing.farmersdelight.common.block.PieBlock;

import java.util.function.Supplier;

/** A placed dragon special pie keeps the 0.2.6 explosion trigger when a bite is eaten. */
public class DragonSpecialPieBlock extends PieBlock {
    public DragonSpecialPieBlock(BlockBehaviour.Properties properties, Supplier<Item> pieSlice) {
        super(properties, pieSlice);
    }

    @Override
    protected InteractionResult consumeBite(Level level, BlockPos pos, BlockState state, Player player) {
        InteractionResult result = super.consumeBite(level, pos, state, player);
        if (result.consumesAction() && player instanceof ServerPlayer serverPlayer) {
            DragonExplosiveFoodHelper.onEaten(serverPlayer,
                    CommonConfig.enableExplosionsWhenEatingSpecialPie,
                    CommonConfig.chanceExplosionsWhenEatingSpecialPie,
                    CommonConfig.deathsBeforeExplosionsStopSpecialPie,
                    Level.ExplosionInteraction.BLOCK);
        }
        return result;
    }
}
