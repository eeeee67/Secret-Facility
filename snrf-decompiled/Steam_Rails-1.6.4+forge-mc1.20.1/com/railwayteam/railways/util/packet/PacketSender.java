/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.item.ItemStack
 */
package com.railwayteam.railways.util.packet;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.content.minecarts.MinecartJukebox;
import com.railwayteam.railways.multiloader.PlayerSelection;
import com.railwayteam.railways.multiloader.S2CPacket;
import com.railwayteam.railways.registry.CRPackets;
import com.railwayteam.railways.util.packet.JukeboxCartPacket;
import com.railwayteam.railways.util.packet.ModVersionPacket;
import com.railwayteam.railways.util.packet.MountedToolboxSyncPacket;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;

public class PacketSender {
    public static void updateJukeboxClientside(MinecartJukebox sender, ItemStack newDisc) {
        CRPackets.PACKETS.sendTo(PlayerSelection.tracking((Entity)sender), (S2CPacket)new JukeboxCartPacket((Entity)sender, newDisc));
    }

    public static void syncMountedToolboxNBT(Entity entity, CompoundTag nbt) {
        CRPackets.PACKETS.sendTo(PlayerSelection.tracking(entity), (S2CPacket)new MountedToolboxSyncPacket(entity, nbt));
    }

    public static void notifyServerVersion(ServerPlayer player) {
        CRPackets.PACKETS.onPlayerJoin(player);
        CRPackets.PACKETS.sendTo(player, (S2CPacket)new ModVersionPacket(Railways.VERSION));
    }
}

