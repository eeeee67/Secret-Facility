/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.common.ForgeHooks
 */
package com.railwayteam.railways.multiloader.forge;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.ForgeHooks;

public class PlatformAbstractionHelperImpl {
    public static int getBurnTime(Item item) {
        return ForgeHooks.getBurnTime((ItemStack)item.m_7968_(), null);
    }
}

