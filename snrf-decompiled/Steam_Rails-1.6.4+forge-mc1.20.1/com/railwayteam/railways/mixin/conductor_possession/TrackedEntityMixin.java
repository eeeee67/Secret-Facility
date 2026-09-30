/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ChunkMap$TrackedEntity
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package com.railwayteam.railways.mixin.conductor_possession;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.content.conductor.ConductorPossessionController;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={ChunkMap.TrackedEntity.class}, priority=1200)
public abstract class TrackedEntityMixin {
    @Shadow
    @Final
    Entity f_140472_;
    @Unique
    private boolean shouldBeSent = false;

    @Inject(method={"updatePlayer"}, at={@At(value="FIELD", target="Lnet/minecraft/world/phys/Vec3;x:D", ordinal=0)}, locals=LocalCapture.CAPTURE_FAILSOFT)
    private void railways$securitycraft$onUpdatePlayer(ServerPlayer player, CallbackInfo callback, Vec3 unused, double viewDistance) {
        if (ConductorPossessionController.isPossessingConductor((Entity)player)) {
            Vec3 relativePosToCamera = player.m_8954_().m_20182_().m_82546_(this.f_140472_.m_20182_());
            if (relativePosToCamera.f_82479_ >= -viewDistance && relativePosToCamera.f_82479_ <= viewDistance && relativePosToCamera.f_82481_ >= -viewDistance && relativePosToCamera.f_82481_ <= viewDistance) {
                this.shouldBeSent = true;
            }
        }
    }

    @ModifyVariable(method={"updatePlayer"}, ordinal=0, at=@At(value="JUMP", opcode=153, shift=At.Shift.BEFORE, ordinal=1))
    public boolean railways$securitycraft$modifyFlag(boolean original) {
        boolean shouldBeSent = this.shouldBeSent;
        this.shouldBeSent = false;
        return this.f_140472_ instanceof ConductorEntity || original || shouldBeSent;
    }
}

