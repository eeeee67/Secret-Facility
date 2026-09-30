/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.graph.TrackEdge
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.mixin_interfaces.ISwitchDisabledEdge;
import com.railwayteam.railways.util.MixinVariables;
import com.simibubi.create.content.trains.graph.TrackEdge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={TrackEdge.class}, remap=false)
public class MixinTrackEdge {
    @Inject(method={"canTravelTo"}, at={@At(value="HEAD")}, cancellable=true)
    private void travelThroughSwitches(TrackEdge other, CallbackInfoReturnable<Boolean> cir) {
        if (MixinVariables.signalPropagatorCallDepth > 0) {
            return;
        }
        if (MixinVariables.temporarilySkipSwitches) {
            return;
        }
        TrackEdge relevantEdge = MixinVariables.trackEdgeTemporarilyFlipped ? (TrackEdge)this : other;
        MixinVariables.trackEdgeTemporarilyFlipped = false;
        if (MixinVariables.navigationCallDepth > 0 && ISwitchDisabledEdge.isAutomatic(relevantEdge)) {
            return;
        }
        if (MixinVariables.trackEdgeCarriageTravelling && ISwitchDisabledEdge.isAutomatic(relevantEdge) && ISwitchDisabledEdge.isDisabled(relevantEdge)) {
            return;
        }
        if (ISwitchDisabledEdge.isDisabled(relevantEdge)) {
            cir.setReturnValue((Object)false);
        }
    }
}

