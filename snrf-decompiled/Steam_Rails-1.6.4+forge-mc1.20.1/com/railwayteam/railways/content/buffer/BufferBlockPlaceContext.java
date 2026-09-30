/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.buffer;

import com.railwayteam.railways.content.buffer.TrackBufferBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class BufferBlockPlaceContext
extends BlockPlaceContext {
    public final Direction facing;
    @Nullable
    public final TrackBufferBlock<?> overrideBlock;

    private BufferBlockPlaceContext(Level level, @Nullable Player player, InteractionHand interactionHand, ItemStack itemStack, BlockHitResult blockHitResult, Direction facing, @Nullable TrackBufferBlock<?> overrideBlock) {
        super(level, player, interactionHand, itemStack, blockHitResult);
        this.facing = facing;
        this.overrideBlock = overrideBlock;
    }

    public static BufferBlockPlaceContext at(BlockPlaceContext context, BlockPos pos, Direction direction, Direction facing, @Nullable TrackBufferBlock<?> overrideBlock) {
        return new BufferBlockPlaceContext(context.m_43725_(), context.m_43723_(), context.m_43724_(), context.m_43722_(), new BlockHitResult(new Vec3((double)pos.m_123341_() + 0.5 + (double)direction.m_122429_() * 0.5, (double)pos.m_123342_() + 0.5 + (double)direction.m_122430_() * 0.5, (double)pos.m_123343_() + 0.5 + (double)direction.m_122431_() * 0.5), direction, pos, false), facing, overrideBlock);
    }
}

