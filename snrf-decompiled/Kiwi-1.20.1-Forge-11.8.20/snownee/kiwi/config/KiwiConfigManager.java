/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  net.minecraft.resources.ResourceLocation
 */
package snownee.kiwi.config;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import snownee.kiwi.Kiwi;
import snownee.kiwi.config.ClothConfigIntegration;
import snownee.kiwi.config.ConfigHandler;
import snownee.kiwi.config.KiwiConfig;
import snownee.kiwi.loader.Platform;

public class KiwiConfigManager {
    public static final List<ConfigHandler> allConfigs = Lists.newLinkedList();
    public static final Map<ResourceLocation, ConfigHandler.Value<Boolean>> modules = Maps.newHashMap();
    private static final Map<Class<?>, ConfigHandler> clazz2Configs = Maps.newHashMap();

    public static synchronized void register(ConfigHandler configHandler) {
        allConfigs.add(configHandler);
        clazz2Configs.put(configHandler.getClazz(), configHandler);
    }

    public static void init() {
        allConfigs.sort(Comparator.comparing(ConfigHandler::getFileName));
        HashSet settledMods = Sets.newHashSet();
        for (ConfigHandler config : allConfigs) {
            if (!config.hasModules()) continue;
            settledMods.add(config.getModId());
        }
        for (ConfigHandler config : allConfigs) {
            config.init();
        }
        for (ResourceLocation rl : Kiwi.defaultOptions.keySet()) {
            if (settledMods.contains(rl.m_135827_())) continue;
            settledMods.add(rl.m_135827_());
            ConfigHandler config = new ConfigHandler(rl.m_135827_(), rl.m_135827_() + "-modules", KiwiConfig.ConfigType.COMMON, null, true);
            config.init();
        }
        if (Platform.isPhysicalClient() && Platform.isModLoaded("cloth_config")) {
            ClothConfigIntegration.init();
        }
    }

    public static void defineModules(String modId, ConfigHandler builder, boolean subcategory) {
        String prefix = subcategory ? "modules." : "";
        for (Map.Entry<ResourceLocation, Boolean> entry : Kiwi.defaultOptions.entrySet()) {
            ResourceLocation rl = entry.getKey();
            if (!rl.m_135827_().equals(modId)) continue;
            ConfigHandler.Value<Boolean> value = builder.define(prefix + rl.m_135815_(), entry.getValue(), null, "%s.config.modules.%s".formatted(modId, rl.m_135815_()));
            value.requiresRestart = true;
            modules.put(rl, value);
        }
    }

    public static void refresh() {
        allConfigs.forEach(ConfigHandler::refresh);
    }

    public static boolean refresh(String fileName) {
        if (fileName.endsWith(".yaml")) {
            fileName = fileName.substring(0, fileName.length() - ".yaml".length());
        }
        for (ConfigHandler config : allConfigs) {
            if (!config.getFileName().equals(fileName)) continue;
            config.refresh();
            return true;
        }
        return false;
    }

    public static ConfigHandler getHandler(Class<?> clazz) {
        return clazz2Configs.get(clazz);
    }
}

