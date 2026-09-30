/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlock
 *  com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlockEntity
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.DoorBlock
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.DoubleBlockHalf
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.BlockHitResult
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.extended_sliding_doors.SlidingDoorMode;
import com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlock;
import com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={SlidingDoorBlock.class}, remap=false)
public abstract class MixinSlidingDoorBlock {
    @Inject(method={"neighborChanged"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/block/state/BlockState;setValue(Lnet/minecraft/world/level/block/state/properties/Property;Ljava/lang/Comparable;)Ljava/lang/Object;", ordinal=0, remap=true)}, remap=true, locals=LocalCapture.CAPTURE_FAILSOFT, cancellable=true)
    private void railways$preventManualDoorRedstoneReaction(BlockState pState, Level pLevel, BlockPos pPos, Block pBlock, BlockPos pFromPos, boolean pIsMoving, CallbackInfo ci, boolean lower, boolean isPowered, SlidingDoorBlockEntity be) {
        if (be == null) {
            return;
        }
        if (!((SlidingDoorMode.IHasDoorMode)be).railways$getSlidingDoorMode().canOpenSpecially()) {
            ci.cancel();
        }
    }

    @Inject(method={"isDoorPowered"}, at={@At(value="RETURN")}, cancellable=true)
    private static void railways$invertPoweredState(Level pLevel, BlockPos pPos, BlockState pState, CallbackInfoReturnable<Boolean> cir) {
        BlockEntity be = pLevel.m_7702_(pState.m_61143_((Property)DoorBlock.f_52730_) == DoubleBlockHalf.LOWER ? pPos : pPos.m_7495_());
        if (be instanceof SlidingDoorBlockEntity && ((SlidingDoorMode.IHasDoorMode)be).railways$getSlidingDoorMode() == SlidingDoorMode.SPECIAL_INVERTED) {
            cir.setReturnValue((Object)(!cir.getReturnValueZ() ? 1 : 0));
        }
    }

    @Inject(method={"use"}, at={@At(value="HEAD")}, remap=true, cancellable=true)
    private void railways$preventSpecialDoorManualOpen(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit, CallbackInfoReturnable<InteractionResult> cir) {
        SlidingDoorMode.IHasDoorMode doorMode;
        boolean lower = pState.m_61143_((Property)SlidingDoorBlock.f_52730_) == DoubleBlockHalf.LOWER;
        BlockEntity be = pLevel.m_7702_(lower ? pPos : pPos.m_7495_());
        if (be instanceof SlidingDoorMode.IHasDoorMode && !(doorMode = (SlidingDoorMode.IHasDoorMode)be).railways$getSlidingDoorMode().canOpenManually()) {
            cir.setReturnValue((Object)InteractionResult.FAIL);
        }
    }

    @Inject(method={"setOpen"}, at={@At(value="HEAD")}, cancellable=true, remap=true)
    private void preventSpecialDoorEntityOpen(@Nullable Entity entity, Level level, BlockState state, BlockPos pos, boolean _open, CallbackInfo ci) {
        SlidingDoorMode.IHasDoorMode doorMode;
        boolean lower;
        BlockEntity be;
        if (entity != null && (be = level.m_7702_((lower = state.m_61143_((Property)SlidingDoorBlock.f_52730_) == DoubleBlockHalf.LOWER) ? pos : pos.m_7495_())) instanceof SlidingDoorMode.IHasDoorMode && !(doorMode = (SlidingDoorMode.IHasDoorMode)be).railways$getSlidingDoorMode().canOpenManually()) {
            ci.cancel();
        }
    }
}

