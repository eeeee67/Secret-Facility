/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Holder
 *  net.minecraft.world.level.biome.Biome
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 */
package org.embeddedt.modernfix.common.mixin.perf.worldgen_allocation;

import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import org.embeddedt.modernfix.world.gen.PositionalBiomeGetter;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(targets={"net/minecraft/world/level/levelgen/SurfaceRules$Context"}, priority=100)
public class SurfaceRulesContextMixin {
    @Shadow
    private long f_189553_;
    @Shadow
    private int f_189557_;
    @Shadow
    private int f_189558_;
    @Shadow
    private int f_189559_;
    @Shadow
    private int f_189560_;
    @Shadow
    private Supplier<Holder<Biome>> f_189555_;
    @Shadow
    @Final
    private Function<BlockPos, Holder<Biome>> f_189542_;
    @Shadow
    @Final
    private BlockPos.MutableBlockPos f_189554_;

    @Overwrite
    protected void m_189576_(int stoneDepthAbove, int stoneDepthBelow, int waterHeight, int blockX, int blockY, int blockZ) {
        ++this.f_189553_;
        PositionalBiomeGetter getter = this.f_189555_;
        if (getter == null) {
            this.f_189555_ = getter = new PositionalBiomeGetter(this.f_189542_, this.f_189554_);
        }
        ((PositionalBiomeGetter)getter).update(blockX, blockY, blockZ);
        this.f_189557_ = blockY;
        this.f_189558_ = waterHeight;
        this.f_189559_ = stoneDepthBelow;
        this.f_189560_ = stoneDepthAbove;
    }
}

