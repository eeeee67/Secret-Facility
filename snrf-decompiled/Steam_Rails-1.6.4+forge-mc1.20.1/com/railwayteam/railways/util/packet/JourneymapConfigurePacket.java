/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 */
package com.railwayteam.railways.util.packet;

import com.railwayteam.railways.events.CommonEvents;
import com.railwayteam.railways.multiloader.C2SPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;

public record JourneymapConfigurePacket(boolean wantPackets) implements C2SPacket
{
    public JourneymapConfigurePacket(FriendlyByteBuf buf) {
        this(buf.readBoolean());
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.writeBoolean(this.wantPackets);
    }

    @Override
    public void handle(ServerPlayer sender) {
        if (this.wantPackets) {
            CommonEvents.journeymapUsers.add(sender.m_20148_());
        } else {
            CommonEvents.journeymapUsers.remove(sender.m_20148_());
        }
    }
}

