/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  de.maxhenkel.voicechat.voice.server.Server
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Slice
 */
package com.railwayteam.railways.mixin.compat.voicechat;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.railwayteam.railways.annotation.mixin.ConditionalMixin;
import com.railwayteam.railways.compat.Mods;
import com.railwayteam.railways.content.conductor.ConductorPossessionController;
import de.maxhenkel.voicechat.voice.server.Server;
import java.util.UUID;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@ConditionalMixin(mods={Mods.VOICECHAT})
@Mixin(value={Server.class})
public class ServerMixin {
    @WrapOperation(method={"processProximityPacket"}, at={@At(value="INVOKE", target="Lnet/minecraft/server/level/ServerPlayer;position()Lnet/minecraft/world/phys/Vec3;")})
    private Vec3 useConductorSpyPosition(ServerPlayer instance, Operation<Vec3> original) {
        if (ConductorPossessionController.isPossessingConductor((Entity)instance)) {
            return instance.m_8954_().m_20182_();
        }
        return (Vec3)original.call(new Object[]{instance});
    }

    @WrapOperation(method={"processProximityPacket"}, at={@At(value="INVOKE", target="Lnet/minecraft/server/level/ServerPlayer;getUUID()Ljava/util/UUID;")}, slice={@Slice(from=@At(value="INVOKE", target="Lnet/minecraft/server/level/ServerPlayer;isCrouching()Z"))})
    private UUID useConductorSpyUUID(ServerPlayer instance, Operation<UUID> original) {
        if (ConductorPossessionController.isPossessingConductor((Entity)instance)) {
            return instance.m_8954_().m_20148_();
        }
        return (UUID)original.call(new Object[]{instance});
    }
}

