package dev.arakiel.iceandfirecommunitydelight.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.arakiel.iceandfirecommunitydelight.LootConditions;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

import java.util.Set;

/**
 * Restores the pre-1.21 {@code random_chance_with_looting} condition.
 *
 * <p>The condition was removed from vanilla in 1.21. Keeping it here preserves the 0.2.6
 * loot-table semantics while using the current codec-based condition API.</p>
 */
public record RandomChanceWithLootingCondition(float chance, float lootingMultiplier,
                                               Holder<Enchantment> enchantment) implements LootItemCondition {
    public static final MapCodec<RandomChanceWithLootingCondition> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Codec.floatRange(0.0F, 1.0F).fieldOf("chance")
                            .forGetter(RandomChanceWithLootingCondition::chance),
                    Codec.FLOAT.fieldOf("looting_multiplier")
                            .forGetter(RandomChanceWithLootingCondition::lootingMultiplier),
                    Enchantment.CODEC.fieldOf("enchantment")
                            .forGetter(RandomChanceWithLootingCondition::enchantment)
            ).apply(instance, RandomChanceWithLootingCondition::new));

    @Override
    public LootItemConditionType getType() {
        return LootConditions.RANDOM_CHANCE_WITH_LOOTING.get();
    }

    @Override
    public Set<LootContextParam<?>> getReferencedContextParams() {
        return Set.of(LootContextParams.ATTACKING_ENTITY);
    }

    @Override
    public boolean test(LootContext context) {
        int level = 0;
        if (context.getParamOrNull(LootContextParams.ATTACKING_ENTITY) instanceof LivingEntity attacker) {
            level = EnchantmentHelper.getEnchantmentLevel(enchantment, attacker);
        }
        return context.getRandom().nextFloat() < chance + lootingMultiplier * level;
    }
}
