/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.irisshaders.iris.gl.buffer.ShaderStorageBuffer
 *  net.irisshaders.iris.gl.buffer.ShaderStorageBufferHolder
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.lowdragmc.shimmer.forge.core.mixins.oculus;

import com.lowdragmc.shimmer.comp.iris.IrisHandle;
import net.irisshaders.iris.gl.buffer.ShaderStorageBuffer;
import net.irisshaders.iris.gl.buffer.ShaderStorageBufferHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ShaderStorageBufferHolder.class}, remap=false)
public abstract class ShaderStorageBufferHolderMixin {
    @Shadow
    private boolean destroyed;
    @Shadow
    private ShaderStorageBuffer[] buffers;

    @Inject(method={"setupBuffers"}, at={@At(value="TAIL")})
    private void updateIrisHandle(CallbackInfo ci) {
        if (!this.destroyed) {
            IrisHandle.INSTANCE.updateInfo(this.buffers);
        }
    }

    @Inject(method={"destroyBuffers"}, at={@At(value="TAIL")})
    private void destroy(CallbackInfo ci) {
        IrisHandle.INSTANCE.onSSBODestroyed();
    }
}

