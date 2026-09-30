/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.platform.GlStateManager
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.BufferBuilder$RenderedBuffer
 *  com.mojang.blaze3d.vertex.BufferUploader
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.Tesselator
 *  com.mojang.blaze3d.vertex.VertexFormat$Mode
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.ShaderInstance
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.resources.ResourceManager
 *  net.minecraft.server.packs.resources.ResourceProvider
 *  org.lwjgl.opengl.GL
 *  org.lwjgl.opengl.GL43
 *  org.lwjgl.opengl.GL46
 */
package com.lowdragmc.shimmer.client.shader;

import com.lowdragmc.shimmer.client.shader.ReloadShaderManager;
import com.lowdragmc.shimmer.comp.iris.IrisHandle;
import com.lowdragmc.shimmer.core.mixins.MixinPluginShared;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.datafixers.util.Pair;
import java.io.IOException;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceProvider;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL43;
import org.lwjgl.opengl.GL46;

public class RenderUtils {
    public static ShaderInstance blitShader;
    private static final boolean DEBUG_LABEL_AVAILABLE;

    public static void fastBlit(RenderTarget from, RenderTarget to) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._colorMask((boolean)true, (boolean)true, (boolean)true, (boolean)true);
        GlStateManager._disableDepthTest();
        GlStateManager._depthMask((boolean)false);
        to.m_83947_(true);
        if (MixinPluginShared.IS_IRIS_LOAD && to == Minecraft.m_91087_().m_91385_()) {
            IrisHandle.INSTANCE.bindWriteMain();
        } else {
            Minecraft.m_91087_().m_91385_().m_83947_(false);
        }
        blitShader.m_173350_("DiffuseSampler", (Object)from.m_83975_());
        blitShader.m_173363_();
        GL46.glColorMaski((int)0, (boolean)true, (boolean)true, (boolean)true, (boolean)true);
        GlStateManager._enableBlend();
        RenderSystem.defaultBlendFunc();
        Tesselator tesselator = RenderSystem.renderThreadTesselator();
        BufferBuilder bufferbuilder = tesselator.m_85915_();
        bufferbuilder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85814_);
        bufferbuilder.m_5483_(-1.0, 1.0, 0.0).m_5752_();
        bufferbuilder.m_5483_(-1.0, -1.0, 0.0).m_5752_();
        bufferbuilder.m_5483_(1.0, -1.0, 0.0).m_5752_();
        bufferbuilder.m_5483_(1.0, 1.0, 0.0).m_5752_();
        BufferUploader.m_231209_((BufferBuilder.RenderedBuffer)bufferbuilder.m_231175_());
        blitShader.m_173362_();
        GlStateManager._depthMask((boolean)true);
        GlStateManager._colorMask((boolean)true, (boolean)true, (boolean)true, (boolean)true);
        GlStateManager._enableDepthTest();
    }

    public static PoseStack copyPoseStack(PoseStack poseStack) {
        PoseStack finalStack = new PoseStack();
        finalStack.m_166856_();
        finalStack.f_85834_.addLast(poseStack.m_85850_());
        return finalStack;
    }

    public static Pair<ShaderInstance, Consumer<ShaderInstance>> registerShaders(ResourceManager resourceManager) {
        try {
            return Pair.of((Object)ReloadShaderManager.backupNewShaderInstance((ResourceProvider)resourceManager, new ResourceLocation("shimmer", "fast_blit").toString(), DefaultVertexFormat.f_85814_), shaderInstance -> {
                blitShader = shaderInstance;
            });
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void warpGLDebugLabel(String message, Runnable block) {
        if (DEBUG_LABEL_AVAILABLE) {
            GL43.glPushDebugGroup((int)33354, (int)0, (CharSequence)message);
            block.run();
            GL43.glPopDebugGroup();
        } else {
            block.run();
        }
    }

    static {
        DEBUG_LABEL_AVAILABLE = GL.getCapabilities().GL_KHR_debug;
    }
}

