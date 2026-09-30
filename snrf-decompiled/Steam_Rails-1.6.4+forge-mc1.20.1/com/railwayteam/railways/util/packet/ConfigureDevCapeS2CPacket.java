/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.FriendlyByteBuf
 */
package com.railwayteam.railways.util.packet;

import com.railwayteam.railways.multiloader.S2CPacket;
import com.railwayteam.railways.util.DevCapeUtils;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;

public record ConfigureDevCapeS2CPacket(UUID uuid, boolean useDevCape) implements S2CPacket
{
    public ConfigureDevCapeS2CPacket(FriendlyByteBuf buf) {
        this(buf.m_130259_(), buf.readBoolean());
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.m_130077_(this.uuid);
        buffer.writeBoolean(this.useDevCape);
    }

    @Override
    public void handle(Minecraft mc) {
        DevCapeUtils.usageStatusClientside.put(this.uuid, this.useDevCape);
    }
}

