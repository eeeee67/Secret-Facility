/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllItems
 *  net.minecraft.world.item.ItemStack
 */
package com.railwayteam.railways.util;

import com.simibubi.create.AllItems;
import net.minecraft.world.item.ItemStack;

@Deprecated
public interface IHaveCustomGoggleIcon {
    default public ItemStack railways$setGoggleIcon(boolean isPlayerSneaking) {
        return AllItems.GOGGLES.asStack();
    }
}

