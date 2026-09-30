/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.ExtraCodecs$TagOrElementLocation
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 */
package org.embeddedt.modernfix.forge.mixin.perf.tag_id_caching;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={ExtraCodecs.TagOrElementLocation.class})
public class TagOrElementLocationMixin {
    @Shadow
    @Final
    private boolean f_216196_;
    @Shadow
    @Final
    private ResourceLocation f_216195_;
    private String cachedDecoratedId;

    @Overwrite
    private String m_216202_() {
        Object id = this.cachedDecoratedId;
        if (id == null) {
            this.cachedDecoratedId = id = this.f_216196_ ? "#" + String.valueOf(this.f_216195_) : this.f_216195_.toString();
        }
        return id;
    }
}

