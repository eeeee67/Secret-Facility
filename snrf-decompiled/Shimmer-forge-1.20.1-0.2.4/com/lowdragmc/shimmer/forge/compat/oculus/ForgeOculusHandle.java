/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.irisshaders.iris.api.v0.IrisApi
 *  net.irisshaders.iris.gl.buffer.ShaderStorageBuffer
 *  net.minecraft.client.Minecraft
 *  org.apache.commons.lang3.tuple.Pair
 *  org.jetbrains.annotations.Nullable
 */
package com.lowdragmc.shimmer.forge.compat.oculus;

import com.lowdragmc.shimmer.ShimmerConstants;
import com.lowdragmc.shimmer.client.shader.RenderUtils;
import com.lowdragmc.shimmer.client.shader.ShaderSSBO;
import com.lowdragmc.shimmer.comp.iris.IrisHandle;
import com.lowdragmc.shimmer.core.mixins.MixinPluginShared;
import com.lowdragmc.shimmer.forge.core.mixins.rubidium.ShaderStorageBufferAccessor;
import net.irisshaders.iris.api.v0.IrisApi;
import net.irisshaders.iris.gl.buffer.ShaderStorageBuffer;
import net.minecraft.client.Minecraft;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.Nullable;

public class ForgeOculusHandle
implements IrisHandle {
    private boolean available = MixinPluginShared.IS_OCULUS_LOAD;
    @Nullable
    private Pair<ShaderSSBO, ShaderSSBO> ssbos;
    private int lightIndex = -1;
    private int envIndex = -1;

    @Override
    public void updateInfo(Object buffers) {
        if (!this.available) {
            return;
        }
        if (this.lightIndex == -1 || this.envIndex == -1) {
            ShimmerConstants.LOGGER.info("env buffer not set fully, light:{}, env:{}", (Object)this.lightIndex, (Object)this.envIndex);
            ShimmerConstants.LOGGER.info("shimmer shader support for colored light with ssbo is now offline");
            return;
        }
        if (buffers instanceof ShaderStorageBuffer[]) {
            ShaderStorageBuffer[] suffers = (ShaderStorageBuffer[])buffers;
            int lightBufferIndex = -1;
            int envBufferIndex = -1;
            for (int i = 0; i < suffers.length; ++i) {
                ShaderStorageBuffer buffer = suffers[i];
                if (buffer.getIndex() == this.lightIndex) {
                    if (buffer.getSize() >= 65536L) {
                        lightBufferIndex = i;
                        continue;
                    }
                    ShimmerConstants.LOGGER.error("shaders.properties set lights ssbo with index:{}, however its size is{}, less that required", (Object)buffer.getIndex(), (Object)buffer.getSize());
                    continue;
                }
                if (buffer.getIndex() != this.envIndex) continue;
                if (buffer.getSize() >= 32L) {
                    envBufferIndex = i;
                    continue;
                }
                ShimmerConstants.LOGGER.error("shaders.properties set lights ssbo with index:{}, however its size is{}, less that required", (Object)buffer.getIndex(), (Object)buffer.getSize());
            }
            if (lightBufferIndex == -1 || envBufferIndex == -1) {
                ShimmerConstants.LOGGER.error("failed to detect ssbo created by iris");
                return;
            }
            ShimmerConstants.LOGGER.info("detect ssbo created by iris success");
            int finalLightBufferIndex = lightBufferIndex;
            int finalEnvBufferIndex = envBufferIndex;
            RenderUtils.warpGLDebugLabel("initSSBO", () -> {
                ShaderSSBO lightBuffer = ForgeOculusHandle.replaceSSBO(suffers, finalLightBufferIndex);
                ShaderSSBO envBuffer = ForgeOculusHandle.replaceSSBO(suffers, finalEnvBufferIndex);
                this.ssbos = Pair.of((Object)lightBuffer, (Object)envBuffer);
            });
        } else {
            ShimmerConstants.LOGGER.error("expect:{} as ShaderStorageBuffer[],actual:{}", (Object)buffers.toString(), (Object)buffers.getClass().getName());
        }
    }

    private static ShaderSSBO replaceSSBO(ShaderStorageBuffer[] suffers, int replaceIndex) {
        ShaderStorageBuffer irisSSBO;
        ShaderStorageBuffer oldBuffer = suffers[replaceIndex];
        ((ShaderStorageBufferAccessor)oldBuffer).callDestroy();
        ShaderSSBO buffer = new ShaderSSBO();
        buffer.createBufferData(oldBuffer.getSize(), 35050);
        buffer.bindIndex(oldBuffer.getIndex());
        suffers[replaceIndex] = irisSSBO = new ShaderStorageBuffer(buffer.id, ((ShaderStorageBufferAccessor)oldBuffer).getInfo());
        irisSSBO.bind();
        return buffer;
    }

    @Override
    public void onSSBODestroyed() {
        this.ssbos = null;
    }

    @Override
    public void setLightsIndex(int index) {
        this.lightIndex = index;
    }

    @Override
    public int getLightsIndex() {
        return this.lightIndex;
    }

    @Override
    public void setEnvIndex(int index) {
        this.envIndex = index;
    }

    @Override
    public int getEnvIndex() {
        return this.envIndex;
    }

    @Override
    @Nullable
    public Pair<ShaderSSBO, ShaderSSBO> getBuffer() {
        return this.ssbos;
    }

    @Override
    public boolean underShaderPack() {
        return IrisApi.getInstance().isShaderPackInUse();
    }

    @Override
    public boolean underShadowPass() {
        return IrisApi.getInstance().isRenderingShadowPass();
    }

    @Override
    public void bindWriteMain() {
        Minecraft.m_91087_().m_91385_().m_83947_(false);
    }

    @Override
    public int getCompositeId() {
        return Minecraft.m_91087_().m_91385_().m_83975_();
    }
}

