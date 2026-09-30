/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.CrashReportCallables
 *  net.minecraftforge.fml.ModLoadingContext
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegisterEvent
 *  org.apache.commons.lang3.StringUtils
 */
package snownee.kiwi;

import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.CrashReportCallables;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegisterEvent;
import org.apache.commons.lang3.StringUtils;
import snownee.kiwi.AbstractModule;
import snownee.kiwi.ModContext;
import snownee.kiwi.ModuleInfo;
import snownee.kiwi.loader.Platform;

public final class KiwiModules {
    private static Map<ResourceLocation, ModuleInfo> MODULES = Maps.newLinkedHashMap();
    private static final Set<ResourceLocation> LOADED_MODULES = Sets.newHashSet();
    static final Set<Object> ALL_USED_REGISTRIES = Sets.newLinkedHashSet();

    private KiwiModules() {
    }

    public static void add(ResourceLocation resourceLocation, AbstractModule module, ModContext context) {
        Preconditions.checkArgument((!KiwiModules.isLoaded(resourceLocation) ? 1 : 0) != 0, (String)"Duplicate module: %s", (Object)resourceLocation);
        LOADED_MODULES.add(resourceLocation);
        MODULES.put(resourceLocation, new ModuleInfo(resourceLocation, module, context));
    }

    @SubscribeEvent
    public static void handleRegister(RegisterEvent event) {
        IForgeRegistry registry = event.getForgeRegistry();
        if (registry == null) {
            registry = event.getVanillaRegistry();
        }
        if (registry == BuiltInRegistries.f_279662_ || !ALL_USED_REGISTRIES.contains(registry)) {
            return;
        }
        for (ModuleInfo info : MODULES.values()) {
            info.handleRegister(registry);
        }
        ModLoadingContext.get().setActiveContainer(null);
    }

    public static boolean isLoaded(ResourceLocation module) {
        return LOADED_MODULES.contains(module);
    }

    public static Collection<ModuleInfo> get() {
        return MODULES.values();
    }

    public static ModuleInfo get(ResourceLocation moduleId) {
        return MODULES.get(moduleId);
    }

    public static void clear() {
        if (!Platform.isDataGen()) {
            MODULES.clear();
            MODULES = Map.of();
        }
    }

    public static void fire(Consumer<ModuleInfo> consumer) {
        MODULES.values().forEach(consumer);
    }

    static {
        CrashReportCallables.registerCrashCallable((String)"Kiwi Modules", () -> "\n" + LOADED_MODULES.stream().map(ResourceLocation::toString).sorted(StringUtils::compare).collect(Collectors.joining("\n\t\t", "\t\t", "")));
    }
}

