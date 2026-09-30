/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package com.railwayteam.railways.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ShapeUtils {
    public static boolean isTouching(Vec3 globalHitVec, BlockPos pos, VoxelShape shape) {
        return ShapeUtils.isTouching(globalHitVec.m_82492_((double)pos.m_123341_(), (double)pos.m_123342_(), (double)pos.m_123343_()), shape);
    }

    public static boolean isTouching(Vec3 hitVec, VoxelShape shape) {
        for (AABB box : shape.m_83299_()) {
            if (!box.m_82400_(0.01).m_82390_(hitVec)) continue;
            return true;
        }
        return false;
    }
}

