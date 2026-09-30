/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.behaviour.MovementContext
 *  com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlock
 *  com.simibubi.create.content.decoration.slidingDoor.SlidingDoorMovementBehaviour
 *  net.minecraft.world.level.block.state.properties.DoubleBlockHalf
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.extended_sliding_doors.SlidingDoorMode;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlock;
import com.simibubi.create.content.decoration.slidingDoor.SlidingDoorMovementBehaviour;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Property;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={SlidingDoorMovementBehaviour.class}, remap=false)
public class MixinSlidingDoorMovementBehaviour {
    private SlidingDoorMode mode(MovementContext context) {
        return SlidingDoorMode.fromNbt(context.blockEntityData);
    }

    @Inject(method={"shouldUpdate"}, at={@At(value="HEAD")}, cancellable=true)
    private void cancelUpdateForManual(MovementContext context, boolean shouldOpen, CallbackInfoReturnable<Boolean> cir) {
        if (context.state != null && context.state.m_61138_((Property)SlidingDoorBlock.f_52730_) && context.state.m_61143_((Property)SlidingDoorBlock.f_52730_) == DoubleBlockHalf.UPPER) {
            cir.setReturnValue((Object)false);
            return;
        }
        if (!this.mode(context).canOpenSpecially()) {
            cir.setReturnValue((Object)false);
        }
    }
}

