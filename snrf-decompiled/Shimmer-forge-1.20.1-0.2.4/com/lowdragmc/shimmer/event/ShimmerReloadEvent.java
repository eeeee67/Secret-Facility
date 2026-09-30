/*
 * Decompiled with CFR 0.152.
 */
package com.lowdragmc.shimmer.event;

import com.lowdragmc.shimmer.event.ShimmerEvent;

public class ShimmerReloadEvent
implements ShimmerEvent {
    private ReloadType reloadType;

    public ShimmerReloadEvent(ReloadType reloadType) {
        this.reloadType = reloadType;
    }

    public ReloadType getReloadType() {
        return this.reloadType;
    }

    public static enum ReloadType {
        COLORED_LIGHT,
        BLOOM;

    }
}

