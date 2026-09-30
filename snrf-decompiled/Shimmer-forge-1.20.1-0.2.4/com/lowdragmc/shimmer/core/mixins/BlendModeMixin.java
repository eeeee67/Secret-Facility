/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.shaders.BlendMode
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.lowdragmc.shimmer.core.mixins;

import com.mojang.blaze3d.shaders.BlendMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={BlendMode.class})
public interface BlendModeMixin {
    @Accessor
    public static void setLastApplied(BlendMode mode) {
    }

    @Accessor
    public static BlendMode getLastApplied() {
        return null;
    }
}

