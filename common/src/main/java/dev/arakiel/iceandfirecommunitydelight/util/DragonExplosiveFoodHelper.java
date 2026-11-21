package dev.arakiel.iceandfirecommunitydelight.util;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

/** Shared eating behaviour of the three dragon special foods from the 0.2.6 recode. */
public final class DragonExplosiveFoodHelper {
    private DragonExplosiveFoodHelper() {
    }

    public static void onEaten(ServerPlayer player, boolean enabled, double chance, double limit,
                               Level.ExplosionInteraction interaction) {
        Advancements.award(player, "almost_4_elements");

        Level level = player.level();
        if (!enabled || level.random.nextDouble() >= chance) {
            return;
        }
        if (ExplosionCounter.get(player) > limit - 1.0D) {
            return;
        }

        ExplosionCounter.increment(player);
        Advancements.award(player, "too_much_power");
        level.explode(null, player.getX(), player.getY(), player.getZ(), 4.0F, false, interaction);
    }
}
