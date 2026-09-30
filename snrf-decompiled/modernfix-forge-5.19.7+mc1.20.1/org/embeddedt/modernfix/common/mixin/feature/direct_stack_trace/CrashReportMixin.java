/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.CrashReport
 *  net.minecraft.CrashReportCategory
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.embeddedt.modernfix.common.mixin.feature.direct_stack_trace;

import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={CrashReport.class})
public class CrashReportMixin {
    @Shadow
    @Final
    private Throwable f_127501_;

    @Inject(method={"addCategory(Ljava/lang/String;I)Lnet/minecraft/CrashReportCategory;"}, at={@At(value="INVOKE", target="Ljava/io/PrintStream;println(Ljava/lang/String;)V")})
    private void dumpStacktrace(String s, int i, CallbackInfoReturnable<CrashReportCategory> cir) {
        new Exception("ModernFix crash stacktrace").printStackTrace();
        if (this.f_127501_ != null) {
            this.f_127501_.printStackTrace();
        }
    }
}

