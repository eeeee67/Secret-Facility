/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.ClientBrandRetriever
 */
package com.lowdragmc.shimmer.platform;

import com.lowdragmc.shimmer.ShimmerConstants;
import com.lowdragmc.shimmer.platform.services.IPlatformHelper;
import net.minecraft.client.ClientBrandRetriever;

public class Services {
    public static final IPlatformHelper PLATFORM = Services.load();

    private static IPlatformHelper load() {
        IPlatformHelper loadedService;
        String loaderName;
        String classLocation = switch (loaderName = ClientBrandRetriever.getClientModName().toLowerCase().trim()) {
            case "forge" -> "com.lowdragmc.shimmer.forge.platform.ForgePlatformHelper";
            case "fabric" -> "com.lowdragmc.shimmer.fabric.platform.FabricPlatformHelper";
            case "quilt" -> {
                ShimmerConstants.LOGGER.warn("quilt detected, just work under fabric");
                ShimmerConstants.LOGGER.warn("behaviour may ne be correct");
                yield "com.lowdragmc.shimmer.fabric.platform.FabricPlatformHelper";
            }
            case "optifine" -> throw new RuntimeException("doesn't support under optifine, please uninstall shimmer");
            case "vanilla" -> throw new RuntimeException("run on vanilla?");
            default -> throw new RuntimeException("unknown loader " + loaderName);
        };
        ShimmerConstants.LOGGER.debug("detect loader " + loaderName);
        try {
            loadedService = (IPlatformHelper)Class.forName(classLocation).getConstructor(new Class[0]).newInstance(new Object[0]);
        }
        catch (Exception e) {
            ShimmerConstants.LOGGER.error("failed to init PlatformHelper");
            throw new RuntimeException(e);
        }
        ShimmerConstants.LOGGER.debug("Loaded {} for service", (Object)loadedService);
        return loadedService;
    }
}

