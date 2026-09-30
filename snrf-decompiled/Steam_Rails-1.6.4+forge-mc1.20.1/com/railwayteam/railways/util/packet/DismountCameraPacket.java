/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 */
package com.railwayteam.railways.util.packet;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.multiloader.C2SPacket;
import com.railwayteam.railways.multiloader.S2CPacket;
import com.railwayteam.railways.registry.CRPackets;
import com.railwayteam.railways.util.packet.SetCameraViewPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

public class DismountCameraPacket
implements C2SPacket {
    public DismountCameraPacket() {
    }

    public DismountCameraPacket(FriendlyByteBuf buf) {
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
    }

    @Override
    public void handle(ServerPlayer sender) {
        Entity entity = sender.m_8954_();
        if (entity instanceof ConductorEntity) {
            ConductorEntity conductor = (ConductorEntity)entity;
            conductor.stopViewing(sender);
        } else {
            CRPackets.PACKETS.sendTo(sender, (S2CPacket)new SetCameraViewPacket((Entity)sender));
        }
    }
}

