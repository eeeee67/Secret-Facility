/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.electronwill.nightconfig.core.utils.StringUtils
 *  com.google.common.base.Strings
 *  com.google.common.collect.ArrayListMultimap
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimap
 *  com.google.common.collect.Sets
 *  com.google.common.graph.Graph
 *  com.google.common.graph.GraphBuilder
 *  com.google.common.graph.MutableGraph
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  it.unimi.dsi.fastutil.objects.Object2IntArrayMap
 *  net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.synchronization.ArgumentTypeInfo
 *  net.minecraft.core.Registry
 *  net.minecraft.core.particles.ParticleType
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.stats.StatType
 *  net.minecraft.util.valueproviders.FloatProviderType
 *  net.minecraft.util.valueproviders.IntProviderType
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.sensing.SensorType
 *  net.minecraft.world.entity.ai.village.poi.PoiType
 *  net.minecraft.world.entity.animal.CatVariant
 *  net.minecraft.world.entity.animal.FrogVariant
 *  net.minecraft.world.entity.decoration.PaintingVariant
 *  net.minecraft.world.entity.npc.VillagerProfession
 *  net.minecraft.world.entity.npc.VillagerType
 *  net.minecraft.world.entity.schedule.Activity
 *  net.minecraft.world.entity.schedule.Schedule
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.CreativeModeTabs
 *  net.minecraft.world.item.Instrument
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.alchemy.Potion
 *  net.minecraft.world.item.crafting.RecipeSerializer
 *  net.minecraft.world.item.crafting.RecipeType
 *  net.minecraft.world.item.enchantment.Enchantment
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BannerPattern
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.chunk.ChunkStatus
 *  net.minecraft.world.level.gameevent.GameEvent
 *  net.minecraft.world.level.gameevent.PositionSourceType
 *  net.minecraft.world.level.levelgen.blockpredicates.BlockPredicateType
 *  net.minecraft.world.level.levelgen.carver.WorldCarver
 *  net.minecraft.world.level.levelgen.feature.Feature
 *  net.minecraft.world.level.levelgen.feature.featuresize.FeatureSizeType
 *  net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType
 *  net.minecraft.world.level.levelgen.feature.rootplacers.RootPlacerType
 *  net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProviderType
 *  net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType
 *  net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType
 *  net.minecraft.world.level.levelgen.heightproviders.HeightProviderType
 *  net.minecraft.world.level.levelgen.placement.PlacementModifierType
 *  net.minecraft.world.level.levelgen.structure.StructureType
 *  net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType
 *  net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType
 *  net.minecraft.world.level.levelgen.structure.pools.StructurePoolElementType
 *  net.minecraft.world.level.levelgen.structure.templatesystem.PosRuleTestType
 *  net.minecraft.world.level.levelgen.structure.templatesystem.RuleTestType
 *  net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraft.world.level.storage.loot.entries.LootPoolEntryType
 *  net.minecraft.world.level.storage.loot.functions.LootItemFunctionType
 *  net.minecraft.world.level.storage.loot.predicates.LootItemConditionType
 *  net.minecraft.world.level.storage.loot.providers.nbt.LootNbtProviderType
 *  net.minecraft.world.level.storage.loot.providers.number.LootNumberProviderType
 *  net.minecraft.world.level.storage.loot.providers.score.LootScoreProviderType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.client.event.ModelEvent$RegisterGeometryLoaders
 *  net.minecraftforge.client.model.geometry.IGeometryLoader
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.data.event.GatherDataEvent
 *  net.minecraftforge.event.RegisterCommandsEvent
 *  net.minecraftforge.event.entity.player.AttackEntityEvent
 *  net.minecraftforge.event.server.ServerStartingEvent
 *  net.minecraftforge.eventbus.api.IEventBus
 *  net.minecraftforge.fml.ModContainer
 *  net.minecraftforge.fml.ModList
 *  net.minecraftforge.fml.ModLoader
 *  net.minecraftforge.fml.ModLoadingContext
 *  net.minecraftforge.fml.ModLoadingStage
 *  net.minecraftforge.fml.ModLoadingWarning
 *  net.minecraftforge.fml.common.Mod
 *  net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent
 *  net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent
 *  net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent
 *  net.minecraftforge.fml.event.lifecycle.InterModProcessEvent
 *  net.minecraftforge.fml.event.lifecycle.ParallelDispatchEvent
 *  net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
 *  net.minecraftforge.fml.loading.FMLEnvironment
 *  net.minecraftforge.fml.loading.toposort.TopologicalSort
 *  net.minecraftforge.forgespi.language.IModInfo
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.Validate
 *  org.apache.commons.lang3.reflect.MethodUtils
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.Type
 *  org.objectweb.asm.tree.AnnotationNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.slf4j.Logger
 *  org.slf4j.Marker
 *  org.slf4j.MarkerFactory
 */
package snownee.kiwi;

import com.electronwill.nightconfig.core.utils.StringUtils;
import com.google.common.base.Strings;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.collect.Sets;
import com.google.common.graph.Graph;
import com.google.common.graph.GraphBuilder;
import com.google.common.graph.MutableGraph;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.synchronization.ArgumentTypeInfo;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.stats.StatType;
import net.minecraft.util.valueproviders.FloatProviderType;
import net.minecraft.util.valueproviders.IntProviderType;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.animal.CatVariant;
import net.minecraft.world.entity.animal.FrogVariant;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.entity.schedule.Activity;
import net.minecraft.world.entity.schedule.Schedule;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Instrument;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.PositionSourceType;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicateType;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.featuresize.FeatureSizeType;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.rootplacers.RootPlacerType;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProviderType;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.minecraft.world.level.levelgen.heightproviders.HeightProviderType;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElementType;
import net.minecraft.world.level.levelgen.structure.templatesystem.PosRuleTestType;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTestType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryType;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraft.world.level.storage.loot.providers.nbt.LootNbtProviderType;
import net.minecraft.world.level.storage.loot.providers.number.LootNumberProviderType;
import net.minecraft.world.level.storage.loot.providers.score.LootScoreProviderType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.model.geometry.IGeometryLoader;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoader;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.ModLoadingStage;
import net.minecraftforge.fml.ModLoadingWarning;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.event.lifecycle.InterModProcessEvent;
import net.minecraftforge.fml.event.lifecycle.ParallelDispatchEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.toposort.TopologicalSort;
import net.minecraftforge.forgespi.language.IModInfo;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import org.apache.commons.lang3.Validate;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.slf4j.Logger;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;
import snownee.kiwi.AbstractModule;
import snownee.kiwi.GroupSetting;
import snownee.kiwi.KiwiAnnotationData;
import snownee.kiwi.KiwiGO;
import snownee.kiwi.KiwiModule;
import snownee.kiwi.KiwiModules;
import snownee.kiwi.LoadingContext;
import snownee.kiwi.ModContext;
import snownee.kiwi.ModuleInfo;
import snownee.kiwi.RegistryLookup;
import snownee.kiwi.block.def.BlockDefinition;
import snownee.kiwi.block.def.SimpleBlockDefinition;
import snownee.kiwi.client.model.RetextureModel;
import snownee.kiwi.command.KiwiCommand;
import snownee.kiwi.config.ConfigHandler;
import snownee.kiwi.config.KiwiConfig;
import snownee.kiwi.config.KiwiConfigManager;
import snownee.kiwi.customization.CustomizationHooks;
import snownee.kiwi.datagen.KiwiDataGen;
import snownee.kiwi.loader.AnnotatedTypeLoader;
import snownee.kiwi.loader.KiwiConfiguration;
import snownee.kiwi.loader.Platform;
import snownee.kiwi.loader.event.ClientInitEvent;
import snownee.kiwi.loader.event.InitEvent;
import snownee.kiwi.loader.event.PostInitEvent;
import snownee.kiwi.loader.event.ServerInitEvent;
import snownee.kiwi.network.Networking;
import snownee.kiwi.schedule.Scheduler;
import snownee.kiwi.util.Util;

@Mod(value="kiwi")
public class Kiwi {
    public static final String ID = "kiwi";
    public static final RegistryLookup registryLookup = new RegistryLookup();
    static final Marker MARKER = MarkerFactory.getMarker((String)"INIT");
    public static final Logger LOGGER = LogUtils.getLogger();
    public static Map<ResourceLocation, Boolean> defaultOptions = Maps.newHashMap();
    private static Multimap<String, KiwiAnnotationData> moduleData = ArrayListMultimap.create();
    private static Map<KiwiAnnotationData, String> conditions = Maps.newHashMap();
    private static LoadingStage stage = LoadingStage.UNINITED;
    private static Map<String, CreativeModeTab> GROUPS = Maps.newHashMap();

    public static ResourceLocation id(String path) {
        return new ResourceLocation(ID, path);
    }

    public Kiwi() throws Exception {
        if (stage != LoadingStage.UNINITED) {
            return;
        }
        stage = LoadingStage.CONSTRUCTING;
        try {
            Kiwi.registerRegistries();
            Kiwi.registerTabs();
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
        CustomizationHooks.init();
        HashMap classOptionalMap = Maps.newHashMap();
        String dist = Platform.isPhysicalClient() ? "client" : "server";
        List<String> mods = ModList.get().getMods().stream().map(IModInfo::getModId).toList();
        for (String mod : mods) {
            AnnotatedTypeLoader loader;
            KiwiConfiguration configuration;
            if ("minecraft".equals(mod) || "forge".equals(mod) || (configuration = (loader = new AnnotatedTypeLoader(mod)).get()) == null) continue;
            for (KiwiAnnotationData module : configuration.modules) {
                if (!Kiwi.checkDist(module, dist)) continue;
                moduleData.put((Object)mod, (Object)module);
            }
            for (KiwiAnnotationData optional : configuration.optionals) {
                if (!Kiwi.checkDist(optional, dist)) continue;
                classOptionalMap.put(optional.target(), optional);
            }
            for (KiwiAnnotationData condition : configuration.conditions) {
                if (!Kiwi.checkDist(condition, dist)) continue;
                conditions.put(condition, mod);
            }
            for (KiwiAnnotationData config : configuration.configs) {
                if (!Kiwi.checkDist(config, dist)) continue;
                KiwiConfig.ConfigType type = null;
                try {
                    type = KiwiConfig.ConfigType.valueOf((String)config.data().get("type"));
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                KiwiConfig.ConfigType configType = type = type == null ? KiwiConfig.ConfigType.COMMON : type;
                if (type == KiwiConfig.ConfigType.CLIENT && !Platform.isPhysicalClient() && !Platform.isDataGen()) continue;
                try {
                    boolean master;
                    Class<?> clazz = Class.forName(config.target());
                    String fileName = (String)config.data().get("value");
                    boolean bl = master = type == KiwiConfig.ConfigType.COMMON && Strings.isNullOrEmpty((String)fileName);
                    if (Strings.isNullOrEmpty((String)fileName)) {
                        fileName = String.format("%s-%s", mod, type.extension());
                    }
                    new ConfigHandler(mod, fileName, type, clazz, master);
                }
                catch (ClassNotFoundException e) {
                    LOGGER.error(MARKER, "Failed to load config class {}", (Object)config.target());
                }
            }
            for (KiwiAnnotationData packet : configuration.packets) {
                if (!Kiwi.checkDist(packet, dist)) continue;
                Networking.processClass(packet.target(), mod);
            }
        }
        LOGGER.info(MARKER, "Processing " + moduleData.size() + " KiwiModule annotations");
        for (Map.Entry entry : moduleData.entries()) {
            Boolean defaultEnabled;
            String modid;
            KiwiAnnotationData optional = (KiwiAnnotationData)classOptionalMap.get(((KiwiAnnotationData)entry.getValue()).target());
            if (optional == null || !Platform.isModLoaded(modid = (String)entry.getKey())) continue;
            String name = (String)((KiwiAnnotationData)entry.getValue()).data().get("value");
            if (Strings.isNullOrEmpty((String)name)) {
                name = "core";
            }
            if ((defaultEnabled = (Boolean)optional.data().get("defaultEnabled")) == null) {
                defaultEnabled = Boolean.TRUE;
            }
            defaultOptions.put(new ResourceLocation(modid, name), defaultEnabled);
        }
        KiwiConfigManager.init();
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::init);
        modEventBus.addListener(this::clientInit);
        MinecraftForge.EVENT_BUS.addListener(this::serverInit);
        modEventBus.addListener(this::postInit);
        modEventBus.addListener(this::loadComplete);
        if (Platform.isModLoaded("fabric_api")) {
            modEventBus.addListener(this::gatherData);
        }
        modEventBus.register(KiwiModules.class);
        if (Platform.isPhysicalClient()) {
            modEventBus.addListener(this::registerModelLoader);
            KiwiModule.RenderLayer.Layer.CUTOUT.value = RenderType.m_110463_();
            KiwiModule.RenderLayer.Layer.CUTOUT_MIPPED.value = RenderType.m_110457_();
            KiwiModule.RenderLayer.Layer.TRANSLUCENT.value = RenderType.m_110466_();
        }
        MinecraftForge.EVENT_BUS.addListener(this::onCommandsRegister);
        MinecraftForge.EVENT_BUS.addListener(this::onAttachEntity);
        stage = LoadingStage.CONSTRUCTED;
    }

    private static boolean checkDist(KiwiAnnotationData annotationData, String dist) throws IOException {
        try {
            ClassNode clazz = new ClassNode(458752);
            InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(annotationData.target().replace('.', '/') + ".class");
            ClassReader classReader = new ClassReader(is);
            classReader.accept((ClassVisitor)clazz, 0);
            if (clazz.visibleAnnotations != null) {
                String ONLYIN = Type.getDescriptor(OnlyIn.class);
                for (AnnotationNode node : clazz.visibleAnnotations) {
                    int i;
                    if (node.values == null || !ONLYIN.equals(node.desc) || (i = node.values.indexOf("value")) == -1 || node.values.get(i + 1).equals(dist)) continue;
                    return false;
                }
            }
        }
        catch (Throwable e) {
            return false;
        }
        return true;
    }

    public static void preInit() {
        Iterator module;
        if (stage != LoadingStage.CONSTRUCTED) {
            return;
        }
        HashSet disabledModules = Sets.newHashSet();
        conditions.forEach((k, v) -> {
            try {
                Class<?> clazz = Class.forName(k.target());
                String methodName = (String)k.data().get("method");
                List<String> values = (List<String>)k.data().get("value");
                if (values == null) {
                    values = List.of(v);
                }
                List ids = values.stream().map(s -> Kiwi.checkPrefix(s, v)).collect(Collectors.toList());
                for (ResourceLocation id : ids) {
                    LoadingContext context = new LoadingContext(id);
                    try {
                        Boolean bl = (Boolean)MethodUtils.invokeExactStaticMethod(clazz, (String)methodName, (Object[])new Object[]{context});
                        if (bl.booleanValue()) continue;
                        disabledModules.add(id);
                    }
                    catch (Exception e) {
                        disabledModules.add(id);
                        throw e;
                        return;
                    }
                }
            }
            catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                LOGGER.error(MARKER, "Failed to access to LoadingCondition: %s".formatted(k), (Throwable)e);
            }
        });
        HashMap infos = Maps.newHashMap();
        boolean checkDep = false;
        block8: for (Map.Entry entry : moduleData.entries()) {
            ResourceLocation rl;
            module = (KiwiAnnotationData)entry.getValue();
            String string = (String)entry.getKey();
            if (!Platform.isModLoaded(string)) continue;
            Object name = (String)((KiwiAnnotationData)((Object)module)).data().get("value");
            if (Strings.isNullOrEmpty((String)name)) {
                name = "core";
            }
            if (disabledModules.contains(rl = new ResourceLocation(string, (String)name))) {
                if (KiwiConfigManager.modules.containsKey(rl)) continue;
                throw new RuntimeException("Cannot load mandatory module: " + rl);
            }
            if (KiwiConfigManager.modules.containsKey(rl) && !KiwiConfigManager.modules.get(rl).get().booleanValue()) continue;
            Info info = new Info(rl, ((KiwiAnnotationData)((Object)module)).target());
            String dependencies = (String)((KiwiAnnotationData)((Object)module)).data().get("dependencies");
            List rules = StringUtils.split((String)Strings.nullToEmpty((String)dependencies), (char)';').stream().filter(s -> !Strings.isNullOrEmpty((String)s)).collect(Collectors.toList());
            for (Field[] rule : rules) {
                if (rule.startsWith("@")) {
                    info.moduleRules.add(Util.RL(rule.substring(1), string));
                    checkDep = true;
                    continue;
                }
                if (Platform.isModLoaded((String)rule)) continue;
                continue block8;
            }
            infos.put(rl, info);
        }
        Object moduleLoadingQueue = null;
        if (checkDep) {
            LinkedList errorList = Lists.newLinkedList();
            block10: for (Info info : infos.values()) {
                for (ResourceLocation id : info.moduleRules) {
                    if (infos.containsKey(id)) continue;
                    errorList.add(info);
                    continue block10;
                }
            }
            module = errorList.iterator();
            while (module.hasNext()) {
                Info info = (Info)module.next();
                IModInfo modInfo = ((ModContainer)ModList.get().getModContainerById(info.id.m_135827_()).get()).getModInfo();
                String dependencies = org.apache.commons.lang3.StringUtils.join(info.moduleRules, (String)", ");
                ModLoader.get().addWarning(new ModLoadingWarning(modInfo, ModLoadingStage.ERROR, "msg.kiwi.no_dependencies", new Object[]{info.id, dependencies}));
            }
            if (!errorList.isEmpty()) {
                return;
            }
            MutableGraph graph = GraphBuilder.directed().allowsSelfLoops(false).expectedNodeCount(infos.size()).build();
            infos.keySet().forEach(arg_0 -> ((MutableGraph)graph).addNode(arg_0));
            infos.values().forEach($ -> $.moduleRules.forEach(r -> graph.putEdge(r, (Object)$.id)));
            moduleLoadingQueue = TopologicalSort.topologicalSort((Graph)graph, null);
        } else {
            moduleLoadingQueue = ImmutableList.copyOf(infos.keySet());
        }
        for (ResourceLocation id : moduleLoadingQueue) {
            Info info = (Info)infos.get(id);
            ModContext context = ModContext.get(id.m_135827_());
            context.setActiveContainer();
            try {
                Class<?> clazz = Class.forName(info.className);
                AbstractModule instance = (AbstractModule)clazz.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                KiwiModules.add(id, instance, context);
            }
            catch (Exception e) {
                LOGGER.error(MARKER, "Kiwi failed to initialize module class: %s".formatted(info.className), (Throwable)e);
                continue;
            }
            ModLoadingContext.get().setActiveContainer(null);
        }
        moduleData.clear();
        moduleData = null;
        defaultOptions.clear();
        defaultOptions = null;
        conditions.clear();
        conditions = null;
        Object2IntArrayMap counter = new Object2IntArrayMap();
        for (ModuleInfo moduleInfo : KiwiModules.get()) {
            KiwiModule.Category group;
            boolean useOwnGroup;
            counter.clear();
            moduleInfo.context.setActiveContainer();
            KiwiModule.Subscriber subscriber = moduleInfo.module.getClass().getDeclaredAnnotation(KiwiModule.Subscriber.class);
            if (subscriber != null && (!subscriber.clientOnly() || FMLEnvironment.dist.isClient())) {
                IEventBus eventBus = subscriber.modBus() ? FMLJavaModLoadingContext.get().getModEventBus() : MinecraftForge.EVENT_BUS;
                eventBus.register((Object)moduleInfo.module);
            }
            boolean bl = useOwnGroup = moduleInfo.groupSetting == null;
            if (useOwnGroup && (group = moduleInfo.module.getClass().getDeclaredAnnotation(KiwiModule.Category.class)) != null && group.value().length > 0) {
                useOwnGroup = false;
                moduleInfo.groupSetting = GroupSetting.of(group, null);
            }
            String modid = moduleInfo.module.uid.m_135827_();
            String name = moduleInfo.module.uid.m_135815_();
            Item.Properties tmpBuilder = null;
            Field tmpBuilderField = null;
            for (Field field : moduleInfo.module.getClass().getFields()) {
                Object registry;
                int mods;
                if (field.getAnnotation(KiwiModule.Skip.class) != null || !Modifier.isPublic(mods = field.getModifiers()) || !Modifier.isStatic(mods)) continue;
                KiwiModule.Name nameAnnotation = field.getAnnotation(KiwiModule.Name.class);
                ResourceLocation regName = nameAnnotation != null ? Kiwi.checkPrefix(nameAnnotation.value(), modid) : Kiwi.checkPrefix(field.getName().toLowerCase(Locale.ENGLISH), modid);
                if (field.getType() == moduleInfo.module.getClass() && "instance".equals(regName.m_135815_()) && regName.m_135827_().equals(modid)) {
                    try {
                        field.set(null, moduleInfo.module);
                    }
                    catch (IllegalAccessException | IllegalArgumentException e) {
                        LOGGER.error(MARKER, "Kiwi failed to inject module instance to module class: %s".formatted(moduleInfo.module.uid), (Throwable)e);
                    }
                    continue;
                }
                Object o = null;
                try {
                    o = field.get(null);
                }
                catch (IllegalAccessException | IllegalArgumentException e) {
                    LOGGER.error(MARKER, "Kiwi failed to catch game object: %s".formatted(field), (Throwable)e);
                }
                if (o == null) continue;
                if (o instanceof Item.Properties) {
                    tmpBuilder = (Item.Properties)o;
                    tmpBuilderField = field;
                    continue;
                }
                if (o instanceof KiwiGO) {
                    KiwiGO kiwiGO = (KiwiGO)o;
                    kiwiGO.setKey(regName);
                    o = kiwiGO.getOrCreate();
                    registry = kiwiGO.registry();
                } else {
                    registry = registryLookup.findRegistry(o);
                }
                if (registry != null) {
                    if (o instanceof Block) {
                        if (field.getAnnotation(KiwiModule.NoItem.class) != null) {
                            moduleInfo.noItems.add((Block)o);
                        }
                        Kiwi.checkNoGroup(moduleInfo, field, o);
                        if (tmpBuilder != null) {
                            moduleInfo.blockItemBuilders.put((Block)o, tmpBuilder);
                            try {
                                tmpBuilderField.set(moduleInfo.module, null);
                            }
                            catch (Exception e) {
                                LOGGER.error(MARKER, "Kiwi failed to clean used item builder: %s".formatted(tmpBuilderField), (Throwable)e);
                            }
                        }
                    } else if (o instanceof Item) {
                        Kiwi.checkNoGroup(moduleInfo, field, o);
                    } else if (useOwnGroup && moduleInfo.groupSetting == null && o instanceof CreativeModeTab) {
                        CreativeModeTab tab = (CreativeModeTab)o;
                        moduleInfo.groupSetting = new GroupSetting(new String[]{regName.toString()}, new String[0]);
                    }
                    ResourceKey superType = null;
                    if (registry instanceof Registry) {
                        Registry reg = (Registry)registry;
                        superType = reg.m_123023_();
                    } else if (registry instanceof IForgeRegistry) {
                        IForgeRegistry reg = (IForgeRegistry)registry;
                        superType = reg.getRegistryKey();
                    }
                    if (superType != null) {
                        int i = counter.getOrDefault((Object)superType, 0);
                        counter.put((Object)superType, i + 1);
                        moduleInfo.register(o, regName, registry, field);
                    }
                }
                tmpBuilder = null;
                tmpBuilderField = null;
            }
            if (ID.equals(modid) && name.startsWith("contributors")) continue;
            LOGGER.info(MARKER, "Module [{}:{}] initialized", (Object)modid, (Object)name);
            ArrayList entries = Lists.newArrayList();
            for (ResourceKey key : counter.keySet()) {
                entries.add("%s: %s".formatted(Util.trimRL(key.m_135782_()), counter.getInt((Object)key)));
            }
            if (entries.isEmpty()) continue;
            LOGGER.info(MARKER, "\t\t" + String.join((CharSequence)", ", entries));
        }
        KiwiModules.ALL_USED_REGISTRIES.add(BuiltInRegistries.f_279662_);
        KiwiModules.ALL_USED_REGISTRIES.add(ForgeRegistries.ITEMS);
        KiwiModules.fire(ModuleInfo::preInit);
        ModLoadingContext.get().setActiveContainer(null);
        stage = LoadingStage.INITED;
    }

    public static void registerRegistry(Registry<?> registry, Class<?> baseClass) {
        Kiwi.registryLookup.registries.put(baseClass, registry);
    }

    public static void registerRegistry(IForgeRegistry<?> registry, Class<?> baseClass) {
        Kiwi.registryLookup.registries.put(baseClass, registry);
    }

    private static void registerRegistries() throws Exception {
        Kiwi.registerRegistry(BuiltInRegistries.f_256726_, GameEvent.class);
        Kiwi.registerRegistry(ForgeRegistries.SOUND_EVENTS, SoundEvent.class);
        Kiwi.registerRegistry(ForgeRegistries.FLUIDS, Fluid.class);
        Kiwi.registerRegistry(ForgeRegistries.MOB_EFFECTS, MobEffect.class);
        Kiwi.registerRegistry(ForgeRegistries.BLOCKS, Block.class);
        Kiwi.registerRegistry(ForgeRegistries.ENCHANTMENTS, Enchantment.class);
        Kiwi.registerRegistry(ForgeRegistries.ENTITY_TYPES, EntityType.class);
        Kiwi.registerRegistry(ForgeRegistries.ITEMS, Item.class);
        Kiwi.registerRegistry(ForgeRegistries.POTIONS, Potion.class);
        Kiwi.registerRegistry(ForgeRegistries.PARTICLE_TYPES, ParticleType.class);
        Kiwi.registerRegistry(ForgeRegistries.BLOCK_ENTITY_TYPES, BlockEntityType.class);
        Kiwi.registerRegistry(ForgeRegistries.PAINTING_VARIANTS, PaintingVariant.class);
        Kiwi.registerRegistry(ForgeRegistries.CHUNK_STATUS, ChunkStatus.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256978_, RuleTestType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256957_, PosRuleTestType.class);
        Kiwi.registerRegistry(ForgeRegistries.MENU_TYPES, MenuType.class);
        Kiwi.registerRegistry(ForgeRegistries.RECIPE_TYPES, RecipeType.class);
        Kiwi.registerRegistry(ForgeRegistries.RECIPE_SERIALIZERS, RecipeSerializer.class);
        Kiwi.registerRegistry(ForgeRegistries.ATTRIBUTES, Attribute.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256972_, PositionSourceType.class);
        Kiwi.registerRegistry(ForgeRegistries.COMMAND_ARGUMENT_TYPES, ArgumentTypeInfo.class);
        Kiwi.registerRegistry(ForgeRegistries.STAT_TYPES, StatType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256934_, VillagerType.class);
        Kiwi.registerRegistry(ForgeRegistries.VILLAGER_PROFESSIONS, VillagerProfession.class);
        Kiwi.registerRegistry(ForgeRegistries.POI_TYPES, PoiType.class);
        Kiwi.registerRegistry(ForgeRegistries.MEMORY_MODULE_TYPES, MemoryModuleType.class);
        Kiwi.registerRegistry(ForgeRegistries.SENSOR_TYPES, SensorType.class);
        Kiwi.registerRegistry(ForgeRegistries.SCHEDULES, Schedule.class);
        Kiwi.registerRegistry(ForgeRegistries.ACTIVITIES, Activity.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_257035_, LootPoolEntryType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256753_, LootItemFunctionType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256991_, LootItemConditionType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_257029_, LootNumberProviderType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256736_, LootNbtProviderType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256719_, LootScoreProviderType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256926_, FloatProviderType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256942_, IntProviderType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256870_, HeightProviderType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256906_, BlockPredicateType.class);
        Kiwi.registerRegistry(ForgeRegistries.WORLD_CARVERS, WorldCarver.class);
        Kiwi.registerRegistry(ForgeRegistries.FEATURES, Feature.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256950_, StructurePlacementType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_257014_, StructurePieceType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256763_, StructureType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256986_, PlacementModifierType.class);
        Kiwi.registerRegistry(ForgeRegistries.BLOCK_STATE_PROVIDER_TYPES, BlockStateProviderType.class);
        Kiwi.registerRegistry(ForgeRegistries.FOLIAGE_PLACER_TYPES, FoliagePlacerType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256920_, TrunkPlacerType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256742_, RootPlacerType.class);
        Kiwi.registerRegistry(ForgeRegistries.TREE_DECORATOR_TYPES, TreeDecoratorType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256958_, FeatureSizeType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256737_, Codec.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256914_, Codec.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256885_, Codec.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256898_, Codec.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_257002_, Codec.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256897_, StructureProcessorType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256846_, StructurePoolElementType.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256754_, CatVariant.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256770_, FrogVariant.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256878_, BannerPattern.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_256896_, Instrument.class);
        Kiwi.registerRegistry(BuiltInRegistries.f_279662_, CreativeModeTab.class);
    }

    public static void registerTab(String id, ResourceKey<CreativeModeTab> tab) {
        Validate.isTrue((!GROUPS.containsKey(id) ? 1 : 0) != 0, (String)"Already exists: %s", (Object[])new Object[]{id});
        GROUPS.put(id, (CreativeModeTab)BuiltInRegistries.f_279662_.m_123013_(tab));
    }

    private static void registerTabs() {
        Kiwi.registerTab("building", (ResourceKey<CreativeModeTab>)CreativeModeTabs.f_256788_);
        Kiwi.registerTab("colored", (ResourceKey<CreativeModeTab>)CreativeModeTabs.f_256725_);
        Kiwi.registerTab("combat", (ResourceKey<CreativeModeTab>)CreativeModeTabs.f_256797_);
        Kiwi.registerTab("food", (ResourceKey<CreativeModeTab>)CreativeModeTabs.f_256839_);
        Kiwi.registerTab("functional", (ResourceKey<CreativeModeTab>)CreativeModeTabs.f_256791_);
        Kiwi.registerTab("ingredients", (ResourceKey<CreativeModeTab>)CreativeModeTabs.f_256968_);
        Kiwi.registerTab("natural", (ResourceKey<CreativeModeTab>)CreativeModeTabs.f_256776_);
        Kiwi.registerTab("op", (ResourceKey<CreativeModeTab>)CreativeModeTabs.f_256837_);
        Kiwi.registerTab("redstone", (ResourceKey<CreativeModeTab>)CreativeModeTabs.f_257028_);
        Kiwi.registerTab("spawnEggs", (ResourceKey<CreativeModeTab>)CreativeModeTabs.f_256731_);
        Kiwi.registerTab("tools", (ResourceKey<CreativeModeTab>)CreativeModeTabs.f_256869_);
    }

    static CreativeModeTab getGroup(String path) {
        return GROUPS.computeIfAbsent(path, $ -> (CreativeModeTab)BuiltInRegistries.f_279662_.m_7745_(ResourceLocation.m_135820_((String)path)));
    }

    private static void checkNoGroup(ModuleInfo info, Field field, Object o) {
        if (field.getAnnotation(KiwiModule.NoCategory.class) != null) {
            info.noCategories.add(o);
        }
    }

    public static boolean isLoaded(ResourceLocation module) {
        return KiwiModules.isLoaded(module);
    }

    private static ResourceLocation checkPrefix(String name, String defaultModid) {
        if (name.contains(":")) {
            return new ResourceLocation(name);
        }
        return new ResourceLocation(defaultModid, name);
    }

    @Deprecated
    public static void onTagsUpdated() {
    }

    @Deprecated
    public static boolean areTagsUpdated() {
        return true;
    }

    private void gatherData(GatherDataEvent event) {
        FabricDataGenerator dataGenerator = FabricDataGenerator.create((String)ID, (GatherDataEvent)event);
        new KiwiDataGen().onInitializeDataGenerator(dataGenerator);
    }

    private void init(FMLCommonSetupEvent event) {
        KiwiConfigManager.refresh();
        InitEvent e = new InitEvent((ParallelDispatchEvent)event);
        KiwiModules.fire(m -> m.init(e));
        ModLoadingContext.get().setActiveContainer(null);
        BlockDefinition.registerFactory(SimpleBlockDefinition.Factory.INSTANCE);
    }

    private void clientInit(FMLClientSetupEvent event) {
        ClientInitEvent e = new ClientInitEvent((ParallelDispatchEvent)event);
        KiwiModules.fire(m -> m.clientInit(e));
        ModLoadingContext.get().setActiveContainer(null);
    }

    private void serverInit(ServerStartingEvent event) {
        ServerInitEvent e = new ServerInitEvent();
        KiwiModules.fire(m -> m.serverInit(e));
        event.getServer().m_129880_(Level.f_46428_).m_8895_().m_164861_(Scheduler::load, () -> Scheduler.INSTANCE, "kiwi-schedule");
        ModLoadingContext.get().setActiveContainer(null);
    }

    private void onCommandsRegister(RegisterCommandsEvent event) {
        KiwiCommand.register((CommandDispatcher<CommandSourceStack>)event.getDispatcher(), event.getBuildContext(), event.getCommandSelection());
    }

    private void postInit(InterModProcessEvent event) {
        PostInitEvent e = new PostInitEvent((ParallelDispatchEvent)event);
        KiwiModules.fire(m -> m.postInit(e));
        ModLoadingContext.get().setActiveContainer(null);
        KiwiModules.clear();
    }

    private void loadComplete(FMLLoadCompleteEvent event) {
        Kiwi.registryLookup.cache.invalidateAll();
    }

    @OnlyIn(value=Dist.CLIENT)
    private void registerModelLoader(ModelEvent.RegisterGeometryLoaders event) {
        event.register("retexture", (IGeometryLoader)RetextureModel.Loader.INSTANCE);
    }

    private void onAttachEntity(AttackEntityEvent event) {
        Util.onAttackEntity(event.getEntity(), event.getEntity().m_9236_(), InteractionHand.MAIN_HAND, event.getTarget(), null);
    }

    private static enum LoadingStage {
        UNINITED,
        CONSTRUCTING,
        CONSTRUCTED,
        INITED;

    }

    private static final class Info {
        final ResourceLocation id;
        final String className;
        final List<ResourceLocation> moduleRules = Lists.newLinkedList();

        public Info(ResourceLocation id, String className) {
            this.id = id;
            this.className = className;
        }
    }
}

