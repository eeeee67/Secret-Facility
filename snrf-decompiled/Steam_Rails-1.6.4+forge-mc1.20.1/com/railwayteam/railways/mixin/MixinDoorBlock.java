/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.DoorBlock
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.extended_sliding_doors.SlidingDoorMode;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={DoorBlock.class})
public class MixinDoorBlock {
    @Inject(method={"isWoodenDoor(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Z"}, at={@At(value="RETURN")}, cancellable=true)
    private static void doNotOpenSpecialDoors(Level level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        SlidingDoorMode.IHasDoorMode doorMode;
        BlockEntity blockEntity;
        if (((Boolean)cir.getReturnValue()).booleanValue() && (blockEntity = level.m_7702_(pos)) instanceof SlidingDoorMode.IHasDoorMode && (doorMode = (SlidingDoorMode.IHasDoorMode)blockEntity).railways$getSlidingDoorMode() == SlidingDoorMode.SPECIAL) {
            cir.setReturnValue((Object)false);
        }
    }
}

