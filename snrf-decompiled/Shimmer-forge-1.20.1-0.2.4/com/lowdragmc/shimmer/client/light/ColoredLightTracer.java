/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.Tesselator
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.blaze3d.vertex.VertexFormat$Mode
 *  net.minecraft.client.Camera
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.client.renderer.LevelRenderer
 *  net.minecraft.util.profiling.ProfilerFiller
 *  net.minecraft.world.phys.Vec3
 *  org.lwjgl.opengl.GL46
 *  org.lwjgl.system.MemoryUtil
 */
package com.lowdragmc.shimmer.client.light;

import com.lowdragmc.shimmer.client.shader.ShaderUBO;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.FloatBuffer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.opengl.GL46;
import org.lwjgl.system.MemoryUtil;

public class ColoredLightTracer {
    private static int uvCount = 0;
    private static int noUvCount = 0;
    private static final FloatBuffer dataBuffer = MemoryUtil.memAllocFloat((int)16384);
    private static int count = 0;
    private static final float OFFSET = 0.6f;
    public static int updateFrequent = -1;
    private static boolean needUpdate = true;

    public static void render(ProfilerFiller profiler, Camera camera, PoseStack poseStack) {
        if (updateFrequent == -1) {
            return;
        }
        profiler.m_6180_("render_colored_light");
        Tesselator tesselator = Tesselator.m_85913_();
        BufferBuilder builder = tesselator.m_85915_();
        Vec3 camPos = camera.m_90583_();
        RenderSystem.setShader(GameRenderer::m_172811_);
        RenderSystem.enableBlend();
        builder.m_166779_(VertexFormat.Mode.TRIANGLE_STRIP, DefaultVertexFormat.f_85815_);
        poseStack.m_85836_();
        poseStack.m_85837_(-camPos.f_82479_, -camPos.f_82480_, -camPos.f_82481_);
        dataBuffer.position(0);
        for (int i = 0; i < noUvCount + uvCount; ++i) {
            float r = dataBuffer.get();
            float g = dataBuffer.get();
            float b = dataBuffer.get();
            float a = dataBuffer.get();
            float x = dataBuffer.get();
            float y = dataBuffer.get();
            float z = dataBuffer.get();
            float radius = dataBuffer.get();
            LevelRenderer.m_269282_((PoseStack)poseStack, (VertexConsumer)builder, (float)(x - 0.6f), (float)(y - 0.6f), (float)(z - 0.6f), (float)(x + 0.6f), (float)(y + 0.6f), (float)(z + 0.6f), (float)1.0f, (float)1.0f, (float)1.0f, (float)0.3f);
        }
        tesselator.m_85914_();
        poseStack.m_85849_();
        profiler.m_7238_();
    }

    public static void refreshData(ShaderUBO lightUBO, int uvCount, int noUVCount) {
        if (needUpdate || updateFrequent == 0) {
            Minecraft.m_91087_().m_91307_().m_6180_("refresh_colored_light_data");
            lightUBO.bindBuffer();
            dataBuffer.position(0);
            dataBuffer.limit((uvCount + noUVCount) * 8);
            GL46.glGetBufferSubData((int)35345, (long)0L, (FloatBuffer)dataBuffer);
            lightUBO.unBindBuffer();
            ColoredLightTracer.uvCount = uvCount;
            noUvCount = noUVCount;
            needUpdate = false;
            Minecraft.m_91087_().m_91307_().m_7238_();
        }
    }

    public static void tryRefreshNeedUpdate() {
        if (updateFrequent == -1) {
            return;
        }
        if (++count >= updateFrequent) {
            needUpdate = true;
            count = 0;
        }
    }
}

