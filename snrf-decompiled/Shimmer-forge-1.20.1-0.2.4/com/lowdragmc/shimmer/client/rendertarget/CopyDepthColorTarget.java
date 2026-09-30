/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.platform.GlStateManager
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.Util
 *  net.minecraft.client.Minecraft
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.opengl.GL43
 */
package com.lowdragmc.shimmer.client.rendertarget;

import com.lowdragmc.shimmer.platform.Services;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL43;

public class CopyDepthColorTarget
extends RenderTarget {
    private final float[] clearChannels = (float[])Util.m_137537_(() -> new float[]{1.0f, 1.0f, 1.0f, 0.0f});
    private int redirectedColorAttachment = -1;
    private final boolean hookColorAttachment;

    public CopyDepthColorTarget(RenderTarget hookTarget, boolean hookColorAttachment) {
        super(true);
        this.hookColorAttachment = hookColorAttachment;
        RenderSystem.assertOnRenderThreadOrInit();
        this.m_83941_(hookTarget.f_83915_, hookTarget.f_83916_, Minecraft.f_91002_);
        CopyDepthColorTarget.hookDepthBuffer(this, hookTarget.m_83980_());
        if (this.hookColorAttachment) {
            CopyDepthColorTarget.reAttachColorAttachment(this, this.m_83975_(), 36065);
            CopyDepthColorTarget.hookColorAttachment(this, hookTarget.m_83975_());
        }
    }

    public void resize(RenderTarget hookTarget, boolean onOsx) {
        this.m_83941_(hookTarget.f_83915_, hookTarget.f_83916_, onOsx);
        CopyDepthColorTarget.hookDepthBuffer(this, hookTarget.m_83980_());
        if (this.hookColorAttachment) {
            CopyDepthColorTarget.reAttachColorAttachment(this, this.m_83975_(), 36065);
            CopyDepthColorTarget.hookColorAttachment(this, hookTarget.m_83975_());
        }
    }

    public void m_83931_(float pRed, float pGreen, float pBlue, float pAlpha) {
        super.m_83931_(pRed, pGreen, pBlue, pAlpha);
        this.clearChannels[0] = pRed;
        this.clearChannels[1] = pGreen;
        this.clearChannels[2] = pBlue;
        this.clearChannels[3] = pAlpha;
    }

    public void m_83954_(boolean pClearError) {
        RenderSystem.assertOnRenderThreadOrInit();
        this.m_83947_(true);
        GlStateManager._clearColor((float)this.clearChannels[0], (float)this.clearChannels[1], (float)this.clearChannels[2], (float)this.clearChannels[3]);
        if (this.hookColorAttachment) {
            this.enableSelfColorAttachment();
            GlStateManager._clear((int)16384, (boolean)pClearError);
            this.disableAttachment();
        } else {
            GlStateManager._clear((int)16384, (boolean)pClearError);
        }
        this.m_83970_();
    }

    public void clearDepth(boolean pClearError) {
        super.m_83954_(pClearError);
    }

    public static void hookDepthBuffer(RenderTarget fbo, int depthBuffer) {
        GlStateManager._glBindFramebuffer((int)36160, (int)fbo.f_83920_);
        if (!Services.PLATFORM.isStencilEnabled(fbo)) {
            GlStateManager._glFramebufferTexture2D((int)36160, (int)36096, (int)3553, (int)depthBuffer, (int)0);
        } else if (Services.PLATFORM.useCombinedDepthStencilAttachment()) {
            GlStateManager._glFramebufferTexture2D((int)36160, (int)33306, (int)3553, (int)depthBuffer, (int)0);
        } else {
            GlStateManager._glFramebufferTexture2D((int)36160, (int)36096, (int)3553, (int)depthBuffer, (int)0);
            GlStateManager._glFramebufferTexture2D((int)36160, (int)36128, (int)3553, (int)depthBuffer, (int)0);
        }
    }

    public static void reAttachColorAttachment(CopyDepthColorTarget fbo, int colorBuffer, int toColorAttachment) {
        fbo.redirectedColorAttachment = toColorAttachment;
        GlStateManager._glBindFramebuffer((int)36160, (int)fbo.f_83920_);
        GlStateManager._bindTexture((int)colorBuffer);
        GlStateManager._glFramebufferTexture2D((int)36160, (int)toColorAttachment, (int)3553, (int)colorBuffer, (int)0);
    }

    public static void hookColorAttachment(RenderTarget fbo, int colorBuffer) {
        GlStateManager._glBindFramebuffer((int)36160, (int)fbo.f_83920_);
        GlStateManager._bindTexture((int)colorBuffer);
        GlStateManager._glFramebufferTexture2D((int)36160, (int)36064, (int)3553, (int)colorBuffer, (int)0);
    }

    public void enabledAttachment() {
        if (this.hookColorAttachment && this.redirectedColorAttachment > -1) {
            GL30.glDrawBuffers((int[])new int[]{36064, this.redirectedColorAttachment});
        }
    }

    public void enableSelfColorAttachment() {
        if (this.redirectedColorAttachment > -1) {
            GL30.glDrawBuffers((int)this.redirectedColorAttachment);
        } else {
            GL30.glDrawBuffers((int)36064);
        }
    }

    public void disableAttachment() {
        GL43.glDrawBuffers((int)36064);
    }

    public void m_83930_() {
        super.m_83930_();
        this.redirectedColorAttachment = -1;
    }
}

