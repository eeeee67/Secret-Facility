/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.system.MemoryUtil
 *  org.lwjgl.system.MemoryUtil$MemoryAllocator
 */
package org.embeddedt.modernfix.render;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.embeddedt.modernfix.ModernFix;
import org.lwjgl.system.MemoryUtil;
import sun.misc.Unsafe;

public class UnsafeBufferHelper {
    private static final MemoryUtil.MemoryAllocator ALLOCATOR = MemoryUtil.getAllocator((boolean)false);
    private static Unsafe UNSAFE = null;
    private static long ADDRESS = -1L;

    public static void init() {
    }

    public static void free(ByteBuffer buf) {
        if (UNSAFE != null && ADDRESS >= 0L) {
            long address = UNSAFE.getAndSetLong(buf, ADDRESS, 0L);
            if (address != 0L) {
                ALLOCATOR.free(address);
            }
        } else {
            ALLOCATOR.free(MemoryUtil.memAddress0((Buffer)buf));
        }
    }

    static {
        try {
            Field theUnsafe = Unsafe.class.getDeclaredField("theUnsafe");
            theUnsafe.setAccessible(true);
            UNSAFE = (Unsafe)theUnsafe.get(null);
            Field addressField = MemoryUtil.class.getDeclaredField("ADDRESS");
            addressField.setAccessible(true);
            ADDRESS = addressField.getLong(null);
        }
        catch (Throwable t) {
            ModernFix.LOGGER.error("Could load unsafe/buffer address", t);
        }
    }
}

