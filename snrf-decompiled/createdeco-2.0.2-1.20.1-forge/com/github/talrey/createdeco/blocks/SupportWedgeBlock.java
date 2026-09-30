/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.equipment.wrench.IWrenchable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.LevelReader
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.HorizontalDirectionalBlock
 *  net.minecraft.world.level.block.Mirror
 *  net.minecraft.world.level.block.Rotation
 *  net.minecraft.world.level.block.SimpleWaterloggedBlock
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition$Builder
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 *  net.minecraft.world.level.block.state.properties.BooleanProperty
 *  net.minecraft.world.level.block.state.properties.DirectionProperty
 *  net.minecraft.world.level.block.state.properties.IntegerProperty
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.level.material.Fluids
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.Shapes
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.jetbrains.annotations.Nullable
 */
package com.github.talrey.createdeco.blocks;

import com.simibubi.create.content.equipment.wrench.IWrenchable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class SupportWedgeBlock
extends Block
implements IWrenchable,
SimpleWaterloggedBlock {
    public static final DirectionProperty FACING;
    public static final IntegerProperty ORIENTATION;
    public static final BooleanProperty WATERLOGGED;
    protected static final VoxelShape NORTH_1_AABB;
    protected static final VoxelShape SOUTH_1_AABB;
    protected static final VoxelShape EAST_1_AABB;
    protected static final VoxelShape WEST_1_AABB;
    protected static final VoxelShape NORTH_2_AABB;
    protected static final VoxelShape SOUTH_2_AABB;
    protected static final VoxelShape EAST_2_AABB;
    protected static final VoxelShape WEST_2_AABB;
    protected static final VoxelShape NORTH_3_AABB;
    protected static final VoxelShape SOUTH_3_AABB;
    protected static final VoxelShape EAST_3_AABB;
    protected static final VoxelShape WEST_3_AABB;
    protected static final VoxelShape NORTH_4_AABB;
    protected static final VoxelShape SOUTH_4_AABB;
    protected static final VoxelShape EAST_4_AABB;
    protected static final VoxelShape WEST_4_AABB;

    public SupportWedgeBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.m_49959_((BlockState)((BlockState)((BlockState)((BlockState)this.f_49792_.m_61090_()).m_61124_((Property)FACING, (Comparable)Direction.NORTH)).m_61124_((Property)ORIENTATION, (Comparable)Integer.valueOf(1))).m_61124_((Property)WATERLOGGED, (Comparable)Boolean.valueOf(false)));
    }

    protected void m_7926_(StateDefinition.Builder<Block, BlockState> builder) {
        builder.m_61104_(new Property[]{WATERLOGGED, FACING, ORIENTATION});
    }

    public VoxelShape m_5940_(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (state.m_61143_((Property)FACING) == Direction.NORTH) {
            return switch ((Integer)state.m_61143_((Property)ORIENTATION)) {
                default -> NORTH_1_AABB;
                case 2 -> NORTH_2_AABB;
                case 3 -> NORTH_3_AABB;
                case 4 -> NORTH_4_AABB;
            };
        }
        if (state.m_61143_((Property)FACING) == Direction.SOUTH) {
            return switch ((Integer)state.m_61143_((Property)ORIENTATION)) {
                default -> SOUTH_1_AABB;
                case 2 -> SOUTH_2_AABB;
                case 3 -> SOUTH_3_AABB;
                case 4 -> SOUTH_4_AABB;
            };
        }
        if (state.m_61143_((Property)FACING) == Direction.EAST) {
            return switch ((Integer)state.m_61143_((Property)ORIENTATION)) {
                default -> EAST_1_AABB;
                case 2 -> EAST_2_AABB;
                case 3 -> EAST_3_AABB;
                case 4 -> EAST_4_AABB;
            };
        }
        if (state.m_61143_((Property)FACING) == Direction.WEST) {
            return switch ((Integer)state.m_61143_((Property)ORIENTATION)) {
                default -> WEST_1_AABB;
                case 2 -> WEST_2_AABB;
                case 3 -> WEST_3_AABB;
                case 4 -> WEST_4_AABB;
            };
        }
        return NORTH_1_AABB;
    }

    public BlockState m_6843_(BlockState state, Rotation rotation) {
        return (BlockState)state.m_61124_((Property)FACING, (Comparable)rotation.m_55954_((Direction)state.m_61143_((Property)FACING)));
    }

    public BlockState m_6943_(BlockState state, Mirror mirror) {
        return state.m_60717_(mirror.m_54846_((Direction)state.m_61143_((Property)FACING)));
    }

    @Nullable
    public BlockState m_5573_(BlockPlaceContext context) {
        Direction[] var6;
        BlockState blockState;
        if (!context.m_7058_() && (blockState = context.m_43725_().m_8055_(context.m_8083_().m_121945_(context.m_43719_().m_122424_()))).m_60713_((Block)this) && blockState.m_61143_((Property)FACING) == context.m_43719_()) {
            return null;
        }
        blockState = this.m_49966_();
        Level levelReader = context.m_43725_();
        BlockPos blockPos = context.m_8083_();
        FluidState fluidState = context.m_43725_().m_6425_(context.m_8083_());
        for (Direction direction : var6 = context.m_6232_()) {
            boolean topleft;
            boolean bottomleft;
            if (!direction.m_122434_().m_122479_()) continue;
            int location = 1;
            double xPos = context.m_43720_().f_82479_ - (double)blockPos.m_123341_() - 0.5;
            double yPos = context.m_43720_().f_82480_ - (double)blockPos.m_123342_() - 0.5;
            double zPos = context.m_43720_().f_82481_ - (double)blockPos.m_123343_() - 0.5;
            if (context.m_43719_() == Direction.NORTH || context.m_43719_() == Direction.SOUTH) {
                bottomleft = xPos < -yPos;
                boolean bl = topleft = xPos < yPos;
                if (!bottomleft && topleft) {
                    location = 1;
                }
                if (!bottomleft && !topleft) {
                    location = 2;
                }
                if (bottomleft && !topleft) {
                    location = 3;
                }
                if (bottomleft && topleft) {
                    location = 4;
                }
            }
            if (context.m_43719_() == Direction.EAST || context.m_43719_() == Direction.WEST) {
                bottomleft = zPos < -yPos;
                boolean bl = topleft = zPos < yPos;
                if (!bottomleft && topleft) {
                    location = 1;
                }
                if (!bottomleft && !topleft) {
                    location = 2;
                }
                if (bottomleft && !topleft) {
                    location = 3;
                }
                if (bottomleft && topleft) {
                    location = 4;
                }
            }
            if (context.m_43719_() == Direction.UP) {
                location = 3;
            }
            if (!(blockState = (BlockState)((BlockState)blockState.m_61124_((Property)FACING, (Comparable)direction.m_122424_())).m_61124_((Property)ORIENTATION, (Comparable)Integer.valueOf(location))).m_60710_((LevelReader)levelReader, blockPos)) continue;
            return (BlockState)blockState.m_61124_((Property)WATERLOGGED, (Comparable)Boolean.valueOf(fluidState.m_76152_() == Fluids.f_76193_));
        }
        return null;
    }

    public BlockState m_7417_(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos currentPos, BlockPos neighborPos) {
        if (((Boolean)state.m_61143_((Property)WATERLOGGED)).booleanValue()) {
            level.m_186469_(currentPos, (Fluid)Fluids.f_76193_, Fluids.f_76193_.m_6718_((LevelReader)level));
        }
        return super.m_7417_(state, direction, neighborState, level, currentPos, neighborPos);
    }

    public FluidState m_5888_(BlockState state) {
        return (Boolean)state.m_61143_((Property)WATERLOGGED) != false ? Fluids.f_76193_.m_76068_(false) : super.m_5888_(state);
    }

    static {
        ORIENTATION = IntegerProperty.m_61631_((String)"orientation", (int)1, (int)4);
        FACING = HorizontalDirectionalBlock.f_54117_;
        WATERLOGGED = BlockStateProperties.f_61362_;
        NORTH_1_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)5.0, (double)8.0, (double)14.0, (double)11.0, (double)14.0, (double)16.0), (VoxelShape)Block.m_49796_((double)5.0, (double)14.0, (double)8.0, (double)11.0, (double)16.0, (double)16.0));
        NORTH_2_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)8.0, (double)5.0, (double)14.0, (double)14.0, (double)11.0, (double)16.0), (VoxelShape)Block.m_49796_((double)14.0, (double)5.0, (double)8.0, (double)16.0, (double)11.0, (double)16.0));
        NORTH_3_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)5.0, (double)2.0, (double)14.0, (double)11.0, (double)8.0, (double)16.0), (VoxelShape)Block.m_49796_((double)5.0, (double)0.0, (double)8.0, (double)11.0, (double)2.0, (double)16.0));
        NORTH_4_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)2.0, (double)5.0, (double)14.0, (double)8.0, (double)11.0, (double)16.0), (VoxelShape)Block.m_49796_((double)0.0, (double)5.0, (double)8.0, (double)2.0, (double)11.0, (double)16.0));
        SOUTH_1_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)5.0, (double)8.0, (double)0.0, (double)11.0, (double)14.0, (double)2.0), (VoxelShape)Block.m_49796_((double)5.0, (double)14.0, (double)0.0, (double)11.0, (double)16.0, (double)8.0));
        SOUTH_2_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)8.0, (double)5.0, (double)0.0, (double)14.0, (double)11.0, (double)2.0), (VoxelShape)Block.m_49796_((double)14.0, (double)5.0, (double)0.0, (double)16.0, (double)11.0, (double)8.0));
        SOUTH_3_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)5.0, (double)2.0, (double)0.0, (double)11.0, (double)8.0, (double)2.0), (VoxelShape)Block.m_49796_((double)5.0, (double)0.0, (double)0.0, (double)11.0, (double)2.0, (double)8.0));
        SOUTH_4_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)2.0, (double)5.0, (double)0.0, (double)8.0, (double)11.0, (double)2.0), (VoxelShape)Block.m_49796_((double)0.0, (double)5.0, (double)0.0, (double)2.0, (double)11.0, (double)8.0));
        EAST_1_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)0.0, (double)8.0, (double)5.0, (double)2.0, (double)14.0, (double)11.0), (VoxelShape)Block.m_49796_((double)0.0, (double)14.0, (double)5.0, (double)8.0, (double)16.0, (double)11.0));
        EAST_2_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)0.0, (double)5.0, (double)8.0, (double)2.0, (double)11.0, (double)14.0), (VoxelShape)Block.m_49796_((double)0.0, (double)5.0, (double)14.0, (double)8.0, (double)11.0, (double)16.0));
        EAST_3_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)0.0, (double)2.0, (double)5.0, (double)2.0, (double)8.0, (double)11.0), (VoxelShape)Block.m_49796_((double)0.0, (double)0.0, (double)5.0, (double)8.0, (double)2.0, (double)11.0));
        EAST_4_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)0.0, (double)5.0, (double)2.0, (double)2.0, (double)11.0, (double)8.0), (VoxelShape)Block.m_49796_((double)0.0, (double)5.0, (double)0.0, (double)8.0, (double)11.0, (double)2.0));
        WEST_1_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)14.0, (double)8.0, (double)5.0, (double)16.0, (double)14.0, (double)11.0), (VoxelShape)Block.m_49796_((double)8.0, (double)14.0, (double)5.0, (double)16.0, (double)16.0, (double)11.0));
        WEST_2_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)14.0, (double)5.0, (double)8.0, (double)16.0, (double)11.0, (double)14.0), (VoxelShape)Block.m_49796_((double)8.0, (double)5.0, (double)14.0, (double)16.0, (double)11.0, (double)16.0));
        WEST_3_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)14.0, (double)2.0, (double)5.0, (double)16.0, (double)8.0, (double)11.0), (VoxelShape)Block.m_49796_((double)8.0, (double)0.0, (double)5.0, (double)16.0, (double)2.0, (double)11.0));
        WEST_4_AABB = Shapes.m_83110_((VoxelShape)Block.m_49796_((double)14.0, (double)5.0, (double)2.0, (double)16.0, (double)11.0, (double)8.0), (VoxelShape)Block.m_49796_((double)8.0, (double)5.0, (double)0.0, (double)16.0, (double)11.0, (double)2.0));
    }
}

