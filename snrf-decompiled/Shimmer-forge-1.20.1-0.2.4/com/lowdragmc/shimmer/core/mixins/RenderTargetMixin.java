/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.lowdragmc.shimmer.core.mixins;

import com.lowdragmc.shimmer.core.IMainTarget;
import com.mojang.blaze3d.pipeline.RenderTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={RenderTarget.class})
public abstract class RenderTargetMixin {
    @Redirect(method={"createBuffers"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/pipeline/RenderTarget;setFilterMode(I)V"))
    private void injectCreateBuffers(RenderTarget instance, int pFilterMode) {
        instance.m_83936_(instance.f_83922_ == 0 ? pFilterMode : instance.f_83922_);
    }

    @Inject(method={"destroyBuffers"}, at={@At(value="TAIL")})
    private void injectDestroyBuffers(CallbackInfo ci) {
        RenderTargetMixin renderTargetMixin = this;
        if (renderTargetMixin instanceof IMainTarget) {
            IMainTarget mainTarget = (IMainTarget)((Object)renderTargetMixin);
            mainTarget.destroyBloomTextureBuffers();
        }
    }

    @Inject(method={"setFilterMode"}, at={@At(value="TAIL")})
    private void injectSetFilterMode(int $$0, CallbackInfo ci) {
        RenderTargetMixin renderTargetMixin = this;
        if (renderTargetMixin instanceof IMainTarget) {
            IMainTarget mainTarget = (IMainTarget)((Object)renderTargetMixin);
            mainTarget.setBloomFilterMode($$0);
        }
    }

    @Inject(method={"createBuffers"}, at={@At(value="HEAD")})
    private void injectCreateBuffersHead(int pWidth, int pHeight, boolean pClearError, CallbackInfo ci) {
        RenderTargetMixin renderTargetMixin = this;
        if (renderTargetMixin instanceof IMainTarget) {
            IMainTarget mainTarget = (IMainTarget)((Object)renderTargetMixin);
            mainTarget.createBuffersHeads(pWidth, pHeight, pClearError);
        }
    }

    @Inject(method={"createBuffers"}, at={@At(value="TAIL")})
    private void injectCreateBuffersTail(int pWidth, int pHeight, boolean pClearError, CallbackInfo ci) {
        RenderTargetMixin renderTargetMixin = this;
        if (renderTargetMixin instanceof IMainTarget) {
            IMainTarget mainTarget = (IMainTarget)((Object)renderTargetMixin);
            mainTarget.createBuffersTail(pWidth, pHeight, pClearError);
        }
    }
}

