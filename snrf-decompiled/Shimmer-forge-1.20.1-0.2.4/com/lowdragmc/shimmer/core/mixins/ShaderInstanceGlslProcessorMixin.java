/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 */
package com.lowdragmc.shimmer.core.mixins;

import com.lowdragmc.shimmer.core.IGlslProcessor;
import java.util.Set;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(targets={"net.minecraft.client.renderer.ShaderInstance$1"})
public class ShaderInstanceGlslProcessorMixin
implements IGlslProcessor {
    @Final
    @Shadow
    private Set<String> f_173369_;

    @Override
    public void shimmer$clearImportedPathRecord() {
        this.f_173369_.clear();
    }
}

