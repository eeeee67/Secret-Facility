/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.particle.TextureSheetParticle
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.railwayteam.railways.content.smokestack.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public abstract class CustomAnimatedTextureSheetParticle
extends TextureSheetParticle {
    protected CustomAnimatedTextureSheetParticle(ClientLevel clientLevel, double d, double e, double f) {
        super(clientLevel, d, e, f);
    }

    protected CustomAnimatedTextureSheetParticle(ClientLevel clientLevel, double d, double e, double f, double g, double h, double i) {
        super(clientLevel, d, e, f, g, h, i);
    }

    protected abstract double getAnimationProgress();

    protected int frameWidthFactor() {
        return 1;
    }

    protected int frameHeightFactor() {
        return 1;
    }

    protected float m_5951_() {
        int frames = this.f_108321_.m_245424_().m_245330_() * this.frameWidthFactor() / (this.f_108321_.m_245424_().m_246492_() * this.frameHeightFactor());
        int frameNumber = (int)((double)frames * this.getAnimationProgress());
        return this.f_108321_.m_118393_(16.0 * ((double)frameNumber / (double)frames));
    }

    protected float m_5950_() {
        int frames = this.f_108321_.m_245424_().m_245330_() * this.frameWidthFactor() / (this.f_108321_.m_245424_().m_246492_() * this.frameHeightFactor());
        int frameNumber = (int)((double)frames * this.getAnimationProgress());
        return this.f_108321_.m_118393_(16.0 * ((double)frameNumber + 1.0) / (double)frames);
    }
}

