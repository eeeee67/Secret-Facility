/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.client.resources.model.ModelBakery
 *  net.minecraft.client.resources.model.ModelBakery$BakedCacheKey
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.embeddedt.modernfix.forge.mixin.perf.dynamic_resources.ctm;

import java.util.Map;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ModelBakery.class})
@ClientOnlyMixin
public interface CTMModelBakeryAccessor {
    @Accessor(value="bakedCache")
    public Map<ModelBakery.BakedCacheKey, BakedModel> mfix$getBakedCache();
}

