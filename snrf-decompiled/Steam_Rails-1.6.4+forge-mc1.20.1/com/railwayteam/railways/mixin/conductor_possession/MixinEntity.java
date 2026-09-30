/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin.conductor_possession;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.content.conductor.ConductorPossessionController;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Entity.class})
public class MixinEntity {
    @Inject(method={"turn"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$turn(double yaw, double pitch, CallbackInfo ci) {
        Player this$player;
        ConductorEntity conductor;
        MixinEntity mixinEntity = this;
        if (mixinEntity instanceof Player && (conductor = ConductorPossessionController.getPossessingConductor((Entity)(this$player = (Player)mixinEntity))) != null) {
            ci.cancel();
            conductor.turnView(yaw, pitch);
        }
    }

    @Inject(method={"push(Lnet/minecraft/world/entity/Entity;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$stopPushing(Entity entity, CallbackInfo ci) {
        if (ConductorPossessionController.getPossessingConductor((Entity)this) == entity) {
            ci.cancel();
        }
    }
}

