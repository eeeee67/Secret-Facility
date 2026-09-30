/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  net.minecraft.world.level.levelgen.DensityFunction
 *  net.minecraft.world.level.levelgen.NoiseChunk
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 */
package org.embeddedt.modernfix.common.mixin.perf.worldgen_allocation;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Map;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseChunk;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={NoiseChunk.class}, priority=100)
public abstract class NoiseChunkMixin {
    @Shadow
    @Final
    @Mutable
    private Map<DensityFunction, DensityFunction> f_209161_ = new Object2ObjectOpenHashMap();

    @Shadow
    protected abstract DensityFunction m_209233_(DensityFunction var1);

    @Overwrite
    protected DensityFunction m_209213_(DensityFunction unwrapped) {
        DensityFunction func = this.f_209161_.get(unwrapped);
        if (func == null) {
            func = this.m_209233_(unwrapped);
            this.f_209161_.put(unwrapped, func);
        }
        return func;
    }
}

