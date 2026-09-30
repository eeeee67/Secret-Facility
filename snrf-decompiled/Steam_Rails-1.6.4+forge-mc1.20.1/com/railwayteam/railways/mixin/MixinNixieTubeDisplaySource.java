/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.redstone.displayLink.DisplayLinkContext
 *  com.simibubi.create.content.redstone.displayLink.source.NixieTubeDisplaySource
 *  com.simibubi.create.content.redstone.displayLink.source.SingleLineDisplaySource
 *  com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats
 *  com.simibubi.create.content.trains.signal.SignalBlockEntity$SignalState
 *  com.simibubi.create.foundation.utility.Components
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.distant_signals.IOverridableSignal;
import com.railwayteam.railways.content.distant_signals.SemaphoreDisplayTarget;
import com.railwayteam.railways.content.distant_signals.SignalDisplaySource;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.NixieTubeDisplaySource;
import com.simibubi.create.content.redstone.displayLink.source.SingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import com.simibubi.create.content.trains.signal.SignalBlockEntity;
import com.simibubi.create.foundation.utility.Components;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={NixieTubeDisplaySource.class}, remap=false)
public abstract class MixinNixieTubeDisplaySource
extends SingleLineDisplaySource {
    @Inject(method={"allowsLabeling"}, at={@At(value="RETURN")}, cancellable=true)
    private void railways$allowLabeling(DisplayLinkContext context, CallbackInfoReturnable<Boolean> cir) {
        if (context.blockEntity().activeTarget instanceof SemaphoreDisplayTarget) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"provideLine"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$provideLine(DisplayLinkContext context, DisplayTargetStats stats, CallbackInfoReturnable<MutableComponent> cir) {
        Optional<SignalBlockEntity.SignalState> optionalState;
        BlockEntity blockEntity = context.getSourceBlockEntity();
        if (blockEntity instanceof IOverridableSignal) {
            IOverridableSignal signalBE = (IOverridableSignal)blockEntity;
            optionalState = signalBE.railways$getOverriddenState();
            if (!optionalState.isPresent()) {
                return;
            }
        } else {
            return;
        }
        SignalBlockEntity.SignalState state = optionalState.get();
        context.flapDisplayContext = null;
        if (SignalDisplaySource.isSignalTarget(context)) {
            cir.setReturnValue((Object)Components.literal((String)state.name()));
            return;
        }
        cir.setReturnValue((Object)Components.translatable((String)("railways.display_source.signal." + state.name().toLowerCase(Locale.ROOT))));
    }
}

