package dev.arakiel.iceandfirecommunitydelight;

import net.donne431.iafel.registry.IafelModMobEffects;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.registry.ModEffects;

/**
 * Food balance from Ice and Fire Delight 0.2.6.
 *
 * <p>The effects are supplied by the required IaF EffectsLib dependency. Keeping them in the food
 * component gives Farmer's Delight's ConsumableItem and DrinkableItem enough information to render
 * the effect tooltips automatically, matching the 0.2.6 rewrite.</p>
 */
public final class FoodValues {
    private static final Holder<MobEffect> FIRE_ASPECT = IafelModMobEffects.FIRE_ASPECT.holder();
    private static final Holder<MobEffect> ICE_ASPECT = IafelModMobEffects.ICE_ASPECT.holder();
    private static final Holder<MobEffect> LIGHTNING_STRIKE = IafelModMobEffects.LIGHTNING_STRIKE.holder();
    private static final Holder<MobEffect> POISON_RESISTANCE = IafelModMobEffects.POISON_RESISTANCE.holder();
    private static final Holder<MobEffect> COLD_RESISTANCE = IafelModMobEffects.COLD_RESISTANCE.holder();
    private static final Holder<MobEffect> DRAGON_FLIGHT = IafelModMobEffects.DRAGON_FLIGHT.holder();
    private static final Holder<MobEffect> DRAGONS_MIGHT = IafelModMobEffects.DRAGONS_MIGHT.holder();
    private static final Holder<MobEffect> CENTER_OF_WEAKNESS = IafelModMobEffects.CENTER_OF_WEAKNESS.holder();

    public static final FoodProperties ECTOPLASM_JELLY = food(4, 1.0F).build();

    public static final FoodProperties DRAGON_OMELET = food(16, 0.5F)
            .effect(effect(ModEffects.NOURISHMENT, 9000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties DRAGON_OMELET_SLICE = food(5, 0.5F)
            .effect(effect(ModEffects.NOURISHMENT, 3000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties MYRMEX_JUNGLE_RESIN_COOKIE = food(5, 0.35F).build();
    public static final FoodProperties MYRMEX_DESERT_RESIN_COOKIE = food(5, 0.35F).build();
    public static final FoodProperties MYRMEX_JUNGLE_RESIN_JELLY = food(5, 0.35F).build();
    public static final FoodProperties MYRMEX_DESERT_RESIN_JELLY = food(5, 0.35F).build();
    public static final FoodProperties SHINY_CHIPS = food(3, 0.1F).build();
    public static final FoodProperties SPICY_SHINY_CHIPS = food(3, 0.2F)
            .effect(effect(FIRE_ASPECT, 200), 1.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 600), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties SEA_SERPENT_MEAT = food(3, 0.35F).build();
    public static final FoodProperties COOKED_SEA_SERPENT_MEAT = food(8, 0.9F).build();
    public static final FoodProperties TROLL_MEAT = food(3, 0.3F).build();
    public static final FoodProperties COOKED_TROLL_MEAT = food(9, 0.9F).build();
    public static final FoodProperties CYCLOPS_MEAT = food(3, 0.3F).build();
    public static final FoodProperties CYCLOPS_STEAK = food(9, 0.8F).build();
    public static final FoodProperties HYDRA_MEAT = food(4, 0.3F)
            .effect(effect(MobEffects.POISON, 200), 1.0F)
            .effect(effect(POISON_RESISTANCE, 700), 0.1F)
            .build();
    public static final FoodProperties COOKED_HYDRA_MEAT = food(10, 0.9F).build();
    public static final FoodProperties SEA_SERPENT_FRESH_SOUP = food(14, 0.7F).build();
    public static final FoodProperties HONEY_GLAZED_TROLL_MEAT = food(13, 0.7F).build();

    public static final FoodProperties FIRE_DRAGON_RAMEN = food(11, 0.8F)
            .effect(effect(FIRE_ASPECT, 100), 1.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 1000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties EYE_CHOWDER = food(15, 0.55F)
            .effect(effect(CENTER_OF_WEAKNESS, 21000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties HYDRA_VENOM_SOUP = food(7, 1.1F)
            .effect(effect(POISON_RESISTANCE, 18000), 0.9F)
            .effect(effect(MobEffects.POISON, 1800), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties HONEY_GLAZED_CYCLOPS_EYE = food(9, 0.9F)
            .effect(effect(CENTER_OF_WEAKNESS, 18000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties FIRE_DRAGON_TACO = food(8, 0.8F)
            .effect(effect(FIRE_ASPECT, 1000), 1.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 1000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties COOL_SANDWICH = food(8, 0.8F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, (int) (Math.random() * 500 + 700)), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties LIGHTNING_DRAGON_HOTDOG = food(10, 0.95F)
            .effect(effect(LIGHTNING_STRIKE, 16000, 1), 1.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 8000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties FIRE_SAUSAGE = food(9, 0.9F)
            .effect(effect(FIRE_ASPECT, 12000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties ICE_SAUSAGE = food(9, 0.9F)
            .effect(effect(ICE_ASPECT, 12000, 1), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties LIGHTNING_SAUSAGE = food(9, 0.9F)
            .effect(effect(LIGHTNING_STRIKE, 12000, 1), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties DRAGON_SPECIAL_SAUSAGE = food(11, 1.0F)
            .effect(effect(DRAGON_FLIGHT, 24000), 1.0F)
            .effect(effect(DRAGONS_MIGHT, 18000), 1.0F)
            .effect(effect(ModEffects.NOURISHMENT, 3000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties FIRE_HEART_WITH_POTATOES_IN_MUSHROOM_SAUCE = food(16, 0.75F)
            .effect(effect(DRAGON_FLIGHT, 6000), 1.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 18000), 1.0F)
            .effect(effect(FIRE_ASPECT, 6000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties ICE_HEART_WITH_POTATOES_IN_MUSHROOM_SAUCE = food(16, 0.75F)
            .effect(effect(DRAGON_FLIGHT, 6000), 1.0F)
            .effect(effect(COLD_RESISTANCE, 18000), 1.0F)
            .effect(effect(ICE_ASPECT, 6000, 1), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties LIGHTNING_HEART_WITH_POTATOES_IN_MUSHROOM_SAUCE = food(16, 0.75F)
            .effect(effect(DRAGON_FLIGHT, 6000), 1.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 18000), 1.0F)
            .effect(effect(LIGHTNING_STRIKE, 6000, 2), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties FIRE_LILY_EXTRACT = food(0, 0.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 750), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties FROST_LILY_EXTRACT = food(0, 0.0F)
            .effect(effect(COLD_RESISTANCE, 750), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties LIGHTNING_LILY_EXTRACT = food(0, 0.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 750), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties FIERY_HOT_COCKTAIL = food(0, 0.0F)
            .effect(effect(FIRE_ASPECT, 10000), 1.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 8000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties FROST_COCKTAIL = food(0, 0.0F)
            .effect(effect(ICE_ASPECT, 10000), 1.0F)
            .effect(effect(COLD_RESISTANCE, 8000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties ELECTRIC_COCKTAIL = food(0, 0.0F)
            .effect(effect(LIGHTNING_STRIKE, 10000), 1.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 8000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties SPECIAL_COCKTAIL = food(0, 0.0F)
            .effect(effect(MobEffects.DAMAGE_BOOST, 21000, 1), 1.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 9000), 1.0F)
            .effect(effect(COLD_RESISTANCE, 9000), 1.0F)
            .alwaysEdible()
            .build();

    public static final FoodProperties FIERY_HOT_PIE_SLICE = food(4, 0.4F)
            .effect(effect(FIRE_ASPECT, 4800), 1.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 2400), 1.0F)
            .fast()
            .alwaysEdible()
            .build();

    public static final FoodProperties FROST_PIE_SLICE = food(4, 0.4F)
            .effect(effect(ICE_ASPECT, 4800, 1), 1.0F)
            .effect(effect(COLD_RESISTANCE, 2400), 1.0F)
            .fast()
            .alwaysEdible()
            .build();

    public static final FoodProperties ELECTRIC_PIE_SLICE = food(4, 0.4F)
            .effect(effect(LIGHTNING_STRIKE, 4800, 1), 1.0F)
            .effect(effect(MobEffects.FIRE_RESISTANCE, 2400), 1.0F)
            .fast()
            .alwaysEdible()
            .build();

    public static final FoodProperties DRAGON_SPECIAL_PIE_SLICE = food(4, 0.4F)
            .effect(effect(DRAGONS_MIGHT, 7200), 1.0F)
            .effect(effect(ModEffects.NOURISHMENT, 2400), 1.0F)
            .fast()
            .alwaysEdible()
            .build();

    public static final FoodProperties DRAGON_BONE_BUN = food(5, 0.6F).build();
    public static final FoodProperties SEA_SERPENT_SLICE = food(1, 0.4F).fast().build();
    public static final FoodProperties SEA_SERPENT_ROLL = food(7, 0.3F).fast().build();
    public static final FoodProperties COOKED_SEA_SERPENT_SLICE = food(4, 0.9F).fast().build();

    private FoodValues() {
    }

    private static FoodProperties.Builder food(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation);
    }

    private static MobEffectInstance effect(Holder<MobEffect> effect, int duration) {
        return new MobEffectInstance(effect, duration);
    }

    private static MobEffectInstance effect(Holder<MobEffect> effect, int duration, int amplifier) {
        return new MobEffectInstance(effect, duration, amplifier);
    }
}
