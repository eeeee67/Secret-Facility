/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.railwayteam.railways.compat.tweakeroo;

import com.railwayteam.railways.Railways;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class TweakerooCompat {
    private static final MethodHandles.Lookup lookup = MethodHandles.lookup();

    public static <T extends Enum<T>> boolean inFreecam() {
        try {
            Class<?> clazz = Class.forName("fi.dy.masa.tweakeroo.config.FeatureToggle");
            if (!clazz.isEnum()) {
                return false;
            }
            Object tweakFreeCameraEnum = Enum.valueOf(clazz, "TWEAK_FREE_CAMERA");
            MethodType methodType = MethodType.methodType(Boolean.TYPE);
            MethodHandle getBooleanValue = lookup.findVirtual(tweakFreeCameraEnum.getClass(), "getBooleanValue", methodType);
            return getBooleanValue.invoke((Enum)tweakFreeCameraEnum);
        }
        catch (Throwable e) {
            Railways.LOGGER.error(e.toString());
            return false;
        }
    }
}

