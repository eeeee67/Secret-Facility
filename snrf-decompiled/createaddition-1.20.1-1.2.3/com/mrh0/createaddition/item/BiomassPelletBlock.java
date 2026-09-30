/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.RecipeType
 *  net.minecraft.world.level.block.Block
 */
package com.mrh0.createaddition.item;

import com.mrh0.createaddition.index.CAItems;
import com.mrh0.createaddition.item.BiomassPellet;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;

public class BiomassPelletBlock
extends BlockItem {
    public BiomassPelletBlock(Block pBlock, Item.Properties pProperties) {
        super(pBlock, pProperties);
    }

    public int getBurnTime(ItemStack itemStack, RecipeType<?> recipeType) {
        return ((BiomassPellet)((Object)CAItems.BIOMASS_PELLET.get())).getBurnTime(itemStack, recipeType) * 9;
    }
}

