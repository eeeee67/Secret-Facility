/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.behaviour.MovementContext
 *  com.simibubi.create.content.logistics.filter.FilterItemStack
 *  com.simibubi.create.foundation.item.ItemHelper
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.items.IItemHandler
 */
package com.railwayteam.railways.content.roller_extensions.forge;

import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.logistics.filter.FilterItemStack;
import com.simibubi.create.foundation.item.ItemHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class TrackReplacePaverImpl {
    public static ItemStack extract(FilterItemStack filter, MovementContext context, int amt) {
        return ItemHelper.extract((IItemHandler)context.contraption.getSharedInventory(), stack -> filter.test(context.world, stack), (int)amt, (boolean)false);
    }
}

