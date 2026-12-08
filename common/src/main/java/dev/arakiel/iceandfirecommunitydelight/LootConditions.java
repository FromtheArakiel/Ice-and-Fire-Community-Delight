package dev.arakiel.iceandfirecommunitydelight;

import dev.arakiel.iceandfirecommunitydelight.loot.RandomChanceWithLootingCondition;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

/** Loot conditions used by the mod's loot tables. */
public final class LootConditions {
    public static final DeferredRegister<LootItemConditionType> LOOT_CONDITIONS =
            DeferredRegister.create(IceAndFireDelight.MOD_ID, Registries.LOOT_CONDITION_TYPE);

    public static final RegistrySupplier<LootItemConditionType> RANDOM_CHANCE_WITH_LOOTING =
            LOOT_CONDITIONS.register(IceAndFireDelight.id("random_chance_with_looting"),
                    () -> new LootItemConditionType(RandomChanceWithLootingCondition.CODEC));

    private LootConditions() {
    }

    public static void register() {
        LOOT_CONDITIONS.register();
    }
}
