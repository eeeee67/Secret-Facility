/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraftforge.network.NetworkEvent$Context
 *  net.minecraftforge.network.PacketDistributor
 */
package com.mrh0.createaddition.network;

import com.mrh0.createaddition.CreateAddition;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

public class EnergyNetworkPacket {
    private BlockPos pos;
    private int demand;
    private int buff;
    public static double clientSaturation = 0.0;
    public static int clientDemand = 0;
    public static int clientBuff = 0;

    public EnergyNetworkPacket(BlockPos pos, int demand, int buff) {
        this.pos = pos;
        this.demand = demand;
        this.buff = buff;
    }

    public static void encode(EnergyNetworkPacket packet, FriendlyByteBuf tag) {
        tag.m_130064_(packet.pos);
        tag.writeInt(packet.demand);
        tag.writeInt(packet.buff);
    }

    public static EnergyNetworkPacket decode(FriendlyByteBuf buf) {
        EnergyNetworkPacket scp = new EnergyNetworkPacket(buf.m_130135_(), buf.readInt(), buf.readInt());
        return scp;
    }

    public static void handle(EnergyNetworkPacket pkt, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            try {
                EnergyNetworkPacket.updateClientCache(pkt.pos, pkt.demand, pkt.buff);
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        });
        ctx.get().setPacketHandled(true);
    }

    private static void updateClientCache(BlockPos pos, int demand, int buff) {
        clientDemand = demand;
        clientBuff = buff;
        clientSaturation = buff - demand;
    }

    public static void send(BlockPos pos, int demand, int buff, ServerPlayer player) {
        CreateAddition.Network.send(PacketDistributor.PLAYER.with(() -> player), (Object)new EnergyNetworkPacket(pos, demand, buff));
    }
}

