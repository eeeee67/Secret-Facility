/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.EffectInstance
 *  net.minecraft.client.renderer.PostPass
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.lowdragmc.shimmer.core.mixins;

import com.lowdragmc.shimmer.client.postprocessing.PostProcessing;
import net.minecraft.client.renderer.EffectInstance;
import net.minecraft.client.renderer.PostPass;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={PostPass.class})
public abstract class PostPassMixin {
    @Shadow
    @Final
    private EffectInstance f_110054_;

    @Inject(method={"process"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/renderer/EffectInstance;safeGetUniform(Ljava/lang/String;)Lcom/mojang/blaze3d/shaders/AbstractUniform;", ordinal=1)})
    private void injectParseTargetNode(float pPartialTicks, CallbackInfo ci) {
        this.f_110054_.m_108960_("iTime").m_5985_(PostProcessing.getITime(pPartialTicks));
        this.f_110054_.m_108960_("EnableFilter").m_142617_(PostProcessing.enableBloomFilter.get() ? 1 : 0);
    }
}

