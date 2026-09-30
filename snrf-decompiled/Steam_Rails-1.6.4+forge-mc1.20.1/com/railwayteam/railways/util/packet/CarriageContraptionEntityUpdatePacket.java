/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.entity.CarriageContraptionEntity
 *  com.simibubi.create.content.trains.entity.Train
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.world.entity.Entity
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.railwayteam.railways.util.packet;

import com.railwayteam.railways.mixin.AccessorCarriageContraptionEntity;
import com.railwayteam.railways.mixin_interfaces.IUpdateCount;
import com.railwayteam.railways.multiloader.S2CPacket;
import com.simibubi.create.content.trains.entity.CarriageContraptionEntity;
import com.simibubi.create.content.trains.entity.Train;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class CarriageContraptionEntityUpdatePacket
implements S2CPacket {
    final int id;
    final int carriageIndex;
    final UUID trainId;

    public CarriageContraptionEntityUpdatePacket(CarriageContraptionEntity target, Train train) {
        this.id = target.m_19879_();
        this.carriageIndex = target.carriageIndex;
        this.trainId = train.id;
    }

    public CarriageContraptionEntityUpdatePacket(FriendlyByteBuf buf) {
        this.id = buf.readInt();
        this.carriageIndex = buf.readInt();
        this.trainId = buf.m_130259_();
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.writeInt(this.id);
        buffer.writeInt(this.carriageIndex);
        buffer.m_130077_(this.trainId);
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    public void handle(Minecraft mc) {
        Entity target;
        ClientLevel level = mc.f_91073_;
        if (level != null && (target = level.m_6815_(this.id)) instanceof CarriageContraptionEntity) {
            CarriageContraptionEntity cce = (CarriageContraptionEntity)target;
            cce.trainId = this.trainId;
            ((AccessorCarriageContraptionEntity)cce).railways$setCarriage(null);
            cce.carriageIndex = this.carriageIndex;
            ((AccessorCarriageContraptionEntity)cce).railways$bindCarriage();
            ((IUpdateCount)cce).railways$markUpdate();
        }
    }
}

