/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.schedule.TrainHatOffsets
 *  net.minecraft.client.model.EntityModel
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin.client;

import com.railwayteam.railways.content.conductor.ConductorEntityModel;
import com.simibubi.create.content.trains.schedule.TrainHatOffsets;
import net.minecraft.client.model.EntityModel;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={TrainHatOffsets.class}, remap=false)
public class MixinTrainHatOffsets {
    @Inject(at={@At(value="HEAD")}, method={"getOffset"}, cancellable=true)
    private static void inj$getOffset(EntityModel<?> model, CallbackInfoReturnable<Vec3> cir) {
        if (model instanceof ConductorEntityModel) {
            cir.setReturnValue((Object)new Vec3(0.0, -1.0, 0.0));
        }
    }
}

