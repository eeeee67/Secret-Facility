/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.jellysquid.mods.sodium.client.util.ModelQuadUtil
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.lowdragmc.shimmer.forge.core.mixins.rubidium;

import me.jellysquid.mods.sodium.client.util.ModelQuadUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ModelQuadUtil.class}, remap=false)
public abstract class ModelQuadUtilMixin {
    @Inject(method={"mergeBakedLight"}, at={@At(value="HEAD")}, cancellable=true, remap=false)
    private static void injectBakedLight(int packedLight, int calcLight, CallbackInfoReturnable<Integer> cir) {
        if ((calcLight & 0x10000100) != 0) {
            cir.setReturnValue((Object)calcLight);
        }
    }
}

