/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 */
package com.railwayteam.railways.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;

public class BlockPosUtils {
    public static BlockPos normalize(BlockPos pos) {
        double length = Math.sqrt(pos.m_123331_(Vec3i.f_123288_));
        return BlockPos.m_274561_((double)Math.round((double)pos.m_123341_() / length), (double)Math.round((double)pos.m_123342_() / length), (double)Math.round((double)pos.m_123343_() / length));
    }

    public static BlockPos min(BlockPos a, BlockPos b) {
        return new BlockPos(Math.min(a.m_123341_(), b.m_123341_()), Math.min(a.m_123342_(), b.m_123342_()), Math.min(a.m_123343_(), b.m_123343_()));
    }

    public static BlockPos max(BlockPos a, BlockPos b) {
        return new BlockPos(Math.max(a.m_123341_(), b.m_123341_()), Math.max(a.m_123342_(), b.m_123342_()), Math.max(a.m_123343_(), b.m_123343_()));
    }
}

