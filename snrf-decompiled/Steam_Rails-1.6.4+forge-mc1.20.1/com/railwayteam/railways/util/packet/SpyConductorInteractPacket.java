/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 */
package com.railwayteam.railways.util.packet;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.content.conductor.ConductorPossessionController;
import com.railwayteam.railways.multiloader.C2SPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

public class SpyConductorInteractPacket
implements C2SPacket {
    final BlockPos pos;

    public SpyConductorInteractPacket(BlockPos pos) {
        this.pos = pos;
    }

    public SpyConductorInteractPacket(FriendlyByteBuf buf) {
        this.pos = buf.m_130135_();
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.m_130064_(this.pos);
    }

    @Override
    public void handle(ServerPlayer sender) {
        ConductorEntity conductor = ConductorPossessionController.getPossessingConductor((Entity)sender);
        if (conductor != null) {
            conductor.onSpyInteract(this.pos);
        }
    }
}

