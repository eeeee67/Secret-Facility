/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase
 *  net.minecraft.world.level.block.state.BlockState
 */
package org.embeddedt.modernfix.blockstate;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.embeddedt.modernfix.duck.IBlockState;

public class BlockStateCacheHandler {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void rebuildParallel(boolean force) {
        Class<BlockBehaviour.BlockStateBase> clazz = BlockBehaviour.BlockStateBase.class;
        synchronized (BlockBehaviour.BlockStateBase.class) {
            for (BlockState blockState : Block.f_49791_) {
                ((IBlockState)blockState).clearCache();
            }
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return;
        }
    }
}

