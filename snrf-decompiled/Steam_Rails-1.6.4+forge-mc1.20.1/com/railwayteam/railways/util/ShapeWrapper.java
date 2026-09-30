/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.utility.VoxelShaper
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package com.railwayteam.railways.util;

import com.simibubi.create.foundation.utility.VoxelShaper;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ShapeWrapper {
    private final Object shape;

    public ShapeWrapper(VoxelShape shape) {
        this.shape = shape;
    }

    public ShapeWrapper(VoxelShaper shaper) {
        this.shape = shaper;
    }

    public static ShapeWrapper wrapped(VoxelShape shape) {
        return new ShapeWrapper(shape);
    }

    public static ShapeWrapper wrapped(VoxelShaper shaper) {
        return new ShapeWrapper(shaper);
    }

    public VoxelShape get() {
        if (this.shape instanceof VoxelShape) {
            return (VoxelShape)this.shape;
        }
        if (this.shape instanceof VoxelShaper) {
            return ((VoxelShaper)this.shape).get(Direction.Axis.X);
        }
        return null;
    }

    public VoxelShape get(Direction.Axis axis) {
        if (this.shape instanceof VoxelShape) {
            return (VoxelShape)this.shape;
        }
        if (this.shape instanceof VoxelShaper) {
            return ((VoxelShaper)this.shape).get(axis);
        }
        return null;
    }

    public VoxelShape get(Direction direction) {
        if (this.shape instanceof VoxelShape) {
            return (VoxelShape)this.shape;
        }
        if (this.shape instanceof VoxelShaper) {
            return ((VoxelShaper)this.shape).get(direction);
        }
        return null;
    }
}

