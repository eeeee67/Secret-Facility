/*
 * Decompiled with CFR 0.152.
 */
package com.lowdragmc.shimmer.config;

import com.lowdragmc.shimmer.config.Check;
import com.lowdragmc.shimmer.config.ShimmerConfig;

public abstract class KeyShared
implements Check {
    ShimmerConfig shimmerConfig;

    @Override
    public String getConfigSource() {
        return this.shimmerConfig.configSource;
    }
}

