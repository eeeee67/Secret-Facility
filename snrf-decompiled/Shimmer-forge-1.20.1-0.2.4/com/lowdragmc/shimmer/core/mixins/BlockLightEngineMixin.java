/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.chunk.LightChunkGetter
 *  net.minecraft.world.level.lighting.BlockLightEngine
 *  net.minecraft.world.level.lighting.LayerLightSectionStorage
 *  net.minecraft.world.level.lighting.LightEngine
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.lowdragmc.shimmer.core.mixins;

import com.lowdragmc.shimmer.client.light.LightManager;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LightChunkGetter;
import net.minecraft.world.level.lighting.BlockLightEngine;
import net.minecraft.world.level.lighting.LayerLightSectionStorage;
import net.minecraft.world.level.lighting.LightEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={BlockLightEngine.class})
public abstract class BlockLightEngineMixin
extends LightEngine {
    protected BlockLightEngineMixin(LightChunkGetter lightChunkGetter, LayerLightSectionStorage layerLightSectionStorage) {
        super(lightChunkGetter, layerLightSectionStorage);
        throw new RuntimeException("mixin class's constructor will ne be invoked");
    }

    @Inject(method={"getEmission"}, at={@At(value="HEAD")}, cancellable=true)
    private void shimmer$injectBlockLight(long pos, BlockState state, CallbackInfoReturnable<Integer> cir) {
        BlockPos blockPos = BlockPos.m_122022_((long)pos);
        int light = LightManager.INSTANCE.getLight(state, blockPos);
        if (light > 0) {
            cir.setReturnValue((Object)light);
        }
    }
}

