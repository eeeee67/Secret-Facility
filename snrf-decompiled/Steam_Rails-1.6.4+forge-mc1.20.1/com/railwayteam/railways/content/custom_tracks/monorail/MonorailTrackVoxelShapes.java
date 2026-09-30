/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.track.TrackVoxelShapes
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.phys.shapes.BooleanOp
 *  net.minecraft.world.phys.shapes.Shapes
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package com.railwayteam.railways.content.custom_tracks.monorail;

import com.simibubi.create.content.trains.track.TrackVoxelShapes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MonorailTrackVoxelShapes
extends TrackVoxelShapes {
    public static VoxelShape orthogonal() {
        return Block.m_49796_((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
    }

    public static VoxelShape longOrthogonalX() {
        return Block.m_49796_((double)-3.3, (double)0.0, (double)0.0, (double)19.3, (double)16.0, (double)16.0);
    }

    public static VoxelShape longOrthogonalZ() {
        return Block.m_49796_((double)0.0, (double)0.0, (double)-3.3, (double)16.0, (double)16.0, (double)19.3);
    }

    public static VoxelShape longOrthogonalZOffset() {
        return Block.m_49796_((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)24.0);
    }

    public static VoxelShape ascending() {
        int offset = -9;
        int verticalOffset = 1;
        VoxelShape shape = Block.m_49796_((double)0.0, (double)verticalOffset, (double)offset, (double)16.0, (double)(16 + verticalOffset), (double)(16 + offset));
        VoxelShape[] shapes = new VoxelShape[6];
        for (int i = 0; i < 6; ++i) {
            int off = (i + 1) * 2;
            shapes[i] = Block.m_49796_((double)0.0, (double)(off + verticalOffset), (double)(off + offset), (double)16.0, (double)(16 + off + verticalOffset), (double)(16 + off + offset));
        }
        return Shapes.m_83124_((VoxelShape)shape, (VoxelShape[])shapes);
    }

    public static VoxelShape diagonal() {
        VoxelShape shape = Block.m_49796_((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)16.0, (double)16.0);
        int half_count = 2;
        VoxelShape[] shapes = new VoxelShape[4];
        int off = 0;
        for (int i = 0; i < 2; ++i) {
            off = (i + 1) * 2;
            shapes[i * 2] = Block.m_49796_((double)off, (double)0.0, (double)off, (double)(16 + off), (double)16.0, (double)(16 + off));
            shapes[i * 2 + 1] = Block.m_49796_((double)(-off), (double)0.0, (double)(-off), (double)(16 - off), (double)16.0, (double)(16 - off));
        }
        shape = Shapes.m_83124_((VoxelShape)shape, (VoxelShape[])shapes);
        off = 10;
        shape = Shapes.m_83113_((VoxelShape)shape, (VoxelShape)Block.m_49796_((double)off, (double)0.0, (double)off, (double)(16 + off), (double)16.0, (double)(16 + off)), (BooleanOp)BooleanOp.f_82685_);
        shape = Shapes.m_83113_((VoxelShape)shape, (VoxelShape)Block.m_49796_((double)(-off), (double)0.0, (double)(-off), (double)(16 - off), (double)16.0, (double)(16 - off)), (BooleanOp)BooleanOp.f_82685_);
        off = 0;
        shape = Shapes.m_83110_((VoxelShape)shape, (VoxelShape)Block.m_49796_((double)off, (double)0.0, (double)off, (double)(16 + off), (double)16.0, (double)(16 + off)));
        shape = Shapes.m_83110_((VoxelShape)shape, (VoxelShape)Block.m_49796_((double)(-off), (double)0.0, (double)(-off), (double)(16 - off), (double)16.0, (double)(16 - off)));
        return shape.m_83296_();
    }
}

