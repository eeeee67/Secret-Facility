/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 */
package team.creative.creativecore.common.util.ingredient;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import team.creative.creativecore.common.util.ingredient.CreativeIngredient;
import team.creative.creativecore.common.util.ingredient.CreativeIngredientItemStack;

public class CreativeIngredientItem
extends CreativeIngredient {
    public Item item;

    public CreativeIngredientItem(Item item) {
        this.item = item;
    }

    public CreativeIngredientItem() {
    }

    @Override
    protected void saveExtra(CompoundTag nbt) {
        nbt.m_128359_("item", BuiltInRegistries.f_257033_.m_7981_((Object)this.item).toString());
    }

    @Override
    protected void loadExtra(CompoundTag nbt) {
        this.item = (Item)BuiltInRegistries.f_257033_.m_7745_(new ResourceLocation(nbt.m_128461_("item")));
    }

    @Override
    public ItemStack getExample() {
        return new ItemStack((ItemLike)this.item);
    }

    @Override
    public boolean is(CreativeIngredient info) {
        if (info instanceof CreativeIngredientItem) {
            return ((CreativeIngredientItem)info).item == this.item;
        }
        if (info instanceof CreativeIngredientItemStack) {
            return this.item == ((CreativeIngredientItemStack)info).stack.m_41720_();
        }
        return false;
    }

    @Override
    public boolean is(ItemStack stack) {
        return stack.m_41720_() == this.item;
    }

    @Override
    public boolean equals(CreativeIngredient object) {
        return object instanceof CreativeIngredientItem && ((CreativeIngredientItem)object).item == this.item;
    }

    @Override
    public CreativeIngredient copy() {
        return new CreativeIngredientItem(this.item);
    }

    @Override
    public Component description() {
        return Component.m_237115_((String)this.item.m_5524_());
    }

    @Override
    public Component descriptionDetail() {
        return Component.m_237115_((String)"minecraft.item").m_130946_(": " + ChatFormatting.YELLOW + BuiltInRegistries.f_257033_.m_7981_((Object)this.item));
    }
}

