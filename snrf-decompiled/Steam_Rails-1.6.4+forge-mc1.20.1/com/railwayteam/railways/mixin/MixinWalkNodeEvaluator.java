/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.pathfinder.BlockPathTypes
 *  net.minecraft.world.level.pathfinder.WalkNodeEvaluator
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.extended_sliding_doors.SlidingDoorMode;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={WalkNodeEvaluator.class})
public class MixinWalkNodeEvaluator {
    @Inject(method={"getBlockPathTypeRaw"}, at={@At(value="RETURN")}, cancellable=true)
    private static void doNotOpenSpecialDoors(BlockGetter level, BlockPos pos, CallbackInfoReturnable<BlockPathTypes> cir) {
        SlidingDoorMode.IHasDoorMode doorMode;
        BlockEntity blockEntity;
        if (cir.getReturnValue() == BlockPathTypes.DOOR_WOOD_CLOSED && (blockEntity = level.m_7702_(pos)) instanceof SlidingDoorMode.IHasDoorMode && (doorMode = (SlidingDoorMode.IHasDoorMode)blockEntity).railways$getSlidingDoorMode() == SlidingDoorMode.SPECIAL) {
            cir.setReturnValue((Object)BlockPathTypes.DOOR_IRON_CLOSED);
        }
    }
}

