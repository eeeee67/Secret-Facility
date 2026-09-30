/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.shaders.Uniform
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.PostChain
 *  net.minecraft.util.GsonHelper
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package com.lowdragmc.shimmer.core.mixins;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lowdragmc.shimmer.client.rendertarget.ProxyTarget;
import com.lowdragmc.shimmer.client.rendertarget.ScaleTextureTarget;
import com.lowdragmc.shimmer.client.rendertarget.SelectRenderTarget;
import com.lowdragmc.shimmer.platform.Services;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.shaders.Uniform;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.util.GsonHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={PostChain.class})
public abstract class PostChainMixin {
    @Final
    @Shadow
    private RenderTarget f_110006_;
    @Shadow
    @Final
    private Map<String, RenderTarget> f_110010_;
    @Shadow
    private int f_110013_;
    @Shadow
    private int f_110014_;
    @Shadow
    @Final
    private List<RenderTarget> f_110011_;

    @Shadow
    public abstract void m_110038_(String var1, int var2, int var3);

    @Unique
    public void shimmer$addTempTarget(String pName, float sw, float sh) {
        ScaleTextureTarget rendertarget = new ScaleTextureTarget(sw, sh, this.f_110013_, this.f_110014_, true, Minecraft.f_91002_);
        rendertarget.m_83931_(0.0f, 0.0f, 0.0f, 0.0f);
        if (Services.PLATFORM.isStencilEnabled(this.f_110006_)) {
            Services.PLATFORM.enableStencil(rendertarget);
        }
        this.f_110010_.put(pName, rendertarget);
        this.f_110011_.add(rendertarget);
    }

    @Inject(method={"parseTargetNode"}, at={@At(value="INVOKE", target="Lnet/minecraft/util/GsonHelper;getAsInt(Lcom/google/gson/JsonObject;Ljava/lang/String;I)I", ordinal=0)}, cancellable=true, locals=LocalCapture.CAPTURE_FAILHARD)
    private void injectParseTargetNode(JsonElement pJson, CallbackInfo ci, JsonObject jsonobject, String s) {
        if (jsonobject.has("scaleSize")) {
            JsonObject scaleSize = GsonHelper.m_13930_((JsonObject)jsonobject, (String)"scaleSize");
            float width = GsonHelper.m_13820_((JsonObject)scaleSize, (String)"width", (float)1.0f);
            float height = GsonHelper.m_13820_((JsonObject)scaleSize, (String)"height", (float)1.0f);
            this.shimmer$addTempTarget(s, width, height);
            if (GsonHelper.m_13855_((JsonObject)jsonobject, (String)"bilinear", (boolean)false)) {
                this.f_110010_.get(s).m_83936_(9729);
            }
            ci.cancel();
        }
    }

    @Inject(method={"parseTargetNode"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/PostChain;addTempTarget(Ljava/lang/String;II)V", ordinal=1, shift=At.Shift.AFTER)}, locals=LocalCapture.CAPTURE_FAILHARD)
    private void injectParseTargetNodePost(JsonElement pJson, CallbackInfo ci, JsonObject jsonobject, String s) {
        if (GsonHelper.m_13855_((JsonObject)jsonobject, (String)"bilinear", (boolean)false)) {
            this.f_110010_.get(s).m_83936_(9729);
        }
    }

    @Inject(method={"getRenderTarget"}, at={@At(value="HEAD")}, cancellable=true)
    private void injectGetRenderTarget(String pTarget, CallbackInfoReturnable<RenderTarget> cir) {
        if (pTarget != null) {
            if (pTarget.equals("shimmer:input")) {
                cir.setReturnValue((Object)this.f_110010_.computeIfAbsent(pTarget, k -> new ProxyTarget(this.f_110006_)));
            } else if (pTarget.equals("shimmer:output")) {
                if (!this.f_110010_.containsKey(pTarget)) {
                    this.m_110038_(pTarget, this.f_110013_, this.f_110014_);
                }
            } else if (pTarget.equals("shimmer:composite_source")) {
                cir.setReturnValue((Object)new SelectRenderTarget());
            }
        }
    }

    @Redirect(method={"parseUniformNode"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/shaders/Uniform;set(F)V"))
    private void injectParseUniformNode(Uniform instance, float pX) {
        if (instance.m_166759_() < 4) {
            instance.m_142617_((int)pX);
        } else {
            instance.m_5985_(pX);
        }
    }

    @Redirect(method={"parseUniformNode"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/shaders/Uniform;set(FF)V"))
    private void injectParseUniformNode2(Uniform instance, float pX, float pY) {
        if (instance.m_166759_() < 4) {
            instance.m_142326_((int)pX, (int)pY);
        } else {
            instance.m_7971_(pX, pY);
        }
    }

    @Redirect(method={"parseUniformNode"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/shaders/Uniform;set(FFF)V"))
    private void injectParseUniformNode3(Uniform instance, float pX, float pY, float pZ) {
        if (instance.m_166759_() < 4) {
            instance.m_142693_((int)pX, (int)pY, (int)pZ);
        } else {
            instance.m_5889_(pX, pY, pZ);
        }
    }

    @Redirect(method={"parseUniformNode"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/shaders/Uniform;set(FFFF)V"))
    private void injectParseUniformNode4(Uniform instance, float pX, float pY, float pZ, float pW) {
        if (instance.m_166759_() < 4) {
            instance.m_142492_((int)pX, (int)pY, (int)pZ, (int)pW);
        } else {
            instance.m_5805_(pX, pY, pZ, pW);
        }
    }
}

