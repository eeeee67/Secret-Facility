/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 */
package org.embeddedt.modernfix.common.mixin.bugfix.chunk_deadlock;

import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.embeddedt.modernfix.chunk.SafeBlockGetter;
import org.embeddedt.modernfix.duck.ISafeBlockGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value={BlockBehaviour.BlockStateBase.class}, priority=100)
public class BlockStateBaseMixin {
    @ModifyVariable(method={"getOffset"}, at=@At(value="HEAD"), argsOnly=true, index=1)
    private BlockGetter useSafeGetter(BlockGetter g) {
        SafeBlockGetter replacement;
        if (g instanceof ISafeBlockGetter && (replacement = ((ISafeBlockGetter)g).mfix$getSafeBlockGetter()).shouldUse()) {
            return replacement;
        }
        return g;
    }
}

