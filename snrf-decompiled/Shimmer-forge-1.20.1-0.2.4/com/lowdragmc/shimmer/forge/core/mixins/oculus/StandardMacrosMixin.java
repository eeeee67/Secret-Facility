/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.irisshaders.iris.gl.shader.StandardMacros
 *  net.irisshaders.iris.helpers.StringPair
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package com.lowdragmc.shimmer.forge.core.mixins.oculus;

import java.util.ArrayList;
import java.util.List;
import net.irisshaders.iris.gl.shader.StandardMacros;
import net.irisshaders.iris.helpers.StringPair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={StandardMacros.class}, remap=false)
public abstract class StandardMacrosMixin {
    @Shadow
    private static void define(List<StringPair> list, String s) {
    }

    @Inject(method={"createStandardEnvironmentDefines"}, at={@At(value="INVOKE", ordinal=1, target="Lnet/irisshaders/iris/gl/shader/StandardMacros;define(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V")}, locals=LocalCapture.CAPTURE_FAILHARD)
    private static void injectMacro(CallbackInfoReturnable<Iterable<StringPair>> cir, ArrayList<StringPair> list) {
        StandardMacrosMixin.define(list, "shimmer_installed");
    }
}

