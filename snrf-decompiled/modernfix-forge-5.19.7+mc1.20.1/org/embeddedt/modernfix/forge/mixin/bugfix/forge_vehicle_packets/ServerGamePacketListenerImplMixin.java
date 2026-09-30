/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.server.network.ServerGamePacketListenerImpl
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package org.embeddedt.modernfix.forge.mixin.bugfix.forge_vehicle_packets;

import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={ServerGamePacketListenerImpl.class})
public class ServerGamePacketListenerImplMixin {
    @Shadow
    public ServerPlayer f_9743_;

    @Redirect(method={"handleMoveVehicle"}, at=@At(value="INVOKE", target="Lnet/minecraft/server/level/ServerPlayer;absMoveTo(DDDFF)V"), require=0)
    private void movePlayerUsingPositionRider(ServerPlayer player, double x, double y, double z, float yRot, float xRot, ServerboundMoveVehiclePacket packet) {
        if (player == this.f_9743_) {
            Vec3 oldPos = this.f_9743_.m_20182_();
            yRot = this.f_9743_.m_146908_();
            xRot = this.f_9743_.m_146909_();
            float yHeadRot = this.f_9743_.m_6080_();
            this.f_9743_.m_20201_().m_7332_((Entity)this.f_9743_);
            this.f_9743_.m_146922_(yRot);
            this.f_9743_.m_146926_(xRot);
            this.f_9743_.m_5616_(yHeadRot);
            this.f_9743_.f_19854_ = oldPos.f_82479_;
            this.f_9743_.f_19855_ = oldPos.f_82480_;
            this.f_9743_.f_19856_ = oldPos.f_82481_;
        } else {
            player.m_19890_(x, y, z, yRot, xRot);
        }
    }
}

