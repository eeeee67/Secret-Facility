/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.platform.GlStateManager
 *  com.mojang.blaze3d.systems.RenderSystem
 */
package com.lowdragmc.shimmer.client.rendertarget;

import com.lowdragmc.shimmer.core.IMainTarget;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;

public class MRTTarget
extends RenderTarget {
    public IMainTarget screenTarget;

    public MRTTarget(IMainTarget screenTarget) {
        super(false);
        this.screenTarget = screenTarget;
        this.f_83915_ = ((RenderTarget)screenTarget).f_83915_;
        this.f_83916_ = ((RenderTarget)screenTarget).f_83916_;
        this.f_83917_ = this.f_83915_;
        this.f_83918_ = this.f_83916_;
    }

    public int m_83975_() {
        return this.screenTarget.getColorBloomTextureId();
    }

    public void m_83941_(int pWidth, int pHeight, boolean pClearError) {
        this.f_83917_ = pWidth;
        this.f_83918_ = pHeight;
        this.f_83915_ = pWidth;
        this.f_83916_ = pHeight;
    }

    public void m_83956_() {
        RenderSystem.assertOnRenderThread();
        GlStateManager._bindTexture((int)this.m_83975_());
    }

    public void m_83947_(boolean pSetViewport) {
    }
}

