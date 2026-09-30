/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.jellysquid.mods.sodium.client.render.chunk.RenderSection
 *  org.spongepowered.asm.mixin.Mixin
 */
package com.lowdragmc.shimmer.forge.core.mixins.rubidium;

import com.lowdragmc.shimmer.client.light.ColorPointLight;
import com.lowdragmc.shimmer.core.IRenderChunk;
import java.util.Collections;
import java.util.List;
import me.jellysquid.mods.sodium.client.render.chunk.RenderSection;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value={RenderSection.class})
public abstract class RenderSectionMixin
implements IRenderChunk {
    List<ColorPointLight> shimmerLights = Collections.emptyList();

    @Override
    public List<ColorPointLight> getShimmerLights() {
        return this.shimmerLights;
    }

    @Override
    public void setShimmerLights(List<ColorPointLight> lights) {
        this.shimmerLights = lights;
    }
}

