/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.block.IBE
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.github.talrey.createdeco;

import com.github.talrey.createdeco.forge.LoaderUtilImpl;
import com.simibubi.create.foundation.block.IBE;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class LoaderUtil {
    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static int getSignal(IBE<?> be, BlockState pState, Level pLevel, BlockPos pPos) {
        void var3_3;
        void var2_2;
        void var1_1;
        return LoaderUtilImpl.getSignal(be, (BlockState)var1_1, (Level)var2_2, (BlockPos)var3_3);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static boolean checkPlacingNbt(BlockPlaceContext ctx) {
        return LoaderUtilImpl.checkPlacingNbt(ctx);
    }
}

