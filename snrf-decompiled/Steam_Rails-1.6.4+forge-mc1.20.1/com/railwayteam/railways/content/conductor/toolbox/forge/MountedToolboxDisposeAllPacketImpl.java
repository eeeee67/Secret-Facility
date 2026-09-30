/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.equipment.toolbox.ToolboxHandler
 *  com.simibubi.create.content.equipment.toolbox.ToolboxInventory
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.ItemHandlerHelper
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package com.railwayteam.railways.content.conductor.toolbox.forge;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.content.conductor.toolbox.MountedToolbox;
import com.railwayteam.railways.mixin.AccessorToolboxBlockEntity;
import com.railwayteam.railways.util.EntityUtils;
import com.simibubi.create.content.equipment.toolbox.ToolboxHandler;
import com.simibubi.create.content.equipment.toolbox.ToolboxInventory;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class MountedToolboxDisposeAllPacketImpl {
    public static boolean doDisposal(MountedToolbox toolbox, ServerPlayer player, ConductorEntity conductor) {
        CompoundTag compound = EntityUtils.getPersistentData((Entity)player).m_128469_("CreateToolboxData");
        MutableBoolean sendData = new MutableBoolean(false);
        ToolboxInventory inv = ((AccessorToolboxBlockEntity)((Object)toolbox)).getInventory();
        inv.inLimitedMode(inventory -> {
            for (int i = 0; i < 36; ++i) {
                ItemStack itemStack;
                ItemStack remainder;
                UUID uuid;
                CompoundTag data;
                String key = String.valueOf(i);
                if (compound.m_128441_(key) && (data = compound.m_128469_(key)).m_128403_("EntityUUID") && (uuid = data.m_128342_("EntityUUID")).equals(conductor.m_20148_())) {
                    ToolboxHandler.unequip((Player)player, (int)i, (boolean)true);
                    sendData.setTrue();
                }
                if ((remainder = ItemHandlerHelper.insertItemStacked((IItemHandler)inv, (ItemStack)(itemStack = player.m_150109_().m_8020_(i)), (boolean)false)).m_41613_() == itemStack.m_41613_()) continue;
                player.m_150109_().m_6836_(i, remainder);
            }
        });
        return sendData.booleanValue();
    }
}

