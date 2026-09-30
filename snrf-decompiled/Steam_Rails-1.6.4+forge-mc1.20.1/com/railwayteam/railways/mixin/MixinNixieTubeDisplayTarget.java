/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.redstone.displayLink.DisplayLinkContext
 *  com.simibubi.create.content.redstone.displayLink.target.NixieTubeDisplayTarget
 *  com.simibubi.create.content.trains.signal.SignalBlockEntity
 *  com.simibubi.create.content.trains.signal.SignalBlockEntity$SignalState
 *  com.simibubi.create.foundation.utility.Pair
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.distant_signals.IOverridableSignal;
import com.railwayteam.railways.content.distant_signals.SignalDisplaySource;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.target.NixieTubeDisplayTarget;
import com.simibubi.create.content.trains.signal.SignalBlockEntity;
import com.simibubi.create.foundation.utility.Pair;
import java.util.Optional;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={NixieTubeDisplayTarget.class}, remap=false)
public class MixinNixieTubeDisplayTarget {
    @Inject(method={"acceptLine"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$handleSignalInput(MutableComponent text, DisplayLinkContext context, CallbackInfo ci) {
        if (SignalDisplaySource.hasSignalSource(context)) {
            ci.cancel();
            Pair<SignalBlockEntity.SignalState, Optional<SignalBlockEntity>> state = SignalDisplaySource.getSignalState(context, text);
            BlockEntity blockEntity = context.getTargetBlockEntity();
            if (blockEntity instanceof IOverridableSignal) {
                IOverridableSignal overridableSignal = (IOverridableSignal)blockEntity;
                overridableSignal.railways$refresh(((Optional)state.getSecond()).orElse(null), (SignalBlockEntity.SignalState)state.getFirst(), context.getSourceBlockEntity() instanceof SignalBlockEntity ? 43 : 103);
            }
        }
    }

    @Inject(method={"getWidth"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$overwriteWidth(DisplayLinkContext context, CallbackInfoReturnable<Integer> cir) {
        if (SignalDisplaySource.hasSignalSource(context)) {
            cir.setReturnValue((Object)2);
        }
    }
}

