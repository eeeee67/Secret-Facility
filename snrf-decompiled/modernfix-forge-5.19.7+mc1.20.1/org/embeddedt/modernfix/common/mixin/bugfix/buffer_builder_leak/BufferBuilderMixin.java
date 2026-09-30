/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  org.spongepowered.asm.mixin.Dynamic
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.embeddedt.modernfix.common.mixin.bugfix.buffer_builder_leak;

import com.mojang.blaze3d.vertex.BufferBuilder;
import java.nio.ByteBuffer;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.embeddedt.modernfix.render.UnsafeBufferHelper;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={BufferBuilder.class}, priority=1500)
@ClientOnlyMixin
public class BufferBuilderMixin {
    @Shadow
    private ByteBuffer f_85648_;
    private static boolean leakReported = false;
    private boolean mfix$shouldFree = true;

    @Inject(method={"flywheel$injectForRender"}, at={@At(value="RETURN")}, remap=false, require=0)
    @Dynamic
    private void preventFree(CallbackInfo ci) {
        this.mfix$shouldFree = false;
    }

    @Inject(method={"<clinit>"}, at={@At(value="RETURN")})
    private static void initUnsafeBufferHelper(CallbackInfo ci) {
        UnsafeBufferHelper.init();
    }

    protected void finalize() throws Throwable {
        try {
            ByteBuffer buf = this.f_85648_;
            if (buf != null && this.mfix$shouldFree) {
                if (!leakReported) {
                    leakReported = true;
                    ModernFix.LOGGER.warn("One or more BufferBuilders have been leaked, ModernFix will attempt to correct this.");
                }
                UnsafeBufferHelper.free(buf);
                this.f_85648_ = null;
            }
        }
        finally {
            super.finalize();
        }
    }
}

