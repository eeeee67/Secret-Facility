/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.llamalad7.mixinextras.sugar.Share
 *  com.llamalad7.mixinextras.sugar.ref.LocalRef
 *  com.simibubi.create.content.trains.track.ITrackBlock
 *  com.simibubi.create.content.trains.track.TrackBlock
 *  com.simibubi.create.content.trains.track.TrackMaterial
 *  com.simibubi.create.content.trains.track.TrackPlacement
 *  com.simibubi.create.content.trains.track.TrackPlacement$PlacementInfo
 *  com.simibubi.create.content.trains.track.TrackShape
 *  com.simibubi.create.foundation.utility.Pair
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.railwayteam.railways.content.custom_tracks.generic_crossing.GenericCrossingBlock;
import com.railwayteam.railways.content.custom_tracks.generic_crossing.GenericCrossingBlockEntity;
import com.railwayteam.railways.content.custom_tracks.generic_crossing.TrackShapeLookup;
import com.railwayteam.railways.registry.CRBlocks;
import com.railwayteam.railways.registry.CRTrackMaterials;
import com.simibubi.create.content.trains.track.ITrackBlock;
import com.simibubi.create.content.trains.track.TrackBlock;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.content.trains.track.TrackPlacement;
import com.simibubi.create.content.trains.track.TrackShape;
import com.simibubi.create.foundation.utility.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={TrackPlacement.class})
public class MixinTrackPlacement {
    @ModifyExpressionValue(method={"tryConnect"}, at={@At(value="CONSTANT", args={"doubleValue=7"}), @At(value="CONSTANT", args={"doubleValue=3.25"})})
    private static double modifiedCurvesForGauges(double value, Level level, Player player, BlockPos pos2, BlockState state2, ItemStack stack) {
        if (TrackMaterial.fromItem((Item)stack.m_41720_()).trackType == CRTrackMaterials.CRTrackType.WIDE_GAUGE) {
            return value * 2.0;
        }
        if (TrackMaterial.fromItem((Item)stack.m_41720_()).trackType == CRTrackMaterials.CRTrackType.NARROW_GAUGE || TrackMaterial.fromItem((Item)stack.m_41720_()).trackType == CRTrackMaterials.CRTrackType.UNIVERSAL) {
            return value * 0.5;
        }
        return value;
    }

    @Inject(method={"placeTracks"}, at={@At(value="INVOKE", target="Lcom/simibubi/create/content/trains/track/ITrackBlock;overlay(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/world/level/block/state/BlockState;")})
    private static void placeGenericCrossing0(Level level, TrackPlacement.PlacementInfo info, BlockState state1, BlockState state2, BlockPos targetPos1, BlockPos targetPos2, boolean simulate, CallbackInfoReturnable<TrackPlacement.PlacementInfo> cir, @Share(value="oldToPlace") LocalRef<BlockState> oldToPlace, @Local(name={"toPlace"}) BlockState toPlace) {
        oldToPlace.set((Object)toPlace);
    }

    @Inject(method={"placeTracks"}, at={@At(value="INVOKE_ASSIGN", target="Lcom/simibubi/create/content/trains/track/ITrackBlock;overlay(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/world/level/block/state/BlockState;", shift=At.Shift.AFTER)})
    private static void placeGenericCrossing(Level level, TrackPlacement.PlacementInfo info, BlockState state1, BlockState state2, BlockPos targetPos1, BlockPos targetPos2, boolean simulate, CallbackInfoReturnable<TrackPlacement.PlacementInfo> cir, @Local(name={"stateAtPos"}) BlockState stateAtPos, @Local(name={"toPlace"}) LocalRef<BlockState> toPlace, @Share(value="oldToPlace") LocalRef<BlockState> oldToPlace, @Share(value="crossingData") LocalRef<@Nullable TrackShapeLookup.GenericCrossingData> crossingData) {
        Block block;
        crossingData.set(null);
        BlockState place = (BlockState)oldToPlace.get();
        if (stateAtPos == toPlace.get() && stateAtPos.m_61138_((Property)TrackBlock.SHAPE) && place.m_61138_((Property)TrackBlock.SHAPE) && (block = stateAtPos.m_60734_()) instanceof ITrackBlock) {
            ITrackBlock exisingTrack = (ITrackBlock)block;
            block = place.m_60734_();
            if (block instanceof ITrackBlock) {
                TrackShape overlayShape;
                ITrackBlock overlayTrack = (ITrackBlock)block;
                TrackShape existingShape = (TrackShape)stateAtPos.m_61143_((Property)TrackBlock.SHAPE);
                Pair<TrackShape, Boolean> merged = TrackShapeLookup.getMerged(existingShape, overlayShape = (TrackShape)place.m_61143_((Property)TrackBlock.SHAPE));
                if (merged != null) {
                    crossingData.set((Object)new TrackShapeLookup.GenericCrossingData(merged, exisingTrack.getMaterial(), overlayTrack.getMaterial()));
                    toPlace.set((Object)((BlockState)CRBlocks.GENERIC_CROSSING.getDefaultState().m_61124_(GenericCrossingBlock.SHAPE, (Comparable)((TrackShape)merged.getFirst()))));
                }
            }
        }
    }

    @Inject(method={"placeTracks"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/Level;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z", shift=At.Shift.AFTER)})
    private static void maybePlaceCrossing(Level level, TrackPlacement.PlacementInfo info, BlockState state1, BlockState state2, BlockPos targetPos1, BlockPos targetPos2, boolean simulate, CallbackInfoReturnable<TrackPlacement.PlacementInfo> cir, @Local(name={"offsetPos"}) BlockPos offsetPos, @Share(value="crossingData") LocalRef<@Nullable TrackShapeLookup.GenericCrossingData> crossingDataRef) {
        BlockEntity blockEntity;
        @Nullable TrackShapeLookup.GenericCrossingData crossingData = (TrackShapeLookup.GenericCrossingData)crossingDataRef.get();
        if (crossingData != null && (blockEntity = level.m_7702_(offsetPos)) instanceof GenericCrossingBlockEntity) {
            GenericCrossingBlockEntity genericCrossingBE = (GenericCrossingBlockEntity)blockEntity;
            genericCrossingBE.initFrom(crossingData);
        }
        crossingDataRef.set(null);
    }
}

