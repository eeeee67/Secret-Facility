/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 */
package com.railwayteam.railways.util.packet;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.content.conductor.ConductorPossessionController;
import com.railwayteam.railways.multiloader.S2CPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class SetCameraViewPacket
implements S2CPacket {
    private final int id;

    public SetCameraViewPacket(Entity camera) {
        this.id = camera.m_19879_();
    }

    public SetCameraViewPacket(FriendlyByteBuf buf) {
        this.id = buf.m_130242_();
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.m_130130_(this.id);
    }

    @Override
    public void handle(Minecraft mc) {
        Entity entity = mc.f_91073_.m_6815_(this.id);
        boolean isCamera = entity instanceof ConductorEntity;
        if (isCamera || entity instanceof Player) {
            mc.m_91118_(entity);
            if (isCamera) {
                ConductorPossessionController.setRenderPosition(entity);
                if (mc.f_91074_ != null) {
                    mc.f_91074_.f_20900_ = 0.0f;
                    mc.f_91074_.f_20902_ = 0.0f;
                    mc.f_91074_.m_6862_(false);
                }
            }
            mc.f_91060_.m_109818_();
        }
    }
}

