/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.bogey.StandardBogeyBlockEntity
 *  net.minecraft.core.Direction
 *  org.spongepowered.asm.mixin.Mixin
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.mixin_interfaces.IStandardBogeyTEVirtualCoupling;
import com.simibubi.create.content.trains.bogey.StandardBogeyBlockEntity;
import net.minecraft.core.Direction;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value={StandardBogeyBlockEntity.class}, remap=false)
public class MixinStandardBogeyBlockEntity
implements IStandardBogeyTEVirtualCoupling {
    private double coupling = -1.0;
    private Direction direction = Direction.UP;
    private boolean front = false;

    @Override
    public void setCouplingDistance(double distance) {
        this.coupling = distance;
    }

    @Override
    public double getCouplingDistance() {
        return this.coupling;
    }

    @Override
    public void setCouplingDirection(Direction direction) {
        this.direction = direction;
    }

    @Override
    public Direction getCouplingDirection() {
        return this.direction;
    }

    @Override
    public void setFront(boolean front) {
        this.front = front;
    }

    @Override
    public boolean getFront() {
        return this.front;
    }
}

