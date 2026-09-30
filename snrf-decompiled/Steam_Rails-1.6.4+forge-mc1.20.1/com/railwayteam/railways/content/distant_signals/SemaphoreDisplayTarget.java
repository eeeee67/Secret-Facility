/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.redstone.displayLink.DisplayLinkContext
 *  com.simibubi.create.content.redstone.displayLink.target.DisplayTarget
 *  com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats
 *  com.simibubi.create.content.trains.signal.SignalBlockEntity
 *  com.simibubi.create.content.trains.signal.SignalBlockEntity$SignalState
 *  com.simibubi.create.foundation.utility.Components
 *  com.simibubi.create.foundation.utility.Pair
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.world.level.block.entity.BlockEntity
 */
package com.railwayteam.railways.content.distant_signals;

import com.railwayteam.railways.content.distant_signals.IOverridableSignal;
import com.railwayteam.railways.content.distant_signals.SignalDisplaySource;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTarget;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import com.simibubi.create.content.trains.signal.SignalBlockEntity;
import com.simibubi.create.foundation.utility.Components;
import com.simibubi.create.foundation.utility.Pair;
import java.util.List;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.entity.BlockEntity;

public class SemaphoreDisplayTarget
extends DisplayTarget {
    public void acceptText(int line, List<MutableComponent> text, DisplayLinkContext context) {
        Pair<SignalBlockEntity.SignalState, Optional<SignalBlockEntity>> state = SignalDisplaySource.getSignalState(context, text.get(0));
        BlockEntity blockEntity = context.getTargetBlockEntity();
        if (blockEntity instanceof IOverridableSignal) {
            IOverridableSignal overridableSignal = (IOverridableSignal)blockEntity;
            overridableSignal.railways$refresh(((Optional)state.getSecond()).orElse(null), (SignalBlockEntity.SignalState)state.getFirst(), context.getSourceBlockEntity() instanceof SignalBlockEntity ? 43 : 103, line != 0);
        }
    }

    public DisplayTargetStats provideStats(DisplayLinkContext context) {
        return new DisplayTargetStats(2, 2, (DisplayTarget)this);
    }

    public Component getLineOptionText(int line) {
        return Components.translatable((String)("railways.display_target.semaphore." + (line != 0 ? "distant" : "normal")));
    }
}

