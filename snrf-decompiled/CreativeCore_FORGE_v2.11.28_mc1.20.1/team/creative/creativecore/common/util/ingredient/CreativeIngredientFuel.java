/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity
 */
package team.creative.creativecore.common.util.ingredient;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import team.creative.creativecore.common.util.ingredient.CreativeIngredient;

public class CreativeIngredientFuel
extends CreativeIngredient {
    @Override
    protected void saveExtra(CompoundTag nbt) {
    }

    @Override
    protected void loadExtra(CompoundTag nbt) {
    }

    @Override
    public ItemStack getExample() {
        return new ItemStack((ItemLike)Items.f_42413_);
    }

    @Override
    public boolean is(ItemStack stack) {
        return AbstractFurnaceBlockEntity.m_58399_((ItemStack)stack);
    }

    @Override
    public boolean is(CreativeIngredient info) {
        return info instanceof CreativeIngredientFuel;
    }

    @Override
    public boolean equals(CreativeIngredient object) {
        return object instanceof CreativeIngredientFuel;
    }

    @Override
    public CreativeIngredient copy() {
        return new CreativeIngredientFuel();
    }

    @Override
    public Component description() {
        return this.descriptionDetail();
    }

    @Override
    public Component descriptionDetail() {
        return Component.m_237115_((String)"minecraft.fuel");
    }
}

