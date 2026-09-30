/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.chunk.ChunkRenderDispatcher$RenderChunk
 *  org.spongepowered.asm.mixin.Mixin
 */
package com.lowdragmc.shimmer.core.mixins;

import com.lowdragmc.shimmer.client.light.ColorPointLight;
import com.lowdragmc.shimmer.core.IRenderChunk;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value={ChunkRenderDispatcher.RenderChunk.class})
public abstract class RenderChunkMixin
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

