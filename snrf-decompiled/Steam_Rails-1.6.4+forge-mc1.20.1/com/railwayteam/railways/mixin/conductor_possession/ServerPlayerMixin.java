/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin.conductor_possession;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.content.conductor.ConductorPossessionController;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ServerPlayer.class}, priority=1200)
public class ServerPlayerMixin {
    @Redirect(method={"tick"}, at=@At(value="INVOKE", target="Lnet/minecraft/server/level/ServerPlayer;absMoveTo(DDDFF)V"))
    private void railways$securitycraft$tick(ServerPlayer player, double x, double y, double z, float yaw, float pitch) {
        if (player.m_8954_().getClass().getName().equals("net.geforcemods.securitycraft.entity.camera.SecurityCamera")) {
            return;
        }
        if (!ConductorPossessionController.isPossessingConductor((Entity)player)) {
            player.m_19890_(x, y, z, yaw, pitch);
        }
    }

    @Inject(method={"setCamera"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$railways$setCamera(Entity entityToSpectate, CallbackInfo ci) {
        if (entityToSpectate instanceof ConductorEntity) {
            ci.cancel();
        }
    }
}

