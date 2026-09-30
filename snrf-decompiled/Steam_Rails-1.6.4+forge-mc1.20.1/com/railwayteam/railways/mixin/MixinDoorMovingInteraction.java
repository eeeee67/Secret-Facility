/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.Contraption
 *  com.simibubi.create.content.contraptions.behaviour.DoorMovingInteraction
 *  com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlock
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.DoubleBlockHalf
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate$StructureBlockInfo
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.extended_sliding_doors.SlidingDoorMode;
import com.simibubi.create.content.contraptions.Contraption;
import com.simibubi.create.content.contraptions.behaviour.DoorMovingInteraction;
import com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={DoorMovingInteraction.class}, remap=false)
public class MixinDoorMovingInteraction {
    @Inject(method={"handle"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/block/state/BlockState;getBlock()Lnet/minecraft/world/level/block/Block;", ordinal=1, remap=true)}, cancellable=true)
    private void railways$lockSpecial(Player player, Contraption contraption, BlockPos pos, BlockState currentState, CallbackInfoReturnable<BlockState> cir) {
        if (player == null) {
            return;
        }
        if (!(currentState.m_60734_() instanceof SlidingDoorBlock)) {
            return;
        }
        boolean lower = currentState.m_61143_((Property)SlidingDoorBlock.f_52730_) == DoubleBlockHalf.LOWER;
        StructureTemplate.StructureBlockInfo info = (StructureTemplate.StructureBlockInfo)contraption.getBlocks().get(lower ? pos : pos.m_7495_());
        if (info != null && !SlidingDoorMode.fromNbt(info.f_74677_()).canOpenManually() && !player.m_6144_()) {
            cir.setReturnValue((Object)currentState);
        }
    }
}

