/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 */
package com.railwayteam.railways.util.packet;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.multiloader.C2SPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class CameraMovePacketOld
implements C2SPacket {
    final int id;
    final float yRot;
    final float xRot;

    public CameraMovePacketOld(ConductorEntity entity, float yRot, float xRot) {
        this.id = entity.m_19879_();
        this.yRot = yRot;
        this.xRot = xRot;
    }

    public CameraMovePacketOld(FriendlyByteBuf buf) {
        this.id = buf.m_130242_();
        this.yRot = buf.readFloat();
        this.xRot = buf.readFloat();
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.m_130130_(this.id);
        buffer.writeFloat(this.yRot);
        buffer.writeFloat(this.xRot);
    }

    @Override
    public void handle(ServerPlayer sender) {
        Entity entity = sender.f_19853_.m_6815_(this.id);
        if (entity instanceof ConductorEntity) {
            ConductorEntity conductor = (ConductorEntity)entity;
            if (sender.m_8954_() == conductor) {
                conductor.m_146922_(this.yRot % 360.0f);
                conductor.m_146926_(Mth.m_14036_((float)this.xRot, (float)-90.0f, (float)90.0f) % 360.0f);
            }
        }
    }
}

