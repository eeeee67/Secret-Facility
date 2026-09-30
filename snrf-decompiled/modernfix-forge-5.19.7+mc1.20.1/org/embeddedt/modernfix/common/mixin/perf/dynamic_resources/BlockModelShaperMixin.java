/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.block.BlockModelShaper
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.client.resources.model.ModelManager
 *  net.minecraft.client.resources.model.ModelResourceLocation
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.embeddedt.modernfix.common.mixin.perf.dynamic_resources;

import java.util.Map;
import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.embeddedt.modernfix.duck.IModelHoldingBlockState;
import org.embeddedt.modernfix.dynamicresources.ModelLocationCache;
import org.embeddedt.modernfix.util.DynamicOverridableMap;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={BlockModelShaper.class})
@ClientOnlyMixin
public class BlockModelShaperMixin {
    @Shadow
    @Final
    private ModelManager f_110878_;
    @Shadow
    private Map<BlockState, BakedModel> f_110877_;

    @Inject(method={"<init>", "replaceCache"}, at={@At(value="RETURN")})
    private void replaceModelMap(CallbackInfo ci) {
        this.f_110877_ = new DynamicOverridableMap<BlockState, BakedModel>(state -> this.f_110878_.m_119422_(ModelLocationCache.get(state)));
        for (Block block : BuiltInRegistries.f_256975_) {
            for (BlockState state2 : block.m_49965_().m_61056_()) {
                if (!(state2 instanceof IModelHoldingBlockState)) continue;
                IModelHoldingBlockState modelHolder = (IModelHoldingBlockState)state2;
                modelHolder.mfix$setModel(null);
            }
        }
    }

    private BakedModel cacheBlockModel(BlockState state) {
        BakedModel model;
        ModelResourceLocation mrl = ModelLocationCache.get(state);
        BakedModel bakedModel = model = mrl == null ? null : this.f_110878_.m_119422_(mrl);
        if (model == null) {
            model = this.f_110878_.m_119409_();
        }
        return model;
    }

    @Overwrite
    public BakedModel m_110893_(BlockState state) {
        if (state instanceof IModelHoldingBlockState) {
            IModelHoldingBlockState modelHolder = (IModelHoldingBlockState)state;
            BakedModel model = modelHolder.mfix$getModel();
            if (model != null) {
                return model;
            }
            model = this.cacheBlockModel(state);
            modelHolder.mfix$setModel(model);
            return model;
        }
        return this.cacheBlockModel(state);
    }
}

