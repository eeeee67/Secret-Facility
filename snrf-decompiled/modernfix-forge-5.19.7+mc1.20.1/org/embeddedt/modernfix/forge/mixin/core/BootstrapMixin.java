/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.Bootstrap
 *  net.minecraftforge.network.NetworkConstants
 *  org.slf4j.Logger
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.embeddedt.modernfix.forge.mixin.core;

import java.lang.management.ManagementFactory;
import net.minecraft.server.Bootstrap;
import net.minecraftforge.network.NetworkConstants;
import org.embeddedt.modernfix.forge.load.ModWorkManagerQueue;
import org.embeddedt.modernfix.util.TimeFormatter;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Bootstrap.class})
public class BootstrapMixin {
    @Shadow
    private static boolean f_135867_;
    @Shadow
    @Final
    private static Logger f_135868_;

    @Inject(method={"bootStrap"}, at={@At(value="HEAD")})
    private static void doModernFixBootstrap(CallbackInfo ci) {
        if (!f_135867_) {
            f_135868_.info("ModernFix reached bootstrap stage ({} after launch)", (Object)TimeFormatter.formatNanos(ManagementFactory.getRuntimeMXBean().getUptime() * 1000L * 1000L));
            ModWorkManagerQueue.replace();
        }
    }

    @Inject(method={"bootStrap"}, at={@At(value="RETURN")})
    private static void doClassloadHack(CallbackInfo ci) {
        NetworkConstants.init();
    }
}

