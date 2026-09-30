/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.jellysquid.mods.sodium.client.render.SodiumWorldRenderer
 *  me.jellysquid.mods.sodium.client.render.chunk.RenderSection
 *  me.jellysquid.mods.sodium.client.render.chunk.RenderSectionManager
 *  me.jellysquid.mods.sodium.client.render.chunk.lists.ChunkRenderList
 *  me.jellysquid.mods.sodium.client.render.chunk.region.RenderRegion
 *  me.jellysquid.mods.sodium.client.render.viewport.Viewport
 *  me.jellysquid.mods.sodium.client.util.iterator.ByteIterator
 *  net.minecraft.client.Camera
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.lowdragmc.shimmer.forge.core.mixins.rubidium;

import com.lowdragmc.shimmer.client.light.ColorPointLight;
import com.lowdragmc.shimmer.client.light.LightManager;
import com.lowdragmc.shimmer.core.IRenderChunk;
import com.lowdragmc.shimmer.forge.core.mixins.rubidium.RenderSectionManagerAccessor;
import java.nio.FloatBuffer;
import java.util.Iterator;
import me.jellysquid.mods.sodium.client.render.SodiumWorldRenderer;
import me.jellysquid.mods.sodium.client.render.chunk.RenderSection;
import me.jellysquid.mods.sodium.client.render.chunk.RenderSectionManager;
import me.jellysquid.mods.sodium.client.render.chunk.lists.ChunkRenderList;
import me.jellysquid.mods.sodium.client.render.chunk.region.RenderRegion;
import me.jellysquid.mods.sodium.client.render.viewport.Viewport;
import me.jellysquid.mods.sodium.client.util.iterator.ByteIterator;
import net.minecraft.client.Camera;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={SodiumWorldRenderer.class})
public abstract class SodiumWorldRendererMixin {
    @Shadow(remap=false)
    private RenderSectionManager renderSectionManager;

    @Inject(method={"setupTerrain"}, at={@At(value="HEAD")}, remap=false)
    private void injectCompilePre(Camera camera, Viewport viewport, int frame, boolean spectator, boolean updateChunksImmediately, CallbackInfo ci) {
        Vec3 position = camera.m_90583_();
        int blockLightSize = 0;
        int left = LightManager.INSTANCE.leftBlockLightCount();
        FloatBuffer buffer = LightManager.INSTANCE.getBuffer();
        buffer.clear();
        Iterator chunkrenderListIterator = ((RenderSectionManagerAccessor)this.renderSectionManager).getRenderLists().iterator();
        block0: while (chunkrenderListIterator.hasNext() && left > blockLightSize) {
            ChunkRenderList chunkRenderList = (ChunkRenderList)chunkrenderListIterator.next();
            RenderRegion region = chunkRenderList.getRegion();
            ByteIterator sectionIterator = chunkRenderList.sectionsWithGeometryIterator(false);
            if (sectionIterator == null) continue;
            block1: while (sectionIterator.hasNext()) {
                RenderSection section = region.getSection(sectionIterator.nextByteAsInt());
                if (section == null) continue;
                if (left <= blockLightSize) continue block0;
                if (!(section instanceof IRenderChunk)) continue;
                IRenderChunk shimmerRenderChunk = (IRenderChunk)section;
                for (ColorPointLight shimmerLight : shimmerRenderChunk.getShimmerLights()) {
                    if (left <= blockLightSize) continue block1;
                    shimmerLight.uploadBuffer(buffer);
                    ++blockLightSize;
                }
            }
        }
        LightManager.INSTANCE.renderLevelPre(blockLightSize, (float)position.f_82479_, (float)position.f_82480_, (float)position.f_82481_);
    }
}

