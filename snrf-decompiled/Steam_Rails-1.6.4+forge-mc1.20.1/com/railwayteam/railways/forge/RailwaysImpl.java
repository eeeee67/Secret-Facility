/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands$CommandSelection
 *  net.minecraftforge.common.util.MavenVersionStringHelper
 *  net.minecraftforge.event.RegisterCommandsEvent
 *  net.minecraftforge.eventbus.api.IEventBus
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.ModList
 *  net.minecraftforge.fml.ModLoadingContext
 *  net.minecraftforge.fml.common.Mod
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
 *  net.minecraftforge.forgespi.language.IModInfo
 *  org.apache.maven.artifact.versioning.ArtifactVersion
 */
package com.railwayteam.railways.forge;

import com.mojang.brigadier.CommandDispatcher;
import com.railwayteam.railways.Railways;
import com.railwayteam.railways.config.forge.CRConfigsImpl;
import com.railwayteam.railways.forge.RailwaysClientImpl;
import com.railwayteam.railways.multiloader.Env;
import com.railwayteam.railways.registry.forge.CRCreativeModeTabsImpl;
import com.railwayteam.railways.registry.forge.CRParticleTypesParticleEntryImpl;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraftforge.common.util.MavenVersionStringHelper;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.forgespi.language.IModInfo;
import org.apache.maven.artifact.versioning.ArtifactVersion;

@Mod(value="railways")
@Mod.EventBusSubscriber
public class RailwaysImpl {
    static IEventBus bus;
    private static final Set<BiConsumer<CommandDispatcher<CommandSourceStack>, Boolean>> commandConsumers;

    public RailwaysImpl() {
        bus = FMLJavaModLoadingContext.get().getModEventBus();
        CRCreativeModeTabsImpl.register(bus);
        Railways.init();
        CRConfigsImpl.register(ModLoadingContext.get());
        CRParticleTypesParticleEntryImpl.register(bus);
        Env.CLIENT.runIfCurrent(() -> () -> RailwaysClientImpl.init());
    }

    public static String findVersion() {
        String versionString = "UNKNOWN";
        List infoList = ModList.get().getModFileById("railways").getMods();
        if (infoList.size() > 1) {
            Railways.LOGGER.error("Multiple mods for MOD_ID: railways");
        }
        for (IModInfo info : infoList) {
            if (!info.getModId().equals("railways")) continue;
            versionString = MavenVersionStringHelper.artifactVersionToString((ArtifactVersion)info.getVersion());
            break;
        }
        return versionString;
    }

    public static void finalizeRegistrate() {
        Railways.registrate().registerEventListeners(bus);
    }

    public static void registerCommands(BiConsumer<CommandDispatcher<CommandSourceStack>, Boolean> consumer) {
        commandConsumers.add(consumer);
    }

    @SubscribeEvent
    public static void onCommandRegistration(RegisterCommandsEvent event) {
        Commands.CommandSelection selection = event.getCommandSelection();
        boolean dedicated = selection == Commands.CommandSelection.ALL || selection == Commands.CommandSelection.DEDICATED;
        commandConsumers.forEach(consumer -> consumer.accept(event.getDispatcher(), dedicated));
    }

    static {
        commandConsumers = new HashSet<BiConsumer<CommandDispatcher<CommandSourceStack>, Boolean>>();
    }
}

