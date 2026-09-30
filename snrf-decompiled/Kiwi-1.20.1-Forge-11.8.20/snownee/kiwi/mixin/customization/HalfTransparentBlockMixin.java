/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.HalfTransparentBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package snownee.kiwi.mixin.customization;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import snownee.kiwi.customization.CustomizationHooks;
import snownee.kiwi.customization.block.KBlockSettings;

@Mixin(value={HalfTransparentBlock.class})
public abstract class HalfTransparentBlockMixin {
    @Inject(method={"skipRendering"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$skipRendering(BlockState pState, BlockState pAdjacentBlockState, Direction pSide, CallbackInfoReturnable<Boolean> cir) {
        KBlockSettings settings = KBlockSettings.of(this);
        if (settings != null && settings.glassType != null) {
            cir.setReturnValue((Object)CustomizationHooks.skipGlassRendering(pState, pAdjacentBlockState, pSide));
        }
        if ((settings = KBlockSettings.of(pAdjacentBlockState.m_60734_())) != null && settings.glassType != null && pAdjacentBlockState.m_60719_(pState, pSide.m_122424_())) {
            cir.setReturnValue((Object)true);
        }
    }
}

