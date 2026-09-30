/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.kinetics.flywheel.FlywheelBlockEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.mixin_interfaces.ICarriageFlywheel;
import com.simibubi.create.content.kinetics.flywheel.FlywheelBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={FlywheelBlockEntity.class})
public class MixinFlywheelBlockEntity
implements ICarriageFlywheel {
    @Shadow
    float angle;

    @Override
    public float railways$getAngle() {
        return this.angle;
    }

    @Override
    public void railways$setAngle(float angle) {
        this.angle = angle;
    }
}

