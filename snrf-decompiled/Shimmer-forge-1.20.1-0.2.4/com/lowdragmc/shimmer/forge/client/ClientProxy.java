/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.resources.PreparableReloadListener
 *  net.minecraft.server.packs.resources.ResourceManager
 *  net.minecraft.server.packs.resources.ResourceManagerReloadListener
 *  net.minecraft.server.packs.resources.ResourceProvider
 *  net.minecraftforge.client.event.RegisterClientReloadListenersEvent
 *  net.minecraftforge.client.event.RegisterGuiOverlaysEvent
 *  net.minecraftforge.client.event.RegisterKeyMappingsEvent
 *  net.minecraftforge.client.event.RegisterShadersEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  org.jetbrains.annotations.NotNull
 */
package com.lowdragmc.shimmer.forge.client;

import com.lowdragmc.shimmer.Configuration;
import com.lowdragmc.shimmer.ShimmerFields;
import com.lowdragmc.shimmer.client.ShimmerRenderTypes;
import com.lowdragmc.shimmer.client.auxiliaryScreen.Eyedropper;
import com.lowdragmc.shimmer.client.auxiliaryScreen.HsbColorWidget;
import com.lowdragmc.shimmer.client.light.LightCounter;
import com.lowdragmc.shimmer.client.light.LightManager;
import com.lowdragmc.shimmer.client.model.ShimmerMetadataSection;
import com.lowdragmc.shimmer.client.postprocessing.PostProcessing;
import com.lowdragmc.shimmer.client.shader.ReloadShaderManager;
import com.lowdragmc.shimmer.client.shader.RenderUtils;
import com.lowdragmc.shimmer.client.shader.ShaderSSBO;
import com.lowdragmc.shimmer.comp.iris.ShaderpackInjections;
import com.lowdragmc.shimmer.forge.CommonProxy;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.RegisterShadersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import org.jetbrains.annotations.NotNull;

public class ClientProxy
extends CommonProxy
implements ResourceManagerReloadListener {
    public ClientProxy() {
        LightManager.injectShaders();
        PostProcessing.injectShaders();
        ShaderpackInjections.injectShaders();
    }

    @SubscribeEvent
    public void shaderRegistry(RegisterShadersEvent event) {
        ResourceProvider resourceProvider = event.getResourceProvider();
        try {
            event.registerShader(ReloadShaderManager.backupNewShaderInstance(resourceProvider, new ResourceLocation("shimmer", "fast_blit"), DefaultVertexFormat.f_85814_), shaderInstance -> {
                RenderUtils.blitShader = shaderInstance;
            });
            event.registerShader(ReloadShaderManager.backupNewShaderInstance(resourceProvider, new ResourceLocation("shimmer", "rendertype_armor_cutout_no_cull"), DefaultVertexFormat.f_85812_), shaderInstance -> {
                ShimmerRenderTypes.EmissiveArmorRenderType.emissiveArmorGlintShader = shaderInstance;
            });
            event.registerShader(ReloadShaderManager.backupNewShaderInstance(resourceProvider, new ResourceLocation("shimmer", "hsb_block"), HsbColorWidget.HSB_VERTEX_FORMAT), shaderInstance -> {
                HsbColorWidget.hsbShader = shaderInstance;
            });
            if (ShaderSSBO.support()) {
                event.registerShader(ReloadShaderManager.backupNewShaderInstance(resourceProvider, new ResourceLocation("shimmer", "pick_color"), DefaultVertexFormat.f_85814_), Eyedropper.ShaderStorageBufferObject::setShader);
            }
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @SubscribeEvent
    public void registerReloadableResourceManager(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener((PreparableReloadListener)this);
    }

    public void m_6213_(@NotNull ResourceManager resourceManager) {
        Configuration.load();
        LightManager.INSTANCE.loadConfig();
        PostProcessing.loadConfig();
        ShimmerMetadataSection.onResourceManagerReload();
        LightManager.onResourceManagerReload();
        ShimmerMetadataSection.clearCache();
        for (PostProcessing postProcessing : PostProcessing.values()) {
            postProcessing.m_6213_(resourceManager);
        }
    }

    @SubscribeEvent
    public void registerKeyBinding(RegisterKeyMappingsEvent event) {
        event.register(ShimmerFields.recordScreenColor);
    }

    @SubscribeEvent
    public void registerOverlay(RegisterGuiOverlaysEvent event) {
        event.registerBelowAll("screen_color_pick_overly", (forgeGui, guiGraphics, partialTick, screenWidth, screenHeight) -> Eyedropper.update(guiGraphics));
        event.registerBelowAll("screen_shimmer_light_counter", (forgeGui, guiGraphics, partialTick, screenWidth, screenHeight) -> LightCounter.Render.update(guiGraphics));
    }
}

