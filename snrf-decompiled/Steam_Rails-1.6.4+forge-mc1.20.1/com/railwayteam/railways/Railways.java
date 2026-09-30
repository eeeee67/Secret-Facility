/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.simibubi.create.foundation.data.CreateRegistrate
 *  com.simibubi.create.foundation.item.ItemDescription$Modifier
 *  com.simibubi.create.foundation.item.KineticStats
 *  com.simibubi.create.foundation.item.TooltipHelper$Palette
 *  com.simibubi.create.foundation.item.TooltipModifier
 *  com.simibubi.create.foundation.ponder.PonderLocalization
 *  com.tterrag.registrate.AbstractRegistrate
 *  com.tterrag.registrate.providers.ProviderType
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.data.DataGenerator$PackGenerator
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.Item
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.spongepowered.asm.mixin.MixinEnvironment
 */
package com.railwayteam.railways;

import com.mojang.brigadier.CommandDispatcher;
import com.railwayteam.railways.ModSetup;
import com.railwayteam.railways.base.data.CRTagGen;
import com.railwayteam.railways.base.data.compat.emi.EmiExcludedTagGen;
import com.railwayteam.railways.base.data.compat.emi.EmiRecipeDefaultsGen;
import com.railwayteam.railways.base.data.lang.CRLangGen;
import com.railwayteam.railways.base.data.recipe.RailwaysMechanicalCraftingRecipeGen;
import com.railwayteam.railways.base.data.recipe.RailwaysSequencedAssemblyRecipeGen;
import com.railwayteam.railways.base.data.recipe.RailwaysStandardRecipeGen;
import com.railwayteam.railways.compat.Mods;
import com.railwayteam.railways.config.CRConfigs;
import com.railwayteam.railways.forge.RailwaysImpl;
import com.railwayteam.railways.registry.CRCommands;
import com.railwayteam.railways.registry.CRPackets;
import com.railwayteam.railways.util.Utils;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipHelper;
import com.simibubi.create.foundation.item.TooltipModifier;
import com.simibubi.create.foundation.ponder.PonderLocalization;
import com.tterrag.registrate.AbstractRegistrate;
import com.tterrag.registrate.providers.ProviderType;
import dev.architectury.injectables.annotations.ExpectPlatform;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.MixinEnvironment;

public class Railways {
    public static final String MODID = "railways";
    public static final String ID_NAME = "Railways";
    public static final String NAME = "Steam 'n' Rails";
    public static final Logger LOGGER = LoggerFactory.getLogger((String)"Railways");
    public static final String VERSION = Railways.findVersion();
    public static final int DATA_FIXER_VERSION = 2;
    private static final CreateRegistrate REGISTRATE = CreateRegistrate.create((String)"railways");

    private static void migrateConfig(Path path, Function<String, String> converter) {
        block9: {
            try {
                String migrated;
                String str = new String(Files.readAllBytes(path));
                if (!str.contains("#General settings") && !str.contains("[general]")) break block9;
                try {
                    migrated = converter.apply(new String(Files.readAllBytes(path)));
                }
                catch (IOException e) {
                    break block9;
                }
                try (FileWriter writer = new FileWriter(path.toFile());){
                    writer.write(migrated);
                }
            }
            catch (IOException iOException) {
                // empty catch block
            }
        }
    }

    public static void init() {
        Path configDir = Utils.configDir();
        Path clientConfigDir = configDir.resolve("railways-client.toml");
        Railways.migrateConfig(clientConfigDir, CRConfigs::migrateClient);
        Path commonConfigDir = configDir.resolve("railways-common.toml");
        Railways.migrateConfig(commonConfigDir, CRConfigs::migrateCommon);
        ModSetup.register();
        Railways.finalizeRegistrate();
        Railways.registerCommands(CRCommands::register);
        CRPackets.PACKETS.registerC2SListener();
        if (Utils.isDevEnv() && !Mods.BYG.isLoaded && !Mods.SODIUM.isLoaded) {
            MixinEnvironment.getCurrentEnvironment().audit();
        }
    }

    public static ResourceLocation asResource(String name) {
        return new ResourceLocation(MODID, name);
    }

    public static void gatherData(DataGenerator.PackGenerator gen) {
        REGISTRATE.addDataGenerator(ProviderType.BLOCK_TAGS, CRTagGen::generateBlockTags);
        REGISTRATE.addDataGenerator(ProviderType.ITEM_TAGS, CRTagGen::generateItemTags);
        REGISTRATE.addDataGenerator(ProviderType.LANG, CRLangGen::generate);
        PonderLocalization.provideRegistrateLang((AbstractRegistrate)REGISTRATE);
        gen.m_253108_(RailwaysSequencedAssemblyRecipeGen::new);
        gen.m_253108_(RailwaysStandardRecipeGen::new);
        gen.m_253108_(RailwaysMechanicalCraftingRecipeGen::create);
        gen.m_253108_(EmiExcludedTagGen::new);
        gen.m_253108_(EmiRecipeDefaultsGen::new);
    }

    public static CreateRegistrate registrate() {
        return REGISTRATE;
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static String findVersion() {
        return RailwaysImpl.findVersion();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void finalizeRegistrate() {
        RailwaysImpl.finalizeRegistrate();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void registerCommands(BiConsumer<CommandDispatcher<CommandSourceStack>, Boolean> consumer) {
        RailwaysImpl.registerCommands(consumer);
    }

    static {
        REGISTRATE.setTooltipModifierFactory(item -> new ItemDescription.Modifier(item, TooltipHelper.Palette.STANDARD_CREATE).andThen(TooltipModifier.mapNull((TooltipModifier)KineticStats.create((Item)item))));
    }
}

