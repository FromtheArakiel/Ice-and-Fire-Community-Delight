package dev.arakiel.iceandfirecommunitydelight;

import dev.arakiel.iceandfirecommunitydelight.util.IceAndFireCompat;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** On-hit behaviour that belongs to individual knives; active food effects live in IaF EffectsLib. */
public final class CombatEffects {
    private CombatEffects() {
    }

    public static void silverKnife(LivingEntity target, LivingEntity attacker) {
        // 1.21 replaced MobType.UNDEAD with this vanilla predicate.
        if (target.isInvertedHealAndHarm()) {
            target.hurt(damageSource(target.level(), DamageTypes.MAGIC), 2.0F);
        }
    }

    public static void hydraFangKnife(LivingEntity target, LivingEntity attacker) {
        target.addEffect(new MobEffectInstance(MobEffects.POISON, 200, 0));
    }

    public static void frostbite(LivingEntity target, LivingEntity attacker) {
        IceAndFireCompat.freeze(target, 300);
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 300, 2));
    }

    public static void igniteFromKnife(LivingEntity target, LivingEntity attacker) {
        target.igniteForSeconds(15);
    }

    public static void lightningFromKnife(LivingEntity target, LivingEntity attacker) {
        if (target.level().isClientSide()) {
            return;
        }

        Level level = target.level();
        if (level instanceof ServerLevel serverLevel) {
            LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(serverLevel);
            if (bolt != null) {
                bolt.moveTo(Vec3.atBottomCenterOf(target.blockPosition()));
                serverLevel.addFreshEntity(bolt);
            }
        }
    }

    private static DamageSource damageSource(Level level, ResourceKey<DamageType> type) {
        return new DamageSource(level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(type));
    }
}
