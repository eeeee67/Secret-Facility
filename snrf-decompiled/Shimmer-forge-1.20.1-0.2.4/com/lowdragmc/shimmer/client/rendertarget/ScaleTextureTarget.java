/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.systems.RenderSystem
 */
package com.lowdragmc.shimmer.client.rendertarget;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;

public class ScaleTextureTarget
extends RenderTarget {
    float scaleWidth;
    float scaleHeight;

    public ScaleTextureTarget(float scaleWidth, float scaleHeight, int pWidth, int pHeight, boolean pUseDepth, boolean pClearError) {
        super(pUseDepth);
        this.scaleWidth = scaleWidth;
        this.scaleHeight = scaleHeight;
        RenderSystem.assertOnRenderThreadOrInit();
        this.m_83941_(pWidth, pHeight, pClearError);
    }

    public void m_83941_(int pWidth, int pHeight, boolean pClearError) {
        super.m_83941_((int)((float)pWidth * this.scaleWidth), (int)((float)pHeight * this.scaleHeight), pClearError);
    }
}

