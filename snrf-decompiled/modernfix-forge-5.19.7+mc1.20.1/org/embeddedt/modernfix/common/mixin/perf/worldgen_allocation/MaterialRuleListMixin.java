/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.levelgen.DensityFunction$FunctionContext
 *  net.minecraft.world.level.levelgen.NoiseChunk$BlockStateFiller
 *  net.minecraft.world.level.levelgen.material.MaterialRuleList
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 */
package org.embeddedt.modernfix.common.mixin.perf.worldgen_allocation;

import java.util.List;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.material.MaterialRuleList;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={MaterialRuleList.class}, priority=100)
public class MaterialRuleListMixin {
    @Shadow
    @Final
    private List<NoiseChunk.BlockStateFiller> f_191545_;

    @Overwrite
    @Nullable
    public BlockState m_207387_(DensityFunction.FunctionContext arg) {
        BlockState state = null;
        int s = this.f_191545_.size();
        for (int i = 0; state == null && i < s; ++i) {
            NoiseChunk.BlockStateFiller blockStateFiller = this.f_191545_.get(i);
            state = blockStateFiller.m_207387_(arg);
        }
        return state;
    }
}

