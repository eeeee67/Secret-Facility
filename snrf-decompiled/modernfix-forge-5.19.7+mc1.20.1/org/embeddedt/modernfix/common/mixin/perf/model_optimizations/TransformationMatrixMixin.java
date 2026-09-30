/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.math.Transformation
 *  org.joml.Matrix4f
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 */
package org.embeddedt.modernfix.common.mixin.perf.model_optimizations;

import com.mojang.math.Transformation;
import java.util.Objects;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={Transformation.class})
@ClientOnlyMixin
public class TransformationMatrixMixin {
    @Shadow
    @Final
    private Matrix4f f_121078_;
    private Integer cachedHashCode = null;

    @Overwrite(remap=false)
    public int hashCode() {
        int hash;
        if (this.cachedHashCode != null) {
            hash = this.cachedHashCode;
        } else {
            hash = Objects.hashCode(this.f_121078_);
            this.cachedHashCode = hash;
        }
        return hash;
    }
}

