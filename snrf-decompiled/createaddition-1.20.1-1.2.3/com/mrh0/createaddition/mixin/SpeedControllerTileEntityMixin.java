/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.kinetics.speedController.SpeedControllerBlockEntity
 *  com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 */
package com.mrh0.createaddition.mixin;

import com.mrh0.createaddition.blocks.digital_adapter.ISpeedControllerAdapter;
import com.simibubi.create.content.kinetics.speedController.SpeedControllerBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={SpeedControllerBlockEntity.class}, remap=false)
public abstract class SpeedControllerTileEntityMixin
implements ISpeedControllerAdapter {
    @Shadow
    protected ScrollValueBehaviour targetSpeed;

    @Override
    public void setTargetSpeed(int speed) {
        this.targetSpeed.setValue(speed);
    }

    @Override
    public int getTargetSpeed() {
        return this.targetSpeed.getValue();
    }
}

