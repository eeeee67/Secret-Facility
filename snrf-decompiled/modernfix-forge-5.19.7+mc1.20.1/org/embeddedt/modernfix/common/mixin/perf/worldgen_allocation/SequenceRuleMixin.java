/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.levelgen.SurfaceRules$SequenceRule
 *  net.minecraft.world.level.levelgen.SurfaceRules$SurfaceRule
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 */
package org.embeddedt.modernfix.common.mixin.perf.worldgen_allocation;

import java.util.List;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={SurfaceRules.SequenceRule.class}, priority=100)
public class SequenceRuleMixin {
    @Shadow
    @Final
    private List<SurfaceRules.SurfaceRule> f_189685_;

    @Overwrite
    public BlockState m_183550_(int x, int y, int z) {
        int s = this.f_189685_.size();
        for (int i = 0; i < s; ++i) {
            BlockState state = this.f_189685_.get(i).m_183550_(x, y, z);
            if (state == null) continue;
            return state;
        }
        return null;
    }
}

