/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.world.level.chunk.PalettedContainer
 *  net.minecraft.world.level.chunk.PalettedContainer$Data
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package org.embeddedt.modernfix.common.mixin.perf.compact_bit_storage;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.chunk.PalettedContainer;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={PalettedContainer.class})
public abstract class PalettedContainerMixin<T> {
    @Shadow
    private volatile PalettedContainer.Data<T> f_188032_;

    @Shadow
    protected abstract PalettedContainer.Data<T> m_188051_(@Nullable PalettedContainer.Data<T> var1, int var2);

    @Inject(method={"read(Lnet/minecraft/network/FriendlyByteBuf;)V"}, at={@At(value="FIELD", target="Lnet/minecraft/world/level/chunk/PalettedContainer;data:Lnet/minecraft/world/level/chunk/PalettedContainer$Data;", opcode=181, shift=At.Shift.AFTER)}, locals=LocalCapture.CAPTURE_FAILHARD)
    private void validateData(FriendlyByteBuf buffer, CallbackInfo ci, int i) {
        if (i <= 1) {
            return;
        }
        long[] storArray = this.f_188032_.f_188101_().m_13513_();
        boolean empty = true;
        for (long l : storArray) {
            if (l == 0L) continue;
            empty = false;
            break;
        }
        if (empty && storArray.length > 0) {
            Object value = this.f_188032_.f_188102_().m_5795_(0);
            this.f_188032_ = this.m_188051_(null, 0);
            this.f_188032_.f_188102_().m_6796_(value);
        }
    }
}

