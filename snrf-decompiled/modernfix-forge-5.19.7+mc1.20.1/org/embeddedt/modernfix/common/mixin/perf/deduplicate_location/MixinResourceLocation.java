/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.embeddedt.modernfix.common.mixin.perf.deduplicate_location;

import net.minecraft.resources.ResourceLocation;
import org.embeddedt.modernfix.dedup.IdentifierCaches;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ResourceLocation.class})
public class MixinResourceLocation {
    @Mutable
    @Shadow
    @Final
    protected String f_135804_;
    @Mutable
    @Shadow
    @Final
    protected String f_135805_;

    @Inject(method={"<init>([Ljava/lang/String;)V"}, at={@At(value="RETURN")})
    private void reinit(String[] id, CallbackInfo ci) {
        this.f_135804_ = IdentifierCaches.NAMESPACES.deduplicate(this.f_135804_);
        this.f_135805_ = IdentifierCaches.PATH.deduplicate(this.f_135805_);
    }
}

