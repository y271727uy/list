package com.list.item;

import javax.annotation.Nonnull;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;

public class BeerItem extends DrinkItem {
    public BeerItem(Properties properties) {
        super(properties);
    }

    @Override
    protected ItemStack getFinishedContainerItem(@Nonnull ItemStack stack, @Nonnull Level level, @Nonnull LivingEntity livingEntity) {
        Item tankard = ForgeRegistries.ITEMS.getValue(ResourceLocation.parse("brewinandchewin:tankard"));
        return tankard == null ? ItemStack.EMPTY : new ItemStack(tankard);
    }
}
