/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllShapes
 *  com.simibubi.create.AllShapes$Builder
 *  com.simibubi.create.foundation.utility.VoxelShaper
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.phys.shapes.BooleanOp
 *  net.minecraft.world.phys.shapes.Shapes
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package com.railwayteam.railways.registry;

import com.railwayteam.railways.content.custom_tracks.monorail.MonorailTrackVoxelShapes;
import com.simibubi.create.AllShapes;
import com.simibubi.create.foundation.utility.VoxelShaper;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CRShapes {
    public static final VoxelShaper SEMAPHORE = CRShapes.shape(4.0, 0.0, 4.0, 12.0, 16.0, 12.0).forDirectional(Direction.NORTH);
    public static final VoxelShaper ANDESITE_SWITCH_PROJECTILE = CRShapes.shape(0.0, 0.0, 0.0, 16.0, 28.0, 16.0).forDirectional(Direction.NORTH);
    public static final VoxelShaper BRASS_SWITCH_PROJECTILE = CRShapes.shape(0.0, 0.0, 0.0, 16.0, 19.0, 16.0).forDirectional(Direction.NORTH);
    public static final VoxelShaper ANDESITE_SWITCH = CRShapes.shape(0.0, 0.0, 0.0, 16.0, 5.0, 16.0).add(3.0, 0.0, 7.0, 13.0, 15.0, 9.0).add(6.0, 13.0, 6.0, 10.0, 15.0, 10.0).forDirectional(Direction.NORTH);
    public static final VoxelShaper BRASS_SWITCH = CRShapes.shape(0.0, 0.0, 0.0, 16.0, 5.0, 16.0).forDirectional(Direction.NORTH);
    public static final VoxelShape MONORAIL_COLLISION = CRShapes.shape(0.0, 0.0, 0.0, 16.0, 15.0, 16.0).build();
    public static final VoxelShaper MONORAIL_TRACK_ORTHO = CRShapes.shape(MonorailTrackVoxelShapes.orthogonal()).forHorizontal(Direction.NORTH);
    public static final VoxelShaper MONORAIL_TRACK_ASC = CRShapes.shape(MonorailTrackVoxelShapes.ascending()).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper MONORAIL_TRACK_DIAG = CRShapes.shape(MonorailTrackVoxelShapes.diagonal()).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper MONORAIL_TRACK_ORTHO_LONG = CRShapes.shape(MonorailTrackVoxelShapes.longOrthogonalZOffset()).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper MONORAIL_TRACK_CROSS_ORTHO_DIAG = CRShapes.shape(MONORAIL_TRACK_DIAG.get(Direction.SOUTH)).add(MONORAIL_TRACK_ORTHO.get(Direction.EAST)).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper MONORAIL_TRACK_CROSS_DIAG_ORTHO = CRShapes.shape(MONORAIL_TRACK_DIAG.get(Direction.SOUTH)).add(MONORAIL_TRACK_ORTHO.get(Direction.SOUTH)).forHorizontal(Direction.SOUTH);
    public static final VoxelShape MONORAIL_TRACK_CROSS = CRShapes.shape(MONORAIL_TRACK_ORTHO.get(Direction.SOUTH)).add(MONORAIL_TRACK_ORTHO.get(Direction.EAST)).build();
    public static final VoxelShape MONORAIL_TRACK_CROSS_DIAG = CRShapes.shape(MONORAIL_TRACK_DIAG.get(Direction.SOUTH)).add(MONORAIL_TRACK_DIAG.get(Direction.EAST)).build();
    public static final VoxelShape MONORAIL_TRACK_FALLBACK = CRShapes.shape(0.0, 0.0, 0.0, 16.0, 16.0, 16.0).build();
    public static VoxelShaper HEADSTOCK_LINK_PIN = CRShapes.shape(3.0, 5.0, 3.0, 13.0, 11.0, 4.0).add(5.0, 5.0, 4.0, 11.0, 11.0, 7.0).add(6.0, 6.0, 7.0, 10.0, 10.0, 9.0).add(5.0, 6.0, 9.0, 11.0, 10.0, 12.0).add(4.0, 5.0, 12.0, 12.0, 11.0, 13.0).add(0.0, 4.0, 0.0, 16.0, 16.0, 3.0).forHorizontal(Direction.SOUTH);
    public static VoxelShaper HEADSTOCK_BUFFER = CRShapes.shape(3.0, 5.0, 3.0, 13.0, 11.0, 4.0).add(5.0, 5.0, 4.0, 11.0, 11.0, 8.0).add(6.0, 6.0, 8.0, 10.0, 10.0, 12.0).add(4.0, 4.0, 12.0, 12.0, 12.0, 13.0).add(0.0, 4.0, 0.0, 16.0, 16.0, 3.0).forHorizontal(Direction.SOUTH);
    public static VoxelShaper HEADSTOCK_PLAIN = CRShapes.shape(0.0, 4.0, 0.0, 16.0, 16.0, 3.0).forHorizontal(Direction.SOUTH);
    public static VoxelShaper HEADSTOCK_KNUCKLE = CRShapes.shape(3.0, 5.0, 3.0, 13.0, 11.0, 4.0).add(4.0, 5.0, 4.0, 12.0, 11.0, 7.0).add(6.0, 6.0, 7.0, 10.0, 10.0, 9.0).add(4.0, 5.0, 9.0, 12.0, 11.0, 12.0).add(4.0, 5.0, 12.0, 6.0, 11.0, 15.0).add(5.0, 5.5, 14.0, 9.0, 10.5, 16.0).add(0.0, 4.0, 0.0, 16.0, 16.0, 3.0).forHorizontal(Direction.SOUTH);
    public static VoxelShaper HEADSTOCK_SCREWLINK = CRShapes.shape(4.0, 6.0, 3.0, 12.0, 10.0, 4.0).add(5.0, 6.0, 4.0, 11.0, 10.0, 6.0).add(7.0, 7.0, 6.0, 9.0, 9.0, 8.0).add(7.0, 6.5, 7.0, 9.0, 9.5, 11.0).add(0.0, 4.0, 0.0, 16.0, 16.0, 3.0).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper LINK_PIN = CRShapes.shape(3.0, 5.0, 0.0, 13.0, 11.0, 1.0).add(5.0, 5.0, 1.0, 11.0, 11.0, 4.0).add(6.0, 6.0, 4.0, 10.0, 10.0, 6.0).add(5.0, 6.0, 6.0, 11.0, 10.0, 9.0).add(4.0, 5.0, 9.0, 12.0, 11.0, 10.0).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper SMALL_BUFFER = CRShapes.shape(3.0, 5.0, 0.0, 13.0, 11.0, 1.0).add(5.0, 5.0, 1.0, 11.0, 11.0, 5.0).add(6.0, 6.0, 5.0, 10.0, 10.0, 9.0).add(4.0, 4.0, 9.0, 12.0, 12.0, 10.0).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper BIG_BUFFER = CRShapes.shape(0.0, 4.0, 0.0, 16.0, 12.0, 2.0).add(4.0, 4.0, 2.0, 12.0, 12.0, 8.0).add(5.0, 5.0, 8.0, 11.0, 11.0, 14.0).add(2.0, 2.0, 14.0, 16.0, 14.0, 14.0).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper KNUCKLE = CRShapes.shape(3.0, 5.0, 0.0, 13.0, 11.0, 1.0).add(4.0, 5.0, 1.0, 12.0, 11.0, 4.0).add(6.0, 6.0, 4.0, 10.0, 10.0, 6.0).add(4.0, 5.0, 6.0, 12.0, 11.0, 9.0).add(4.0, 5.0, 9.0, 6.0, 11.0, 12.0).add(5.0, 5.5, 11.0, 9.0, 10.5, 13.0).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper SCREWLINK = CRShapes.shape(4.0, 6.0, 0.0, 12.0, 10.0, 1.0).add(5.0, 6.0, 1.0, 11.0, 10.0, 3.0).add(7.0, 7.0, 3.0, 9.0, 9.0, 5.0).add(7.0, 6.5, 4.0, 9.0, 9.5, 8.0).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper BOILER = CRShapes.shape(CRShapes.boiler(0.0)).forHorizontal(Direction.EAST);
    public static final VoxelShaper BOILER_RAISED = CRShapes.shape(CRShapes.boiler(8.0)).forHorizontal(Direction.EAST);
    public static final VoxelShaper NARROW_TRACK_ORTHO = CRShapes.shape(-7.0, 0.0, 0.0, 23.0, 4.0, 16.0).forHorizontal(Direction.NORTH);
    public static final VoxelShaper NARROW_TRACK_ASC = CRShapes.shape(CRShapes.narrowAscending()).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper NARROW_TRACK_DIAG = CRShapes.shape(CRShapes.narrowDiagonal()).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper NARROW_TRACK_ORTHO_LONG = CRShapes.shape(-7.0, 0.0, 0.0, 23.0, 4.0, 24.0).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper NARROW_TRACK_CROSS_ORTHO_DIAG = CRShapes.shape(NARROW_TRACK_DIAG.get(Direction.SOUTH)).add(NARROW_TRACK_ORTHO.get(Direction.EAST)).forHorizontal(Direction.SOUTH);
    public static final VoxelShaper NARROW_TRACK_CROSS_DIAG_ORTHO = CRShapes.shape(NARROW_TRACK_DIAG.get(Direction.SOUTH)).add(NARROW_TRACK_ORTHO.get(Direction.SOUTH)).forHorizontal(Direction.SOUTH);
    public static final VoxelShape NARROW_TRACK_CROSS = CRShapes.shape(NARROW_TRACK_ORTHO.get(Direction.SOUTH)).add(NARROW_TRACK_ORTHO.get(Direction.EAST)).build();
    public static final VoxelShape NARROW_TRACK_CROSS_DIAG = CRShapes.shape(NARROW_TRACK_DIAG.get(Direction.SOUTH)).add(NARROW_TRACK_DIAG.get(Direction.EAST)).build();
    public static final VoxelShape INVISIBLE_BOGEY = CRShapes.shape(0.0, 7.0, 0.0, 16.0, 16.0, 16.0).build();
    public static final VoxelShape CONDUCTOR_WHISTLE_FLAG = CRShapes.shape(7.0, 0.0, 7.0, 9.0, 14.0, 9.0).add(9.0, 8.0, 7.99, 16.0, 14.0, 8.01).build();
    public static final VoxelShape COAL_STACK = CRShapes.shape(4.0, 0.0, 4.0, 12.0, 16.0, 12.0).add(3.0, 12.0, 3.0, 13.0, 15.0, 13.0).build();
    public static final VoxelShape OIL_STACK = CRShapes.shape(2.0, 0.0, 2.0, 14.0, 16.0, 14.0).add(0.0, 11.0, 0.0, 16.0, 14.0, 16.0).build();
    public static final VoxelShape WOOD_STACK = CRShapes.shape(4.0, 0.0, 4.0, 12.0, 4.0, 12.0).add(2.0, 4.0, 2.0, 14.0, 9.0, 14.0).add(0.0, 9.0, 0.0, 16.0, 14.0, 16.0).add(2.0, 14.0, 2.0, 14.0, 16.0, 14.0).build();
    public static final VoxelShaper CABOOSE_STACK = CRShapes.shape(4.0, 0.0, 4.0, 12.0, 2.0, 12.0).add(5.0, 2.0, 5.0, 11.0, 3.0, 11.0).add(6.0, 3.0, 6.0, 10.0, 10.0, 10.0).add(5.0, 10.0, 4.0, 11.0, 13.0, 12.0).forHorizontalAxis();
    public static final VoxelShaper LONG_STACK = CRShapes.shape(1.0, 0.0, 3.0, 15.0, 5.0, 13.0).add(0.0, 2.0, 2.0, 16.0, 4.0, 14.0).forHorizontal(Direction.WEST);
    public static final VoxelShaper STREAMLINED_STACK = CRShapes.shape(1.0, 0.0, 3.0, 15.0, 2.0, 13.0).forHorizontal(Direction.EAST);
    public static final VoxelShaper DIESEL_STACK = CRShapes.shape(0.0, 0.0, 0.0, 16.0, 4.0, 16.0).forDirectional(Direction.UP);
    public static final VoxelShape BLOCK = Shapes.m_83144_();
    public static final VoxelShape BOTTOM_SLAB = CRShapes.shape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0).build();
    public static final VoxelShape TOP_SLAB = CRShapes.shape(0.0, 8.0, 0.0, 16.0, 16.0, 16.0).build();
    public static final VoxelShape HANDCAR = CRShapes.shape(AllShapes.SEAT_COLLISION).add(-16.0, 0.0, 0.0, 16.0, 4.0, 16.0).build();

    private static VoxelShape narrowAscending() {
        VoxelShape shape = Block.m_49796_((double)-7.0, (double)0.0, (double)0.0, (double)23.0, (double)4.0, (double)4.0);
        VoxelShape[] shapes = new VoxelShape[6];
        for (int i = 0; i < 6; ++i) {
            int off = (i + 1) * 2;
            shapes[i] = Block.m_49796_((double)-7.0, (double)off, (double)off, (double)23.0, (double)(4 + off), (double)(4 + off));
        }
        return Shapes.m_83124_((VoxelShape)shape, (VoxelShape[])shapes);
    }

    public static VoxelShape narrowDiagonal() {
        int off;
        VoxelShape shape = Block.m_49796_((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)4.0, (double)16.0);
        VoxelShape[] shapes = new VoxelShape[6];
        for (int i = 0; i < 3; ++i) {
            off = (i + 1) * 2;
            shapes[i * 2] = Block.m_49796_((double)off, (double)0.0, (double)off, (double)(16 + off), (double)4.0, (double)(16 + off));
            shapes[i * 2 + 1] = Block.m_49796_((double)(-off), (double)0.0, (double)(-off), (double)(16 - off), (double)4.0, (double)(16 - off));
        }
        shape = Shapes.m_83124_((VoxelShape)shape, (VoxelShape[])shapes);
        off = 16;
        shape = Shapes.m_83113_((VoxelShape)shape, (VoxelShape)Block.m_49796_((double)off, (double)0.0, (double)off, (double)(16 + off), (double)4.0, (double)(16 + off)), (BooleanOp)BooleanOp.f_82685_);
        shape = Shapes.m_83113_((VoxelShape)shape, (VoxelShape)Block.m_49796_((double)(-off), (double)0.0, (double)(-off), (double)(16 - off), (double)4.0, (double)(16 - off)), (BooleanOp)BooleanOp.f_82685_);
        off = 4;
        shape = Shapes.m_83110_((VoxelShape)shape, (VoxelShape)Block.m_49796_((double)off, (double)0.0, (double)off, (double)(16 + off), (double)4.0, (double)(16 + off)));
        shape = Shapes.m_83110_((VoxelShape)shape, (VoxelShape)Block.m_49796_((double)(-off), (double)0.0, (double)(-off), (double)(16 - off), (double)4.0, (double)(16 - off)));
        return shape.m_83296_();
    }

    public static VoxelShape boiler(double offset) {
        VoxelShape shape = Shapes.m_83040_();
        for (double i = 0.0; i < 10.0; i += 1.0) {
            shape = Shapes.m_83110_((VoxelShape)shape, (VoxelShape)Block.m_49796_((double)0.0, (double)(-8.0 + offset + i), (double)(1.0 - i), (double)16.0, (double)(24.0 + offset - i), (double)(15.0 + i)));
        }
        return shape.m_83296_();
    }

    private static AllShapes.Builder shape(VoxelShape shape) {
        return new AllShapes.Builder(shape);
    }

    public static AllShapes.Builder shape(double x1, double y1, double z1, double x2, double y2, double z2) {
        return CRShapes.shape(CRShapes.cuboid(x1, y1, z1, x2, y2, z2));
    }

    private static VoxelShape cuboid(double x1, double y1, double z1, double x2, double y2, double z2) {
        return Block.m_49796_((double)x1, (double)y1, (double)z1, (double)x2, (double)y2, (double)z2);
    }
}

