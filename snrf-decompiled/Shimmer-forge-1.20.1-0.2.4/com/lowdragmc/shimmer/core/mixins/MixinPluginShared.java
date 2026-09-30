/*
 * Decompiled with CFR 0.152.
 */
package com.lowdragmc.shimmer.core.mixins;

import com.lowdragmc.shimmer.ShimmerConstants;
import java.lang.module.Configuration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

public interface MixinPluginShared {
    public static final boolean IS_OPT_LOAD = MixinPluginShared.doUnderOptifine(MixinPluginShared.isClassFound("optifine.OptiFineTranformationService") || MixinPluginShared.checkOptifine());
    public static final boolean IS_DASH_LOADER = MixinPluginShared.isClassFound("dev.quantumfusion.dashloader.mixin.MixinPlugin");
    public static final boolean IS_SODIUM_LOAD;
    public static final boolean IS_RUBIDIUM_LOAD;
    public static final boolean IS_IRIS_LOAD;
    public static final boolean IS_OCULUS_LOAD;

    public static boolean isClassFound(String className) {
        try {
            Class.forName(className, false, Thread.currentThread().getContextClassLoader());
            ShimmerConstants.LOGGER.debug("find class {}", (Object)className);
            return true;
        }
        catch (ClassNotFoundException e) {
            ShimmerConstants.LOGGER.debug("can't find class {}", (Object)className);
            return false;
        }
    }

    private static boolean checkOptifine() {
        try {
            ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
            if (Objects.equals(classLoader.getName(), "TRANSFORMER")) {
                try {
                    Class<?> fmlLoaderClass = Class.forName("net.minecraftforge.fml.loading.FMLLoader");
                    Method getGameLayerMethod = fmlLoaderClass.getMethod("getGameLayer", new Class[0]);
                    Object gameLayer = getGameLayerMethod.invoke(null, new Object[0]);
                    Method configurationMethod = gameLayer.getClass().getMethod("configuration", new Class[0]);
                    Configuration configuration = (Configuration)configurationMethod.invoke(gameLayer, new Object[0]);
                    return configuration.toString().contains("optifine");
                }
                catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                    ShimmerConstants.LOGGER.catching((Throwable)e);
                    return MixinPluginShared.isClassFound("optifine.Installer");
                }
            }
        }
        catch (Exception e) {
            ShimmerConstants.LOGGER.catching((Throwable)e);
        }
        return false;
    }

    private static boolean doUnderOptifine(boolean underOptifine) {
        if (underOptifine) {
            ShimmerConstants.LOGGER.error("detect shimmer is running under optifine, all the functions are disabled, consider just remove shimmer");
        }
        return underOptifine;
    }

    static {
        IS_RUBIDIUM_LOAD = IS_SODIUM_LOAD = MixinPluginShared.isClassFound("me.jellysquid.mods.sodium.mixin.SodiumMixinPlugin");
        IS_OCULUS_LOAD = IS_IRIS_LOAD = MixinPluginShared.isClassFound("net.coderbot.iris.compat.sodium.mixin.IrisSodiumCompatMixinPlugin");
    }
}

