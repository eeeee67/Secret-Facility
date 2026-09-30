/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.Tesselator
 *  net.minecraft.client.particle.ParticleRenderType
 *  net.minecraft.client.renderer.texture.TextureManager
 *  org.jetbrains.annotations.NotNull
 */
package com.lowdragmc.shimmer.client.postprocessing;

import com.lowdragmc.shimmer.client.postprocessing.PostProcessing;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.texture.TextureManager;
import org.jetbrains.annotations.NotNull;

public interface IPostParticleType
extends ParticleRenderType {
    public ParticleRenderType getParent();

    public PostProcessing getPost();

    default public void m_6505_(@NotNull BufferBuilder pBuilder, @NotNull TextureManager pTextureManager) {
        this.getParent().m_6505_(pBuilder, pTextureManager);
    }

    default public void m_6294_(@NotNull Tesselator pTesselator) {
        this.getParent().m_6294_(pTesselator);
    }
}

