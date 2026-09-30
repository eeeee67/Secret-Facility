/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.railwayteam.railways.util.packet;

import com.railwayteam.railways.content.minecarts.MinecartJukebox;
import com.railwayteam.railways.multiloader.S2CPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class JukeboxCartPacket
implements S2CPacket {
    final int id;
    final ItemStack record;

    public JukeboxCartPacket(Entity target, ItemStack disc) {
        this.id = target.m_19879_();
        this.record = disc;
    }

    public JukeboxCartPacket(FriendlyByteBuf buf) {
        this.id = buf.readInt();
        this.record = buf.m_130267_();
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.writeInt(this.id);
        buffer.m_130055_(this.record);
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    public void handle(Minecraft mc) {
        Entity target;
        ClientLevel level = mc.f_91073_;
        if (level != null && (target = level.m_6815_(this.id)) instanceof MinecartJukebox) {
            MinecartJukebox juke = (MinecartJukebox)target;
            juke.insertRecord(this.record);
        }
    }
}

