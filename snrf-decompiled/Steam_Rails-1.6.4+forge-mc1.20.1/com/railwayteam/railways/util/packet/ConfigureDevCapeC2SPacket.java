/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 */
package com.railwayteam.railways.util.packet;

import com.railwayteam.railways.multiloader.C2SPacket;
import com.railwayteam.railways.multiloader.PlayerSelection;
import com.railwayteam.railways.multiloader.S2CPacket;
import com.railwayteam.railways.registry.CRPackets;
import com.railwayteam.railways.util.DevCapeUtils;
import com.railwayteam.railways.util.packet.ConfigureDevCapeS2CPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;

public record ConfigureDevCapeC2SPacket(boolean useDevCape) implements C2SPacket
{
    public ConfigureDevCapeC2SPacket(FriendlyByteBuf buf) {
        this(buf.readBoolean());
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.writeBoolean(this.useDevCape);
    }

    @Override
    public void handle(ServerPlayer sender) {
        DevCapeUtils.usageStatusServerside.put(sender.m_20148_(), this.useDevCape);
        CRPackets.PACKETS.sendTo(PlayerSelection.all(), (S2CPacket)new ConfigureDevCapeS2CPacket(sender.m_20148_(), this.useDevCape));
    }
}

