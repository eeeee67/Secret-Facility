/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.actors.roller.RollerBlockEntity
 *  com.simibubi.create.content.contraptions.actors.roller.RollerMovementBehaviour
 *  com.simibubi.create.content.trains.track.ITrackBlock
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.state.BlockState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.simibubi.create.content.contraptions.actors.roller.RollerBlockEntity;
import com.simibubi.create.content.contraptions.actors.roller.RollerMovementBehaviour;
import com.simibubi.create.content.trains.track.ITrackBlock;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={RollerBlockEntity.class}, remap=false)
public class MixinRollerBlockEntity {
    @Inject(method={"isValidMaterial"}, at={@At(value="HEAD")}, cancellable=true)
    private void makeTracksValid(ItemStack newFilter, CallbackInfoReturnable<Boolean> cir) {
        if (newFilter.m_41619_()) {
            return;
        }
        BlockState appliedState = RollerMovementBehaviour.getStateToPaveWith((ItemStack)newFilter);
        if (appliedState.m_60734_() instanceof ITrackBlock) {
            cir.setReturnValue((Object)true);
        }
    }
}

