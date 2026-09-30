/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.signal.SignalBlockEntity
 *  com.simibubi.create.content.trains.signal.SignalBlockEntity$SignalState
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.distant_signals;

import com.simibubi.create.content.trains.signal.SignalBlockEntity;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;

public interface IOverridableSignal {
    default public void railways$refresh(@Nullable SignalBlockEntity signalBE, SignalBlockEntity.SignalState state, int ticks) {
        this.railways$refresh(signalBE, state, ticks, false);
    }

    public void railways$refresh(@Nullable SignalBlockEntity var1, SignalBlockEntity.SignalState var2, int var3, boolean var4);

    public Optional<SignalBlockEntity.SignalState> railways$getOverriddenState();
}

