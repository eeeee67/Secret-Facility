/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraftforge.network.NetworkEvent$Context
 */
package com.mrh0.createaddition.network;

import com.mrh0.createaddition.CreateAddition;
import com.mrh0.createaddition.network.IObserveTileEntity;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.network.NetworkEvent;

public class ObservePacket {
    private BlockPos pos;
    private int node;
    private static int cooldown = 0;

    public ObservePacket(BlockPos pos, int node) {
        this.pos = pos;
        this.node = node;
    }

    public static void encode(ObservePacket packet, FriendlyByteBuf tag) {
        tag.m_130064_(packet.pos);
        tag.writeInt(packet.node);
    }

    public static ObservePacket decode(FriendlyByteBuf buf) {
        ObservePacket scp = new ObservePacket(buf.m_130135_(), buf.readInt());
        return scp;
    }

    public static void handle(ObservePacket pkt, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            try {
                ServerPlayer player = ((NetworkEvent.Context)ctx.get()).getSender();
                if (player != null) {
                    ObservePacket.sendUpdate(pkt, player);
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        });
        ctx.get().setPacketHandled(true);
    }

    private static void sendUpdate(ObservePacket pkt, ServerPlayer player) {
        BlockEntity te = player.m_9236_().m_7702_(pkt.pos);
        if (te != null && te instanceof IObserveTileEntity) {
            IObserveTileEntity ote = (IObserveTileEntity)te;
            ote.onObserved(player, pkt);
            Packet supdatetileentitypacket = te.m_58483_();
            if (supdatetileentitypacket != null) {
                player.f_8906_.m_9829_(supdatetileentitypacket);
            }
        }
    }

    public static void tick() {
        if (--cooldown < 0) {
            cooldown = 0;
        }
    }

    public static boolean send(BlockPos pos, int node) {
        if (cooldown > 0) {
            return false;
        }
        cooldown = 10;
        CreateAddition.Network.sendToServer((Object)new ObservePacket(pos, node));
        return true;
    }

    public BlockPos getPos() {
        return this.pos;
    }

    public int getNode() {
        return this.node;
    }
}

