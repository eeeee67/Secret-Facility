/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.RecipeType
 */
package com.mrh0.createaddition.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;

public class BiomassPellet
extends Item {
    public BiomassPellet(Item.Properties props) {
        super(props);
    }

    public int getBurnTime(ItemStack itemStack, RecipeType<?> recipeType) {
        return 6400;
    }
}

