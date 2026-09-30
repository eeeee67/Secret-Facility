/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  de.maxhenkel.voicechat.api.Entity
 *  de.maxhenkel.voicechat.plugins.impl.audiochannel.EntityAudioChannelImpl
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 */
package com.railwayteam.railways.mixin.compat.voicechat;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.railwayteam.railways.annotation.mixin.ConditionalMixin;
import com.railwayteam.railways.compat.Mods;
import com.railwayteam.railways.content.conductor.ConductorPossessionController;
import de.maxhenkel.voicechat.api.Entity;
import de.maxhenkel.voicechat.plugins.impl.audiochannel.EntityAudioChannelImpl;
import java.util.UUID;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@ConditionalMixin(mods={Mods.VOICECHAT})
@Mixin(value={EntityAudioChannelImpl.class})
public class EntityAudioChannelImplMixin {
    @WrapOperation(method={"broadcast"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/Entity;getEyePosition()Lnet/minecraft/world/phys/Vec3;")})
    private Vec3 useConductorSpyPosition(net.minecraft.world.entity.Entity instance, Operation<Vec3> original) {
        if (instance instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer)instance;
            if (ConductorPossessionController.isPossessingConductor(instance)) {
                return serverPlayer.m_8954_().m_146892_();
            }
        }
        return (Vec3)original.call(new Object[]{instance});
    }

    @WrapOperation(method={"send([B)V", "send(Lde/maxhenkel/voicechat/api/packets/MicrophonePacket;)V", "flush"}, at={@At(value="INVOKE", target="Lde/maxhenkel/voicechat/api/Entity;getUuid()Ljava/util/UUID;")}, remap=false)
    private UUID useConductorSpyUUID(Entity instance, Operation<UUID> original) {
        ServerPlayer serverPlayer;
        Object object = instance.getEntity();
        if (object instanceof ServerPlayer && ConductorPossessionController.isPossessingConductor((net.minecraft.world.entity.Entity)(serverPlayer = (ServerPlayer)object))) {
            return serverPlayer.m_8954_().m_20148_();
        }
        return (UUID)original.call(new Object[]{instance});
    }
}

