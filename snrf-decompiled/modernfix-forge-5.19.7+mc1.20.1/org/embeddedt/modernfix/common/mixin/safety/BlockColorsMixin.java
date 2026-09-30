/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.color.block.BlockColors
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.embeddedt.modernfix.common.mixin.safety;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.client.color.block.BlockColors;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={BlockColors.class}, priority=700)
@ClientOnlyMixin
public class BlockColorsMixin {
    private Lock mapLock = new ReentrantLock();

    @Inject(method={"register"}, at={@At(value="HEAD")})
    private void lockMapBeforeAccess(CallbackInfo ci) {
        this.mapLock.lock();
    }

    @Inject(method={"register"}, at={@At(value="TAIL")})
    private void unlockMap(CallbackInfo ci) {
        this.mapLock.unlock();
    }
}

