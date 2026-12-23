package tv.mapper.mapperbase.item;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.enchantment.Enchantment;
import net.fabricmc.fabric.api.item.v1.EnchantingContext;

/** Stays in the crafting grid and wears a little each time. */
public class FlatterHammerItem extends Item
{
    public FlatterHammerItem(Properties properties)
    {
        super(properties);
    }

    @Override
    public boolean canBeEnchantedWith(ItemStack stack, Holder<Enchantment> enchantment, EnchantingContext context)
    {
        return false;
    }

    @Override
    public ItemStackTemplate getCraftingRemainder(ItemStack stack)
    {
        if(stack.getDamageValue() >= stack.getMaxDamage())
            return null;

        ItemStack hammer = stack.copyWithCount(1);
        hammer.setDamageValue(stack.getDamageValue() + 1);
        return ItemStackTemplate.fromNonEmptyStack(hammer);
    }
}
