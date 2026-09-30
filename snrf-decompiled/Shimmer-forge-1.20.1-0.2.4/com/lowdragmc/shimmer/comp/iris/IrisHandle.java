/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.tuple.Pair
 *  org.jetbrains.annotations.Nullable
 */
package com.lowdragmc.shimmer.comp.iris;

import com.lowdragmc.shimmer.ShimmerConstants;
import com.lowdragmc.shimmer.client.shader.ShaderSSBO;
import com.lowdragmc.shimmer.core.mixins.MixinPluginShared;
import com.lowdragmc.shimmer.platform.Services;
import java.util.function.Supplier;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.Nullable;

public interface IrisHandle {
    public static final IrisHandle INSTANCE = IrisHandle.make(() -> {
        String platformName;
        if (!MixinPluginShared.IS_IRIS_LOAD) {
            return null;
        }
        String classLocation = switch (platformName = Services.PLATFORM.getPlatformName()) {
            case "Fabric" -> "com.lowdragmc.shimmer.fabric.compact.iris.FabricIrisHandle";
            case "Forge" -> "com.lowdragmc.shimmer.forge.compat.oculus.ForgeOculusHandle";
            default -> throw new RuntimeException("unknown loader " + platformName);
        };
        IrisHandle handle = null;
        try {
            handle = (IrisHandle)Class.forName(classLocation).getConstructor(new Class[0]).newInstance(new Object[0]);
        }
        catch (Exception e) {
            ShimmerConstants.LOGGER.catching((Throwable)e);
        }
        return handle;
    });

    @Nullable
    public Pair<ShaderSSBO, ShaderSSBO> getBuffer();

    public void updateInfo(Object var1);

    public void onSSBODestroyed();

    public void setLightsIndex(int var1);

    public int getLightsIndex();

    public void setEnvIndex(int var1);

    public int getEnvIndex();

    public static <T> T make(Supplier<T> supplier) {
        return supplier.get();
    }

    public boolean underShaderPack();

    public boolean underShadowPass();

    public static void analyzeShaderProperties(String shaderProperties) {
        shaderProperties.lines().forEach(str -> {
            String subsequent;
            String[] analyze;
            String s = str.replaceAll(" ", "");
            if (s.indexOf("shimmer.config.") == 0 && (analyze = (subsequent = s.replace("shimmer.config.", "")).split("=")).length == 2) {
                try {
                    int index = Integer.parseInt(analyze[1]);
                    switch (analyze[0]) {
                        case "lights": {
                            ShimmerConstants.LOGGER.info("detect LIGHT BUFFER ssbo index:" + index);
                            INSTANCE.setLightsIndex(index);
                            break;
                        }
                        case "env": {
                            ShimmerConstants.LOGGER.info("detect ENV BUFFER ssbo index:" + index);
                            INSTANCE.setEnvIndex(index);
                        }
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        });
    }

    public void bindWriteMain();

    public int getCompositeId();
}

