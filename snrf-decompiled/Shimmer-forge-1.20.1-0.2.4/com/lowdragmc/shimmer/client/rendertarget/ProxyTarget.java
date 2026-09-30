/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  org.jetbrains.annotations.NotNull
 */
package com.lowdragmc.shimmer.client.rendertarget;

import com.mojang.blaze3d.pipeline.RenderTarget;
import org.jetbrains.annotations.NotNull;

public class ProxyTarget
extends RenderTarget {
    public RenderTarget parent;

    public ProxyTarget(boolean useDepth) {
        super(useDepth);
    }

    public ProxyTarget(RenderTarget parent) {
        super(parent.f_83919_);
        this.setParent(parent);
    }

    public void setParent(RenderTarget parent) {
        this.parent = parent;
        this.f_83915_ = parent.f_83915_;
        this.f_83916_ = parent.f_83916_;
        this.f_83922_ = parent.f_83922_;
        this.f_83917_ = parent.f_83917_;
        this.f_83918_ = parent.f_83918_;
        this.f_83920_ = parent.f_83920_;
    }

    public void m_83941_(int pWidth, int pHeight, boolean pClearError) {
        this.f_83917_ = pWidth;
        this.f_83918_ = pHeight;
        this.f_83915_ = pWidth;
        this.f_83916_ = pHeight;
    }

    public void m_83930_() {
        this.parent.m_83930_();
    }

    public void m_83945_(@NotNull RenderTarget pOtherTarget) {
        this.parent.m_83945_(pOtherTarget);
    }

    public void m_83950_(int pWidth, int pHeight, boolean pClearError) {
        this.parent.m_83950_(pWidth, pHeight, pClearError);
    }

    public void m_83936_(int pFilterMode) {
        this.parent.m_83936_(pFilterMode);
    }

    public void m_83949_() {
        this.parent.m_83949_();
    }

    public void m_83956_() {
        this.parent.m_83956_();
    }

    public void m_83963_() {
        this.parent.m_83963_();
    }

    public void m_83947_(boolean pSetViewport) {
        this.parent.m_83947_(pSetViewport);
    }

    public void m_83970_() {
        this.parent.m_83970_();
    }

    public void m_83931_(float pRed, float pGreen, float pBlue, float pAlpha) {
        this.parent.m_83931_(pRed, pGreen, pBlue, pAlpha);
    }

    public void m_83938_(int pWidth, int pHeight) {
        this.parent.m_83938_(pWidth, pHeight);
    }

    public void m_83957_(int pWidth, int pHeight, boolean pDisableBlend) {
        this.parent.m_83957_(pWidth, pHeight, pDisableBlend);
    }

    public void m_83954_(boolean pClearError) {
        this.parent.m_83954_(pClearError);
    }

    public int m_83975_() {
        return this.parent.m_83975_();
    }

    public int m_83980_() {
        return this.parent.m_83980_();
    }
}

