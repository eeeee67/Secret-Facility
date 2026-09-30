/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Pseudo
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.embeddedt.modernfix.forge.mixin.bugfix.unsafe_modded_shape_caches;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.annotation.RequiresMod;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets={"com/refinedmods/refinedstorage/block/shape/ShapeCache"}, remap=false)
@RequiresMod(value="refinedstorage")
public class ShapeCacheRSMixin {
    @Shadow
    @Final
    @Mutable
    private static final Map CACHE = new ConcurrentHashMap();

    @Inject(method={"<clinit>"}, at={@At(value="RETURN")})
    private static void mfix$notify(CallbackInfo ci) {
        ModernFix.LOGGER.info("Made Refined Storage shape cache map thread-safe");
    }
}

