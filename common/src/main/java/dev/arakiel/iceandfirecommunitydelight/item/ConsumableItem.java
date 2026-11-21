package dev.arakiel.iceandfirecommunitydelight.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.function.Consumer;

/**
 * Farmer's Delight consumable with optional server-side behaviour and extra tooltip lines.
 *
 * <p>Extending Farmer's Delight's implementation retains its automatic food-effect tooltip and
 * consumption rules. The only behaviour kept here is the 0.2.6 explosion trigger for the three
 * dragon special foods.</p>
 */
public class ConsumableItem extends vectorwing.farmersdelight.common.item.ConsumableItem {
    private Consumer<LivingEntity> onEaten;
    private String[] tooltipKeys;

    public ConsumableItem(Properties properties) {
        super(properties);
    }

    public ConsumableItem onEaten(Consumer<LivingEntity> onEaten) {
        this.onEaten = onEaten;
        return this;
    }

    public ConsumableItem tooltip(String... keys) {
        this.tooltipKeys = keys.length == 0 ? null : keys;
        return this;
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        if (this.onEaten != null) {
            this.onEaten.accept(consumer);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        if (this.tooltipKeys != null) {
            int index = Math.min(1, tooltip.size());
            for (String key : this.tooltipKeys) {
                tooltip.add(index++, Component.translatable(key));
            }
        }
    }
}
