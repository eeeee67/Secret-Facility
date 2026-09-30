/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  me.jellysquid.mods.sodium.client.render.chunk.RenderSection
 *  me.jellysquid.mods.sodium.client.render.chunk.compile.ChunkBuildContext
 *  me.jellysquid.mods.sodium.client.render.chunk.compile.ChunkBuildOutput
 *  me.jellysquid.mods.sodium.client.render.chunk.compile.tasks.ChunkBuilderMeshingTask
 *  me.jellysquid.mods.sodium.client.util.task.CancellationToken
 *  me.jellysquid.mods.sodium.client.world.WorldSlice
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.FluidState
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.lowdragmc.shimmer.forge.core.mixins.rubidium;

import com.google.common.collect.ImmutableList;
import com.lowdragmc.shimmer.client.light.ColorPointLight;
import com.lowdragmc.shimmer.client.light.LightManager;
import com.lowdragmc.shimmer.client.postprocessing.PostProcessing;
import com.lowdragmc.shimmer.core.IRenderChunk;
import java.util.List;
import me.jellysquid.mods.sodium.client.render.chunk.RenderSection;
import me.jellysquid.mods.sodium.client.render.chunk.compile.ChunkBuildContext;
import me.jellysquid.mods.sodium.client.render.chunk.compile.ChunkBuildOutput;
import me.jellysquid.mods.sodium.client.render.chunk.compile.tasks.ChunkBuilderMeshingTask;
import me.jellysquid.mods.sodium.client.util.task.CancellationToken;
import me.jellysquid.mods.sodium.client.world.WorldSlice;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ChunkBuilderMeshingTask.class})
public abstract class ChunkBuilderMeshingTaskMixin {
    @Shadow(remap=false)
    @Final
    private RenderSection render;
    @Unique
    ImmutableList.Builder<ColorPointLight> shimmer$lights;

    @Redirect(method={"execute(Lme/jellysquid/mods/sodium/client/render/chunk/compile/ChunkBuildContext;Lme/jellysquid/mods/sodium/client/util/task/CancellationToken;)Lme/jellysquid/mods/sodium/client/render/chunk/compile/ChunkBuildOutput;"}, at=@At(value="INVOKE", target="Lme/jellysquid/mods/sodium/client/world/WorldSlice;getBlockState(III)Lnet/minecraft/world/level/block/state/BlockState;"), remap=false)
    private BlockState injectChunkCompileAddLight(WorldSlice slice, int x, int y, int z) {
        BlockState blockState = slice.getBlockState(x, y, z);
        if (!blockState.m_60795_()) {
            ColorPointLight light;
            FluidState fluidState = blockState.m_60819_();
            if (LightManager.INSTANCE.isBlockHasLight(blockState.m_60734_(), fluidState) && (light = LightManager.INSTANCE.getBlockStateLight((BlockAndTintGetter)slice, new BlockPos(x, y, z), blockState, fluidState)) != null) {
                this.shimmer$lights.add((Object)light);
            }
            PostProcessing.setupBloom(blockState, fluidState);
        }
        return blockState;
    }

    @Inject(method={"execute(Lme/jellysquid/mods/sodium/client/render/chunk/compile/ChunkBuildContext;Lme/jellysquid/mods/sodium/client/util/task/CancellationToken;)Lme/jellysquid/mods/sodium/client/render/chunk/compile/ChunkBuildOutput;"}, at={@At(value="HEAD")}, remap=false)
    private void injectChunkCompilePre(ChunkBuildContext buildContext, CancellationToken cancellationToken, CallbackInfoReturnable<ChunkBuildOutput> cir) {
        this.shimmer$lights = ImmutableList.builder();
    }

    @Inject(method={"execute(Lme/jellysquid/mods/sodium/client/render/chunk/compile/ChunkBuildContext;Lme/jellysquid/mods/sodium/client/util/task/CancellationToken;)Lme/jellysquid/mods/sodium/client/render/chunk/compile/ChunkBuildOutput;"}, at={@At(value="RETURN")}, remap=false)
    private void injectChunkCompilePost(ChunkBuildContext buildContext, CancellationToken cancellationToken, CallbackInfoReturnable<ChunkBuildOutput> cir) {
        RenderSection renderSection = this.render;
        if (renderSection instanceof IRenderChunk) {
            IRenderChunk shimmerRenderChunk = (IRenderChunk)renderSection;
            shimmerRenderChunk.setShimmerLights((List<ColorPointLight>)this.shimmer$lights.build());
        }
        this.shimmer$lights = null;
        PostProcessing.cleanBloom();
    }
}

