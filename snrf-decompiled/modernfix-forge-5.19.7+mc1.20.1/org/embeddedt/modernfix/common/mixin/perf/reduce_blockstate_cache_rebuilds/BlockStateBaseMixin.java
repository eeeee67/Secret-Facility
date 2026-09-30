/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.mojang.serialization.MapCodec
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase
 *  net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase$Cache
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateHolder
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.level.material.Fluids
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package org.embeddedt.modernfix.common.mixin.perf.reduce_blockstate_cache_rebuilds;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.embeddedt.modernfix.duck.IBlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={BlockBehaviour.BlockStateBase.class})
public abstract class BlockStateBaseMixin
extends StateHolder<Block, BlockState>
implements IBlockState {
    private static final FluidState MFIX$VANILLA_DEFAULT_FLUID = Fluids.f_76191_.m_76145_();
    @Shadow
    private BlockBehaviour.BlockStateBase.Cache f_60593_;
    @Shadow
    private FluidState f_243896_;
    @Shadow
    private boolean f_244227_;
    @Shadow
    @Deprecated
    private boolean f_279551_;
    private volatile boolean cacheInvalid = false;
    private static boolean buildingCache = false;

    protected BlockStateBaseMixin(Block object, ImmutableMap<Property<?>, Comparable<?>> immutableMap, MapCodec<BlockState> mapCodec) {
        super((Object)object, immutableMap, mapCodec);
    }

    @Shadow
    public abstract void m_60611_();

    @Shadow
    protected abstract BlockState m_7160_();

    @Override
    public void clearCache() {
        this.cacheInvalid = true;
    }

    @Override
    public boolean isCacheInvalid() {
        return this.cacheInvalid;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void mfix$generateCache() {
        if (!this.cacheInvalid) return;
        Class<BlockBehaviour.BlockStateBase> clazz = BlockBehaviour.BlockStateBase.class;
        synchronized (BlockBehaviour.BlockStateBase.class) {
            if (!this.cacheInvalid || buildingCache) return;
            buildingCache = true;
            try {
                this.m_60611_();
                this.cacheInvalid = false;
            }
            finally {
                buildingCache = false;
            }
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return;
        }
    }

    @Redirect(method={"*"}, at=@At(value="FIELD", opcode=180, target="Lnet/minecraft/world/level/block/state/BlockBehaviour$BlockStateBase;cache:Lnet/minecraft/world/level/block/state/BlockBehaviour$BlockStateBase$Cache;", ordinal=0))
    private BlockBehaviour.BlockStateBase.Cache dynamicCacheGen(BlockBehaviour.BlockStateBase base) {
        this.mfix$generateCache();
        return this.f_60593_;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Redirect(method={"*"}, at=@At(value="FIELD", opcode=180, target="Lnet/minecraft/world/level/block/state/BlockBehaviour$BlockStateBase;fluidState:Lnet/minecraft/world/level/material/FluidState;", ordinal=0), require=0)
    private FluidState genCacheBeforeGettingFluid(BlockBehaviour.BlockStateBase base) {
        if (!this.cacheInvalid || this.f_243896_ != MFIX$VANILLA_DEFAULT_FLUID) return this.f_243896_;
        Class<BlockBehaviour.BlockStateBase> clazz = BlockBehaviour.BlockStateBase.class;
        synchronized (BlockBehaviour.BlockStateBase.class) {
            if (buildingCache) return this.f_243896_;
            buildingCache = true;
            try {
                this.f_243896_ = ((Block)this.f_61112_).m_5888_(this.m_7160_());
            }
            finally {
                buildingCache = false;
            }
            // ** MonitorExit[var2_2] (shouldn't be in output)
            return this.f_243896_;
        }
    }

    @Redirect(method={"*"}, at=@At(value="FIELD", opcode=180, target="Lnet/minecraft/world/level/block/state/BlockBehaviour$BlockStateBase;isRandomlyTicking:Z", ordinal=0))
    private boolean genCacheBeforeGettingTicking(BlockBehaviour.BlockStateBase base) {
        if (this.cacheInvalid) {
            return ((Block)this.f_61112_).m_6724_(this.m_7160_());
        }
        return this.f_244227_;
    }

    @Redirect(method={"*"}, at=@At(value="FIELD", opcode=180, target="Lnet/minecraft/world/level/block/state/BlockBehaviour$BlockStateBase;legacySolid:Z", ordinal=0))
    private boolean genCacheBeforeCheckingSolid(BlockBehaviour.BlockStateBase base) {
        this.mfix$generateCache();
        return this.f_279551_;
    }
}

