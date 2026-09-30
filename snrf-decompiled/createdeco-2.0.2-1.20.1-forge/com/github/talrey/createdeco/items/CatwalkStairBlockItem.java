/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.placement.IPlacementHelper
 *  com.simibubi.create.foundation.placement.PlacementHelpers
 *  com.simibubi.create.foundation.placement.PlacementOffset
 *  net.minecraft.MethodsReturnNonnullByDefault
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package com.github.talrey.createdeco.items;

import com.github.talrey.createdeco.blocks.CatwalkBlock;
import com.github.talrey.createdeco.blocks.CatwalkStairBlock;
import com.simibubi.create.foundation.placement.IPlacementHelper;
import com.simibubi.create.foundation.placement.PlacementHelpers;
import com.simibubi.create.foundation.placement.PlacementOffset;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class CatwalkStairBlockItem
extends BlockItem {
    private final int placementHelperID = PlacementHelpers.register((IPlacementHelper)new CatwalkHelper());

    public CatwalkStairBlockItem(CatwalkStairBlock block, Item.Properties props) {
        super((Block)block, props);
    }

    public InteractionResult m_6225_(UseOnContext ctx) {
        BlockPos pos = ctx.m_8083_();
        Direction face = ctx.m_43719_();
        Level world = ctx.m_43725_();
        Player player = ctx.m_43723_();
        BlockState state = world.m_8055_(pos);
        IPlacementHelper helper = PlacementHelpers.get((int)this.placementHelperID);
        BlockHitResult ray = new BlockHitResult(ctx.m_43720_(), face, pos, true);
        if (helper.matchesState(state) && player != null && !player.m_6144_()) {
            return helper.getOffset(player, world, state, pos, ray).placeInWorld(world, (BlockItem)this, player, ctx.m_43724_(), ray);
        }
        return super.m_6225_(ctx);
    }

    @MethodsReturnNonnullByDefault
    public static class CatwalkHelper
    implements IPlacementHelper {
        public Predicate<ItemStack> getItemPredicate() {
            return CatwalkStairBlock::isCatwalkStair;
        }

        public Predicate<BlockState> getStatePredicate() {
            return state -> CatwalkStairBlock.isCatwalkStair(state.m_60734_());
        }

        public PlacementOffset getOffset(Player player, Level world, BlockState state, BlockPos pos, BlockHitResult ray) {
            List dirs = IPlacementHelper.orderedByDistanceExceptAxis((BlockPos)pos, (Vec3)ray.m_82450_(), (Direction.Axis)Direction.Axis.Y);
            for (Direction dir : dirs) {
                BlockPos newPos;
                Direction facing;
                if (state.m_61138_((Property)BlockStateProperties.f_61374_)) {
                    facing = (Direction)state.m_61143_((Property)BlockStateProperties.f_61374_);
                    if (dir.m_122424_() != facing) {
                        continue;
                    }
                } else {
                    facing = dir.m_122424_();
                }
                if (!CatwalkBlock.canPlaceCatwalk(world, newPos = pos.m_121945_(dir).m_7918_(0, 1, 0))) continue;
                return PlacementOffset.success((Vec3i)newPos, offsetState -> {
                    if (offsetState.m_61138_((Property)BlockStateProperties.f_61374_)) {
                        offsetState = (BlockState)offsetState.m_61124_((Property)BlockStateProperties.f_61374_, (Comparable)facing);
                    }
                    return offsetState;
                });
            }
            return PlacementOffset.fail();
        }
    }
}

