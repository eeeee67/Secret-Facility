/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllItems
 *  com.simibubi.create.content.trains.track.TrackPropagator
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.SlabBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.custom_tracks;

import com.railwayteam.railways.mixin_interfaces.IHasTrackCasing;
import com.railwayteam.railways.registry.CRTags;
import com.railwayteam.railways.util.AdventureUtils;
import com.railwayteam.railways.util.EntityUtils;
import com.simibubi.create.AllItems;
import com.simibubi.create.content.trains.track.TrackPropagator;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class CustomTrackBlock {
    @Nullable
    public static InteractionResult casingUse(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        SlabBlock currentCasing;
        SlabBlock slabBlock;
        BlockItem blockItem;
        if (AdventureUtils.isAdventure(player)) {
            return InteractionResult.FAIL;
        }
        ItemStack handStack = player.m_21120_(hand);
        if (AllItems.BRASS_HAND.isIn(handStack)) {
            TrackPropagator.onRailAdded((LevelAccessor)world, (BlockPos)pos, (BlockState)state);
            return InteractionResult.SUCCESS;
        }
        Item item = handStack.m_41720_();
        if (item instanceof BlockItem && (item = (blockItem = (BlockItem)item).m_40614_()) instanceof SlabBlock && !CRTags.AllBlockTags.TRACK_CASING_BLACKLIST.matches((Block)(slabBlock = (SlabBlock)item))) {
            if (world.f_46443_) {
                return InteractionResult.SUCCESS;
            }
            currentCasing = IHasTrackCasing.getTrackCasing(world, pos);
            if (currentCasing == slabBlock) {
                return IHasTrackCasing.setAlternateModel(world, pos, !IHasTrackCasing.isAlternate(world, pos)) ? InteractionResult.SUCCESS : InteractionResult.FAIL;
            }
            if (!player.m_7500_()) {
                handStack.m_41774_(1);
                player.m_21008_(hand, handStack);
                if (currentCasing != null) {
                    ItemStack casingStack = new ItemStack((ItemLike)currentCasing);
                    EntityUtils.givePlayerItem(player, casingStack);
                }
            }
            IHasTrackCasing.setTrackCasing(world, pos, slabBlock);
            return InteractionResult.SUCCESS;
        }
        if (handStack.m_41619_() && (currentCasing = IHasTrackCasing.getTrackCasing(world, pos)) != null) {
            if (world.f_46443_) {
                return InteractionResult.SUCCESS;
            }
            handStack = new ItemStack((ItemLike)currentCasing);
            IHasTrackCasing.setTrackCasing(world, pos, null);
            if (!player.m_7500_()) {
                EntityUtils.givePlayerItem(player, handStack);
            }
            return InteractionResult.SUCCESS;
        }
        return null;
    }
}

