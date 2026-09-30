/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 *  net.minecraftforge.fluids.FluidStack
 */
package com.mrh0.createaddition.recipe;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.fluids.FluidStack;

public class FluidRecipeWrapper
implements Container {
    public FluidStack fluid;

    public FluidRecipeWrapper(FluidStack fluid) {
        this.fluid = fluid;
    }

    public void m_6211_() {
    }

    public int m_6643_() {
        return 0;
    }

    public boolean m_7983_() {
        return false;
    }

    public ItemStack m_8020_(int p_70301_1_) {
        return new ItemStack((ItemLike)Items.f_41852_);
    }

    public ItemStack m_7407_(int p_70298_1_, int p_70298_2_) {
        return new ItemStack((ItemLike)Items.f_41852_);
    }

    public ItemStack m_8016_(int p_70304_1_) {
        return new ItemStack((ItemLike)Items.f_41852_);
    }

    public void m_6836_(int p_70299_1_, ItemStack p_70299_2_) {
    }

    public void m_6596_() {
    }

    public boolean m_6542_(Player p_70300_1_) {
        return true;
    }
}

