/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.ColorResolver
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.lighting.LevelLightEngine
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package snownee.kiwi.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.ColorResolver;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public abstract class WrappedBlockGetter
implements BlockAndTintGetter {
    protected BlockAndTintGetter delegate;

    public void setLevel(BlockAndTintGetter level) {
        this.delegate = level;
    }

    public BlockEntity m_7702_(BlockPos pos) {
        return this.delegate.m_7702_(pos);
    }

    public BlockState m_8055_(BlockPos p_180495_1_) {
        return this.delegate.m_8055_(p_180495_1_);
    }

    public FluidState m_6425_(BlockPos p_204610_1_) {
        return this.delegate.m_6425_(p_204610_1_);
    }

    @OnlyIn(value=Dist.CLIENT)
    public float m_7717_(Direction p_230487_1_, boolean p_230487_2_) {
        return this.delegate.m_7717_(p_230487_1_, p_230487_2_);
    }

    public LevelLightEngine m_5518_() {
        return this.delegate.m_5518_();
    }

    @OnlyIn(value=Dist.CLIENT)
    public int m_6171_(BlockPos pos, ColorResolver colorResolver) {
        return this.delegate.m_6171_(pos, colorResolver);
    }

    public int m_141928_() {
        return this.delegate.m_141928_();
    }

    public int m_141937_() {
        return this.delegate.m_141937_();
    }
}

