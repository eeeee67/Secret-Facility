/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.MainTarget
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.platform.GlStateManager
 *  com.mojang.blaze3d.platform.TextureUtil
 *  org.lwjgl.opengl.GL20
 *  org.spongepowered.asm.mixin.Mixin
 */
package com.lowdragmc.shimmer.core.mixins;

import com.lowdragmc.shimmer.core.IMainTarget;
import com.lowdragmc.shimmer.platform.Services;
import com.mojang.blaze3d.pipeline.MainTarget;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.TextureUtil;
import org.lwjgl.opengl.GL20;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value={MainTarget.class})
public abstract class MainTargetMixin
extends RenderTarget
implements IMainTarget {
    private int colorBloomTextureId = -1;

    private MainTargetMixin(boolean pUseDepth) {
        super(pUseDepth);
    }

    @Override
    public int getColorBloomTextureId() {
        return this.colorBloomTextureId;
    }

    @Override
    public void clearBloomTexture(boolean pClearError) {
        if (this.colorBloomTextureId > -1) {
            this.m_83947_(true);
            GL20.glDrawBuffers((int)Services.PLATFORM.getBloomColorAttachmentNumber());
            GlStateManager._clearColor((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f);
            GlStateManager._clear((int)16384, (boolean)pClearError);
            GL20.glDrawBuffers((int)36064);
            this.m_83970_();
        }
    }

    @Override
    public void destroyBloomTextureBuffers() {
        if (this.colorBloomTextureId > -1) {
            TextureUtil.releaseTextureId((int)this.colorBloomTextureId);
            this.colorBloomTextureId = -1;
        }
    }

    @Override
    public void createBuffersHeads(int pWidth, int pHeight, boolean pClearError) {
        this.colorBloomTextureId = TextureUtil.generateTextureId();
        GlStateManager._bindTexture((int)this.colorBloomTextureId);
        GlStateManager._texParameter((int)3553, (int)10242, (int)33071);
        GlStateManager._texParameter((int)3553, (int)10243, (int)33071);
        GlStateManager._texImage2D((int)3553, (int)0, (int)32856, (int)pWidth, (int)pHeight, (int)0, (int)6408, (int)5121, null);
    }

    @Override
    public void createBuffersTail(int pWidth, int pHeight, boolean pClearError) {
        GlStateManager._glBindFramebuffer((int)36160, (int)this.f_83920_);
        GlStateManager._bindTexture((int)this.colorBloomTextureId);
        GlStateManager._glFramebufferTexture2D((int)36160, (int)Services.PLATFORM.getBloomColorAttachmentNumber(), (int)3553, (int)this.colorBloomTextureId, (int)0);
    }

    @Override
    public void setBloomFilterMode(int pFilterMode) {
        GlStateManager._bindTexture((int)this.colorBloomTextureId);
        GlStateManager._texParameter((int)3553, (int)10241, (int)pFilterMode);
        GlStateManager._texParameter((int)3553, (int)10240, (int)pFilterMode);
        GlStateManager._bindTexture((int)0);
    }
}

