/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.utility.Components
 *  net.minecraft.network.Connection
 *  net.minecraft.network.PacketSendListener
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.PacketFlow
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.server.network.ServerGamePacketListenerImpl
 *  net.minecraft.world.MenuProvider
 *  net.minecraft.world.entity.Pose
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.common.util.FakePlayer
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.forge;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.content.conductor.IConductorHoldingFakePlayer;
import com.simibubi.create.foundation.utility.Components;
import java.lang.ref.WeakReference;
import java.util.OptionalInt;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketSendListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.FakePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ConductorFakePlayerForge
extends FakePlayer
implements IConductorHoldingFakePlayer {
    private static final Connection NETWORK_MANAGER = new Connection(PacketFlow.CLIENTBOUND);
    private final WeakReference<ConductorEntity> conductor;

    public ConductorFakePlayerForge(ServerLevel level, ConductorEntity conductor) {
        super(level, ConductorEntity.FAKE_PLAYER_PROFILE);
        this.f_8906_ = new ConductorNetHandler(level.m_7654_(), (ServerPlayer)this);
        this.conductor = new WeakReference<ConductorEntity>(conductor);
    }

    @NotNull
    public OptionalInt m_5893_(MenuProvider container) {
        return OptionalInt.empty();
    }

    @NotNull
    public Component m_5446_() {
        return Components.translatable((String)"railways.conductor_name");
    }

    public float m_20236_(@NotNull Pose pose) {
        return 0.0f;
    }

    public Vec3 m_20182_() {
        return new Vec3(this.m_20185_(), this.m_20186_(), this.m_20189_());
    }

    public float m_36333_() {
        return 0.015625f;
    }

    public boolean m_36391_(boolean ignoreHunger) {
        return false;
    }

    @NotNull
    public ItemStack m_5584_(@NotNull Level world, ItemStack stack) {
        stack.m_41774_(1);
        return stack;
    }

    @Override
    @Nullable
    public ConductorEntity getConductor() {
        return (ConductorEntity)((Object)this.conductor.get());
    }

    private static class ConductorNetHandler
    extends ServerGamePacketListenerImpl {
        public ConductorNetHandler(MinecraftServer server, ServerPlayer player) {
            super(server, NETWORK_MANAGER, player);
        }

        public void m_9829_(@NotNull Packet<?> packet) {
        }

        public void m_243119_(Packet<?> packet, @Nullable PacketSendListener listener) {
        }
    }
}

