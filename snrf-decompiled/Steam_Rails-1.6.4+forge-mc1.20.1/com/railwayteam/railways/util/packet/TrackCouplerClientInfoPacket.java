/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.railwayteam.railways.util.packet;

import com.railwayteam.railways.content.coupling.coupler.TrackCouplerBlockEntity;
import com.railwayteam.railways.multiloader.S2CPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class TrackCouplerClientInfoPacket
implements S2CPacket {
    final BlockPos blockPos;
    final TrackCouplerBlockEntity.ClientInfo info;

    public TrackCouplerClientInfoPacket(TrackCouplerBlockEntity te) {
        this.blockPos = te.m_58899_();
        this.info = te.getClientInfo();
    }

    public TrackCouplerClientInfoPacket(FriendlyByteBuf buf) {
        this.blockPos = buf.m_130135_();
        this.info = new TrackCouplerBlockEntity.ClientInfo(buf.m_130260_());
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.m_130064_(this.blockPos);
        buffer.m_130079_(this.info.write());
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    public void handle(Minecraft mc) {
        BlockEntity te;
        ClientLevel level = mc.f_91073_;
        if (level != null && (te = level.m_7702_(this.blockPos)) instanceof TrackCouplerBlockEntity) {
            TrackCouplerBlockEntity couplerTile = (TrackCouplerBlockEntity)te;
            couplerTile.setClientInfo(this.info);
        }
    }
}

