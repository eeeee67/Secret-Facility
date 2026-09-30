/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagEntry
 *  net.minecraft.util.ExtraCodecs$TagOrElementLocation
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 */
package org.embeddedt.modernfix.forge.mixin.perf.tag_id_caching;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagEntry;
import net.minecraft.util.ExtraCodecs;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={TagEntry.class})
public class TagEntryMixin {
    @Shadow
    @Final
    private boolean f_215914_;
    @Shadow
    @Final
    private ResourceLocation f_215913_;
    private ExtraCodecs.TagOrElementLocation cachedLoc;

    @Overwrite
    private ExtraCodecs.TagOrElementLocation m_215924_() {
        ExtraCodecs.TagOrElementLocation loc = this.cachedLoc;
        if (loc == null) {
            this.cachedLoc = loc = new ExtraCodecs.TagOrElementLocation(this.f_215913_, this.f_215914_);
        }
        return loc;
    }
}

