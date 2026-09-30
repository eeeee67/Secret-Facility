/*
 * Decompiled with CFR 0.152.
 */
package malte0811.ferritecore.util;

import malte0811.ferritecore.IPlatformHooks;

public class Constants {
    public static final String MODID = "ferritecore";
    public static final IPlatformHooks PLATFORM_HOOKS;

    static {
        try {
            Class<?> hooks = Class.forName("malte0811.ferritecore.PlatformHooks");
            PLATFORM_HOOKS = (IPlatformHooks)hooks.getConstructor(new Class[0]).newInstance(new Object[0]);
        }
        catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
}

