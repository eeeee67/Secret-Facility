/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.equipment.wrench.IWrenchable
 *  com.simibubi.create.foundation.block.ProperWaterloggedBlock
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.particles.DustParticleOptions
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition$Builder
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.joml.Vector3f
 */
package com.github.talrey.createdeco.blocks;

import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.ProperWaterloggedBlock;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3f;

public class CageLampBlock
extends Block
implements ProperWaterloggedBlock,
IWrenchable {
    public final DustParticleOptions particle;
    protected static final VoxelShape AABB_UP = Block.m_49796_((double)5.0, (double)0.0, (double)5.0, (double)11.0, (double)8.0, (double)11.0);
    protected static final VoxelShape AABB_DOWN = Block.m_49796_((double)5.0, (double)8.0, (double)5.0, (double)11.0, (double)16.0, (double)11.0);
    protected static final VoxelShape AABB_EAST = Block.m_49796_((double)0.0, (double)5.0, (double)5.0, (double)8.0, (double)11.0, (double)11.0);
    protected static final VoxelShape AABB_WEST = Block.m_49796_((double)8.0, (double)5.0, (double)5.0, (double)16.0, (double)11.0, (double)11.0);
    protected static final VoxelShape AABB_SOUTH = Block.m_49796_((double)5.0, (double)5.0, (double)0.0, (double)11.0, (double)11.0, (double)8.0);
    protected static final VoxelShape AABB_NORTH = Block.m_49796_((double)5.0, (double)5.0, (double)8.0, (double)11.0, (double)11.0, (double)16.0);

    public CageLampBlock(BlockBehaviour.Properties props, Vector3f color) {
        super(props);
        this.particle = new DustParticleOptions(color, 0.3f);
        this.m_49959_((BlockState)((BlockState)((BlockState)((BlockState)this.m_49966_().m_61124_((Property)BlockStateProperties.f_61443_, (Comparable)Boolean.valueOf(false))).m_61124_((Property)BlockStateProperties.f_61441_, (Comparable)Boolean.valueOf(false))).m_61124_((Property)BlockStateProperties.f_61372_, (Comparable)Direction.UP)).m_61124_((Property)WATERLOGGED, (Comparable)Boolean.valueOf(false)));
    }

    @Nullable
    public BlockState m_5573_(BlockPlaceContext ctx) {
        return this.withWater((BlockState)((BlockState)this.m_49966_().m_61124_((Property)BlockStateProperties.f_61372_, (Comparable)ctx.m_43719_())).m_61124_((Property)BlockStateProperties.f_61443_, (Comparable)Boolean.valueOf(ctx.m_43725_().m_276987_(ctx.m_8083_(), ctx.m_43719_()))), ctx);
    }

    public VoxelShape m_5940_(BlockState state, BlockGetter getter, BlockPos pos, CollisionContext ctx) {
        return switch ((Direction)state.m_61143_((Property)BlockStateProperties.f_61372_)) {
            default -> throw new IncompatibleClassChangeError();
            case Direction.UP -> AABB_UP;
            case Direction.DOWN -> AABB_DOWN;
            case Direction.EAST -> AABB_EAST;
            case Direction.WEST -> AABB_WEST;
            case Direction.SOUTH -> AABB_SOUTH;
            case Direction.NORTH -> AABB_NORTH;
        };
    }

    public BlockState m_7417_(BlockState pState, Direction pFacing, BlockState pFacingState, LevelAccessor pLevel, BlockPos pCurrentPos, BlockPos pFacingPos) {
        this.updateWater(pLevel, pState, pCurrentPos);
        return super.m_7417_(pState, pFacing, pFacingState, pLevel, pCurrentPos, pFacingPos);
    }

    public FluidState m_5888_(BlockState pState) {
        return this.fluidState(pState);
    }

    public static boolean shouldBeLit(BlockState state, Level level, BlockPos pos) {
        Direction attach = ((Direction)state.m_61143_((Property)BlockStateProperties.f_61372_)).m_122424_();
        return (Boolean)state.m_61143_((Property)BlockStateProperties.f_61441_) ^ level.m_276987_(pos.m_121945_(attach), attach);
    }

    public void m_6861_(BlockState state, Level level, BlockPos pos, Block neighbor, BlockPos neighborPos, boolean bool) {
        Direction face = (Direction)state.m_61143_((Property)BlockStateProperties.f_61372_);
        if (pos.m_121945_(face.m_122424_()).equals((Object)neighborPos)) {
            BlockState blockState = this.toggle(state, level, pos);
        }
    }

    public InteractionResult m_6227_(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        BlockState next = this.toggle((BlockState)state.m_61122_((Property)BlockStateProperties.f_61441_), level, pos);
        if (level.f_46443_) {
            return InteractionResult.SUCCESS;
        }
        float pitch = (Boolean)next.m_61143_((Property)BlockStateProperties.f_61441_) != false ? 0.6f : 0.5f;
        level.m_5594_((Player)null, pos, SoundEvents.f_11762_, SoundSource.BLOCKS, 0.3f, pitch);
        return InteractionResult.CONSUME;
    }

    private BlockState toggle(BlockState state, Level level, BlockPos pos) {
        if (level.f_46443_) {
            this.makeParticle(state, (LevelAccessor)level, pos);
        }
        BlockState next = (BlockState)state.m_61124_((Property)BlockStateProperties.f_61443_, (Comparable)Boolean.valueOf(CageLampBlock.shouldBeLit(state, level, pos)));
        level.m_7731_(pos, next, 3);
        return next;
    }

    private void makeParticle(BlockState state, LevelAccessor level, BlockPos pos) {
        Direction direction = (Direction)state.m_61143_((Property)BlockStateProperties.f_61372_);
        float x = (float)pos.m_123341_() + 0.5f + 0.1f * (float)direction.m_122429_();
        float y = (float)pos.m_123342_() + 0.5f + 0.1f * (float)direction.m_122430_();
        float z = (float)pos.m_123343_() + 0.5f + 0.1f * (float)direction.m_122431_();
        level.m_7106_((ParticleOptions)this.particle, (double)x, (double)y, (double)z, 0.0, 0.0, 0.0);
    }

    protected void m_7926_(StateDefinition.Builder<Block, BlockState> builder) {
        builder.m_61104_(new Property[]{BlockStateProperties.f_61443_, BlockStateProperties.f_61441_, BlockStateProperties.f_61372_, WATERLOGGED});
    }
}

