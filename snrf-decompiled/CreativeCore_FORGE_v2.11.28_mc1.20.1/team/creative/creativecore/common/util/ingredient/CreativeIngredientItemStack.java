/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.item.ItemStack
 */
package team.creative.creativecore.common.util.ingredient;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import team.creative.creativecore.common.util.ingredient.CreativeIngredient;

public class CreativeIngredientItemStack
extends CreativeIngredient {
    public ItemStack stack;
    public boolean needNBT;

    public CreativeIngredientItemStack(ItemStack stack, boolean needNBT) {
        this.stack = stack;
        this.needNBT = needNBT;
    }

    public CreativeIngredientItemStack() {
    }

    @Override
    protected void saveExtra(CompoundTag nbt) {
        this.stack.m_41739_(nbt);
        nbt.m_128379_("needNBT", this.needNBT);
    }

    @Override
    protected void loadExtra(CompoundTag nbt) {
        this.stack = ItemStack.m_41712_((CompoundTag)nbt);
        this.needNBT = nbt.m_128471_("needNBT");
    }

    @Override
    public boolean is(CreativeIngredient info) {
        if (info instanceof CreativeIngredientItemStack) {
            if (((CreativeIngredientItemStack)info).stack.m_41720_() != this.stack.m_41720_()) {
                return false;
            }
            if (((CreativeIngredientItemStack)info).stack.m_41773_() != this.stack.m_41773_()) {
                return false;
            }
            return ItemStack.m_41656_((ItemStack)((CreativeIngredientItemStack)info).stack, (ItemStack)this.stack);
        }
        return false;
    }

    @Override
    public boolean is(ItemStack stack) {
        if (stack.m_41720_() != this.stack.m_41720_()) {
            return false;
        }
        if (stack.m_41773_() != this.stack.m_41773_()) {
            return false;
        }
        return ItemStack.m_41656_((ItemStack)this.stack, (ItemStack)stack);
    }

    @Override
    public ItemStack getExample() {
        return this.stack.m_41777_();
    }

    @Override
    public boolean equals(CreativeIngredient object) {
        return object instanceof CreativeIngredientItemStack && object.is(this.stack);
    }

    @Override
    public CreativeIngredient copy() {
        return new CreativeIngredientItemStack(this.stack.m_41777_(), this.needNBT);
    }

    @Override
    public Component description() {
        return this.stack.m_41611_();
    }

    @Override
    public Component descriptionDetail() {
        return Component.m_237115_((String)"minecraft.stack").m_130946_(": " + ChatFormatting.YELLOW + this.stack.m_41611_());
    }
}

