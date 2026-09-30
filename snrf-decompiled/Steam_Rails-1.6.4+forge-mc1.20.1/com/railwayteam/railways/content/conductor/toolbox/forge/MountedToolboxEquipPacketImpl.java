/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.equipment.toolbox.ItemReturnInvWrapper
 *  com.simibubi.create.content.equipment.toolbox.ToolboxInventory
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.ItemHandlerHelper
 */
package com.railwayteam.railways.content.conductor.toolbox.forge;

import com.simibubi.create.content.equipment.toolbox.ItemReturnInvWrapper;
import com.simibubi.create.content.equipment.toolbox.ToolboxInventory;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;

public class MountedToolboxEquipPacketImpl {
    public static void doEquip(ServerPlayer player, int hotbarSlot, ItemStack held, ToolboxInventory inv) {
        ItemStack remainder = ItemHandlerHelper.insertItemStacked((IItemHandler)inv, (ItemStack)held, (boolean)false);
        if (!remainder.m_41619_()) {
            remainder = ItemHandlerHelper.insertItemStacked((IItemHandler)new ItemReturnInvWrapper(player.m_150109_()), (ItemStack)remainder, (boolean)false);
        }
        if (remainder.m_41613_() != held.m_41613_()) {
            player.m_150109_().m_6836_(hotbarSlot, remainder);
        }
    }
}

