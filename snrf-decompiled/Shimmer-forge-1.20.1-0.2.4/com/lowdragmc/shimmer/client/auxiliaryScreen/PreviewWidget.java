/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.BufferBuilder$RenderedBuffer
 *  com.mojang.blaze3d.vertex.BufferUploader
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.Tesselator
 *  com.mojang.blaze3d.vertex.VertexFormat$Mode
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.AbstractWidget
 *  net.minecraft.client.gui.narration.NarrationElementOutput
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.client.renderer.texture.MissingTextureAtlasSprite
 *  net.minecraft.client.renderer.texture.TextureAtlas
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.material.Fluid
 *  org.joml.Matrix4f
 */
package com.lowdragmc.shimmer.client.auxiliaryScreen;

import com.lowdragmc.shimmer.client.auxiliaryScreen.KeyType;
import com.lowdragmc.shimmer.platform.Services;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.Objects;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import org.joml.Matrix4f;

public class PreviewWidget
extends AbstractWidget {
    private KeyType type;
    private ResourceLocation resourceLocation;
    private final float scale = 5.0f;

    public PreviewWidget(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    public void m_87963_(GuiGraphics guiGraphics, int i, int j, float f) {
        if (this.type != null && this.resourceLocation != null) {
            switch (this.type) {
                case COLORED_BLOCK: 
                case BLOOM_BLOCK: {
                    Block block = (Block)BuiltInRegistries.f_256975_.m_7745_(this.resourceLocation);
                    PoseStack poseStack = guiGraphics.m_280168_();
                    poseStack.m_85836_();
                    poseStack.m_85841_(5.0f, 5.0f, 1.0f);
                    poseStack.m_252880_((float)this.m_252754_() / 5.0f, (float)this.m_252907_() / 5.0f, 0.0f);
                    guiGraphics.m_280480_(new ItemStack((ItemLike)block), 0, 0);
                    poseStack.m_85849_();
                    break;
                }
                case LIGHT_ITEM: {
                    Item item = (Item)BuiltInRegistries.f_257033_.m_7745_(this.resourceLocation);
                    PoseStack poseStack = guiGraphics.m_280168_();
                    poseStack.m_85836_();
                    poseStack.m_85841_(5.0f, 5.0f, 1.0f);
                    poseStack.m_252880_((float)this.m_252754_() / 5.0f, (float)this.m_252907_() / 5.0f, 0.0f);
                    guiGraphics.m_280480_(new ItemStack((ItemLike)item), 0, 0);
                    poseStack.m_85849_();
                    break;
                }
                case BLOOM_PARTICLE: {
                    TextureAtlas textureAtlas = Minecraft.m_91087_().f_91061_.f_107296_;
                    TextureAtlasSprite sprite = textureAtlas.m_118316_(new ResourceLocation(this.resourceLocation.m_135827_(), "particle/" + this.resourceLocation.m_135815_()));
                    if (Objects.equals(sprite.m_247685_(), MissingTextureAtlasSprite.m_118071_())) {
                        return;
                    }
                    Matrix4f pose = guiGraphics.m_280168_().m_85850_().m_252922_();
                    RenderSystem._setShaderTexture((int)0, (ResourceLocation)TextureAtlas.f_118260_);
                    RenderSystem.setShader(GameRenderer::m_172817_);
                    BufferBuilder builder = Tesselator.m_85913_().m_85915_();
                    builder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85817_);
                    builder.m_252986_(pose, (float)this.m_252754_(), (float)this.m_252907_(), 0.0f).m_7421_(sprite.m_118409_(), sprite.m_118412_()).m_5752_();
                    builder.m_252986_(pose, (float)this.m_252754_(), (float)(this.m_252907_() + this.f_93619_), 0.0f).m_7421_(sprite.m_118409_(), sprite.m_118411_()).m_5752_();
                    builder.m_252986_(pose, (float)(this.m_252754_() + this.f_93618_), (float)(this.m_252907_() + this.f_93619_), 0.0f).m_7421_(sprite.m_118410_(), sprite.m_118411_()).m_5752_();
                    builder.m_252986_(pose, (float)(this.m_252754_() + this.f_93618_), (float)this.m_252907_(), 0.0f).m_7421_(sprite.m_118410_(), sprite.m_118412_()).m_5752_();
                    BufferUploader.m_231209_((BufferBuilder.RenderedBuffer)builder.m_231175_());
                    break;
                }
                case BLOOM_FLUID: {
                    Matrix4f pose = guiGraphics.m_280168_().m_85850_().m_252922_();
                    RenderSystem._setShaderTexture((int)0, (ResourceLocation)TextureAtlas.f_118259_);
                    RenderSystem.setShader(GameRenderer::m_172820_);
                    BufferBuilder builder = Tesselator.m_85913_().m_85915_();
                    builder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85819_);
                    Function atlas = Minecraft.m_91087_().m_91258_(TextureAtlas.f_118259_);
                    Fluid fluid = (Fluid)BuiltInRegistries.f_257020_.m_7745_(this.resourceLocation);
                    TextureAtlasSprite sprite = (TextureAtlasSprite)atlas.apply(Services.PLATFORM.getFluidTextureLocation(fluid, true));
                    int fluidColor = Services.PLATFORM.getFluidColor(fluid);
                    builder.m_252986_(pose, (float)this.m_252754_(), (float)this.m_252907_(), 0.0f).m_7421_(sprite.m_118409_(), sprite.m_118412_()).m_193479_(fluidColor).m_5752_();
                    builder.m_252986_(pose, (float)this.m_252754_(), (float)(this.m_252907_() + this.f_93619_), 0.0f).m_7421_(sprite.m_118409_(), sprite.m_118411_()).m_193479_(fluidColor).m_5752_();
                    builder.m_252986_(pose, (float)(this.m_252754_() + this.f_93618_), (float)(this.m_252907_() + this.f_93619_), 0.0f).m_7421_(sprite.m_118410_(), sprite.m_118411_()).m_193479_(fluidColor).m_5752_();
                    builder.m_252986_(pose, (float)(this.m_252754_() + this.f_93618_), (float)this.m_252907_(), 0.0f).m_7421_(sprite.m_118410_(), sprite.m_118412_()).m_193479_(fluidColor).m_5752_();
                    BufferUploader.m_231209_((BufferBuilder.RenderedBuffer)builder.m_231175_());
                }
            }
        }
    }

    protected void m_168797_(NarrationElementOutput narrationElementOutput) {
    }

    public void onModeChange(KeyType type) {
        this.type = type;
        this.resourceLocation = null;
    }

    public void onContentNeedChange(KeyType type, ResourceLocation content) {
        this.type = type;
        this.resourceLocation = content;
    }

    public void onCandidateChange(KeyType type, ResourceLocation candidate) {
        this.type = type;
        this.resourceLocation = candidate;
    }
}

