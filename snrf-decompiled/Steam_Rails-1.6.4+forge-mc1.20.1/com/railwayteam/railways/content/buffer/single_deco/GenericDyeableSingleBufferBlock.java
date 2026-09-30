/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.utility.VoxelShaper
 *  com.tterrag.registrate.util.nullness.NonNullFunction
 *  javax.annotation.ParametersAreNonnullByDefault
 *  net.minecraft.MethodsReturnNonnullByDefault
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.shapes.CollisionContext
 */
package com.railwayteam.railways.content.buffer.single_deco;

import com.railwayteam.railways.content.buffer.single_deco.AbstractDyeableSingleBufferBlock;
import com.simibubi.create.foundation.utility.VoxelShaper;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class GenericDyeableSingleBufferBlock
extends AbstractDyeableSingleBufferBlock {
    protected final VoxelShaper shaper;

    public GenericDyeableSingleBufferBlock(BlockBehaviour.Properties properties, VoxelShaper shaper) {
        super(properties);
        this.shaper = shaper;
    }

    public static NonNullFunction<BlockBehaviour.Properties, GenericDyeableSingleBufferBlock> createFactory(VoxelShaper shaper) {
        return properties -> new GenericDyeableSingleBufferBlock((BlockBehaviour.Properties)properties, shaper);
    }

    @Override
    protected BlockState cycleStyle(BlockState originalState, Direction targetedFace) {
        return originalState;
    }

    @Override
    protected VoxelShaper getShaper(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.shaper;
    }
}

