/*
 * Decompiled with CFR 0.152.
 */
package org.embeddedt.modernfix.platform;

import java.lang.reflect.Constructor;
import org.embeddedt.modernfix.platform.ModernFixPlatformHooks;

class PlatformHookLoader {
    PlatformHookLoader() {
    }

    static ModernFixPlatformHooks findInstance() {
        String[] locations;
        for (String location : locations = new String[]{"forge", "fabric"}) {
            try {
                Class<?> clz = Class.forName("org.embeddedt.modernfix.platform." + location + ".ModernFixPlatformHooksImpl");
                Constructor<?> constructor = clz.getConstructor(new Class[0]);
                constructor.setAccessible(true);
                return (ModernFixPlatformHooks)constructor.newInstance(new Object[0]);
            }
            catch (ClassNotFoundException clz) {
            }
            catch (ClassCastException | ReflectiveOperationException e) {
                e.printStackTrace();
            }
        }
        System.err.println("ModernFix has failed to load platform hooks. It cannot function, the game will now close");
        Runtime.getRuntime().exit(1);
        throw new AssertionError((Object)"Somehow couldn't exit");
    }
}

