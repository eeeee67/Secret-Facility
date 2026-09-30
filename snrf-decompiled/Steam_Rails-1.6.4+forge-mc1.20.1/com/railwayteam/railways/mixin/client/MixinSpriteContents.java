/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.NativeImage
 *  net.minecraft.client.renderer.texture.SpriteContents
 *  net.minecraft.client.renderer.texture.SpriteContents$AnimatedTexture
 *  net.minecraft.client.resources.metadata.animation.AnimationMetadataSection
 *  net.minecraft.client.resources.metadata.animation.FrameSize
 *  net.minecraft.resources.ResourceLocation
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin.client;

import com.mojang.blaze3d.platform.NativeImage;
import com.railwayteam.railways.content.custom_tracks.phantom.PhantomSpriteManager;
import com.railwayteam.railways.mixin_interfaces.AnimatedTextureDuck;
import com.railwayteam.railways.mixin_interfaces.IPotentiallyInvisibleSpriteContents;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.resources.metadata.animation.AnimationMetadataSection;
import net.minecraft.client.resources.metadata.animation.FrameSize;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={SpriteContents.class})
public abstract class MixinSpriteContents
implements IPotentiallyInvisibleSpriteContents {
    @Shadow
    @Final
    @Nullable
    private SpriteContents.AnimatedTexture f_244575_;
    @Unique
    private boolean railways$visible = true;
    @Unique
    private boolean railways$shouldDoInvisibility = false;

    @Inject(method={"<init>"}, at={@At(value="RETURN")})
    private void railways$onInit(ResourceLocation name, FrameSize frameSize, NativeImage originalImage, AnimationMetadataSection metadata, CallbackInfo ci) {
        if (PhantomSpriteManager.register((SpriteContents)this)) {
            this.railways$shouldDoInvisibility = true;
        }
    }

    @Override
    public void railways$uploadFrame(boolean visible) {
        this.railways$visible = visible;
        this.railways$shouldDoInvisibility = true;
        if (this.f_244575_ != null) {
            ((AnimatedTextureDuck)this.f_244575_).railways$uploadWithVisibility();
        }
    }

    @Override
    public boolean railways$shouldDoInvisibility() {
        return this.railways$shouldDoInvisibility;
    }

    @Override
    public boolean railways$isVisible() {
        return this.railways$visible || !this.railways$shouldDoInvisibility;
    }

    @Mixin(value={SpriteContents.AnimatedTexture.class})
    public static abstract class MixinAnimatedTexture
    implements AnimatedTextureDuck {
        @Shadow(aliases={"this$0", "field_28469", "f_uqrdoixj"})
        @Final
        private SpriteContents f_244362_;
        @Unique
        private int railways$uploadX = 0;
        @Unique
        private int railways$uploadY = 0;

        @Shadow
        abstract void m_245074_(int var1, int var2, int var3);

        @Inject(method={"uploadFirstFrame"}, at={@At(value="HEAD")})
        private void railways$onUploadFirstFrame(int x, int y, CallbackInfo ci) {
            this.railways$uploadX = x;
            this.railways$uploadY = y;
        }

        @ModifyVariable(method={"uploadFrame"}, argsOnly=true, ordinal=2, at=@At(value="LOAD"))
        private int railways$modifyFrameIndex(int frameIndex) {
            if (!((IPotentiallyInvisibleSpriteContents)this.f_244362_).railways$shouldDoInvisibility()) {
                return frameIndex;
            }
            return ((IPotentiallyInvisibleSpriteContents)this.f_244362_).railways$isVisible() ? 0 : 1;
        }

        @Override
        public void railways$uploadWithVisibility() {
            if (!((IPotentiallyInvisibleSpriteContents)this.f_244362_).railways$shouldDoInvisibility()) {
                return;
            }
            this.m_245074_(this.railways$uploadX, this.railways$uploadY, ((IPotentiallyInvisibleSpriteContents)this.f_244362_).railways$isVisible() ? 0 : 1);
        }
    }
}

