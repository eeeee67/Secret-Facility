/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.schedule.TrainHatArmorLayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin.client;

import com.railwayteam.railways.config.CRConfigs;
import com.railwayteam.railways.registry.CREntities;
import com.simibubi.create.content.trains.schedule.TrainHatArmorLayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={TrainHatArmorLayer.class})
public class MixinTrainHatArmorLayer {
    @Inject(method={"shouldRenderOn"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$shouldRenderOn(LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
        if (entity != null && CREntities.CONDUCTOR.is((Entity)entity) && !((Boolean)CRConfigs.client().renderNormalCap.get()).booleanValue()) {
            cir.setReturnValue((Object)false);
        }
    }
}

