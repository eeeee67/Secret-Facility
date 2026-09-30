/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.block.model.multipart.MultiPart
 *  net.minecraft.resources.ResourceLocation
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.embeddedt.modernfix.common.mixin.perf.cache_model_materials;

import java.util.Collection;
import net.minecraft.client.renderer.block.model.multipart.MultiPart;
import net.minecraft.resources.ResourceLocation;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={MultiPart.class})
@ClientOnlyMixin
public class MultipartMixin {
    private Collection<ResourceLocation> dependencyCache = null;

    @Inject(method={"getDependencies"}, at={@At(value="HEAD")}, cancellable=true)
    private void useDependencyCache(CallbackInfoReturnable<Collection<ResourceLocation>> cir) {
        if (this.dependencyCache != null) {
            cir.setReturnValue(this.dependencyCache);
        }
    }

    @Inject(method={"getDependencies"}, at={@At(value="RETURN")})
    private void storeDependencyCache(CallbackInfoReturnable<Collection<ResourceLocation>> cir) {
        if (this.dependencyCache == null) {
            this.dependencyCache = (Collection)cir.getReturnValue();
        }
    }
}

