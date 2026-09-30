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
 *  net.minecraft.world.level.block.Block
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
import net.minecraft.world.level.block.Block;
import team.creative.creativecore.common.util.ingredient.CreativeIngredient;
import team.creative.creativecore.common.util.ingredient.CreativeIngredientItemStack;

public class CreativeIngredientBlock
extends CreativeIngredient {
    public Block block;

    public CreativeIngredientBlock(Block block) {
        this.block = block;
    }

    public CreativeIngredientBlock() {
    }

    @Override
    protected void loadExtra(CompoundTag nbt) {
        this.block = (Block)BuiltInRegistries.f_256975_.m_7745_(new ResourceLocation(nbt.m_128461_("block")));
    }

    @Override
    protected void saveExtra(CompoundTag nbt) {
        nbt.m_128359_("block", BuiltInRegistries.f_256975_.m_7981_((Object)this.block).toString());
    }

    @Override
    public boolean is(CreativeIngredient info) {
        if (info instanceof CreativeIngredientBlock) {
            return ((CreativeIngredientBlock)info).block == this.block;
        }
        if (info instanceof CreativeIngredientItemStack) {
            return this.block == Block.m_49814_((Item)((CreativeIngredientItemStack)info).stack.m_41720_());
        }
        return false;
    }

    @Override
    public boolean is(ItemStack stack) {
        return Block.m_49814_((Item)stack.m_41720_()) == this.block;
    }

    @Override
    public boolean equals(CreativeIngredient object) {
        return object instanceof CreativeIngredientBlock && ((CreativeIngredientBlock)object).block == this.block;
    }

    @Override
    public ItemStack getExample() {
        return new ItemStack((ItemLike)this.block);
    }

    @Override
    public CreativeIngredient copy() {
        return new CreativeIngredientBlock(this.block);
    }

    @Override
    public Component description() {
        return this.block.m_49954_();
    }

    @Override
    public Component descriptionDetail() {
        return Component.m_237115_((String)"minecraft.block").m_130946_(": " + ChatFormatting.YELLOW + BuiltInRegistries.f_256975_.m_7981_((Object)this.block));
    }
}

