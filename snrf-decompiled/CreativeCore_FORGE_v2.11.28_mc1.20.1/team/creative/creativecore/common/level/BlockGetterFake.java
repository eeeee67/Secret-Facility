/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.FluidState
 */
package team.creative.creativecore.common.level;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;

public class BlockGetterFake
implements BlockGetter {
    public BlockGetter parent;
    public BlockPos pos;
    public BlockState fakeState;

    public void set(BlockGetter world, BlockPos pos, BlockState fakeState) {
        this.parent = world;
        this.pos = pos;
        this.fakeState = fakeState;
    }

    public BlockEntity m_7702_(BlockPos pos) {
        if (pos.equals((Object)this.pos)) {
            return null;
        }
        return this.parent.m_7702_(pos);
    }

    public BlockState m_8055_(BlockPos pos) {
        if (pos.equals((Object)this.pos)) {
            return this.fakeState;
        }
        return this.parent.m_8055_(pos);
    }

    public FluidState m_6425_(BlockPos pos) {
        if (pos.equals((Object)this.pos)) {
            return null;
        }
        return this.parent.m_6425_(pos);
    }

    public int m_141928_() {
        return this.parent.m_141928_();
    }

    public int m_141937_() {
        return this.parent.m_141937_();
    }
}

