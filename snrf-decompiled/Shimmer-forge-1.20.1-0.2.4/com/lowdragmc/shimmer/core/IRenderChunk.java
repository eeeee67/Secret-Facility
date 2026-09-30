/*
 * Decompiled with CFR 0.152.
 */
package com.lowdragmc.shimmer.core;

import com.lowdragmc.shimmer.client.light.ColorPointLight;
import java.util.List;

public interface IRenderChunk {
    public List<ColorPointLight> getShimmerLights();

    public void setShimmerLights(List<ColorPointLight> var1);
}

