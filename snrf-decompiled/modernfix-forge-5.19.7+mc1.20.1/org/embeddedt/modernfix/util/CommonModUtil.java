/*
 * Decompiled with CFR 0.152.
 */
package org.embeddedt.modernfix.util;

import org.embeddedt.modernfix.core.ModernFixMixinPlugin;

public class CommonModUtil {
    public static void runWithoutCrash(SafeRunnable r, String errorMsg) {
        try {
            r.run();
        }
        catch (Throwable e) {
            ModernFixMixinPlugin.instance.logger.error(errorMsg, e);
        }
    }

    @FunctionalInterface
    public static interface SafeRunnable {
        public void run() throws Throwable;
    }
}

