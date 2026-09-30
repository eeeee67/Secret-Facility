/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Suppliers
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonElement
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.JsonOps
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.ItemBlockRenderTypes
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.resources.language.LanguageManager
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.locale.Language
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.resources.ResourceManager
 *  net.minecraft.util.CsvOutput
 *  net.minecraft.util.CsvOutput$Builder
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.DoorBlock
 *  net.minecraft.world.level.block.FenceBlock
 *  net.minecraft.world.level.block.FenceGateBlock
 *  net.minecraft.world.level.block.IronBarsBlock
 *  net.minecraft.world.level.block.LeavesBlock
 *  net.minecraft.world.level.block.RotatedPillarBlock
 *  net.minecraft.world.level.block.SandBlock
 *  net.minecraft.world.level.block.SlabBlock
 *  net.minecraft.world.level.block.StairBlock
 *  net.minecraft.world.level.block.TrapDoorBlock
 *  net.minecraft.world.level.block.WallBlock
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  org.jetbrains.annotations.Nullable
 */
package snownee.kiwi.customization.command;

import com.google.common.base.Suppliers;
import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.io.BufferedWriter;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.resources.language.LanguageManager;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.CsvOutput;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SandBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import snownee.kiwi.Kiwi;
import snownee.kiwi.KiwiClientConfig;
import snownee.kiwi.KiwiModule;
import snownee.kiwi.customization.CustomizationRegistries;
import snownee.kiwi.customization.block.KBlockSettings;
import snownee.kiwi.customization.block.component.FrontAndTopComponent;
import snownee.kiwi.customization.block.component.KBlockComponent;
import snownee.kiwi.customization.block.loader.BlockCodecs;
import snownee.kiwi.customization.block.loader.KBlockComponents;
import snownee.kiwi.datagen.GameObjectLookup;
import snownee.kiwi.shadowed.org.yaml.snakeyaml.DumperOptions;
import snownee.kiwi.shadowed.org.yaml.snakeyaml.Yaml;

public class ExportBlocksCommand {
    public static final Supplier<Map<Class<? extends Block>, String>> TEMPLATE_MAPPING = Suppliers.memoize(() -> {
        HashMap map = Maps.newHashMap();
        map.put(StairBlock.class, "stair");
        map.put(SlabBlock.class, "slab");
        map.put(WallBlock.class, "wall");
        map.put(FenceBlock.class, "fence");
        map.put(FenceGateBlock.class, "fence_gate");
        map.put(DoorBlock.class, "door");
        map.put(TrapDoorBlock.class, "trapdoor");
        map.put(IronBarsBlock.class, "iron_bars");
        map.put(RotatedPillarBlock.class, "rotated_pillar");
        map.put(LeavesBlock.class, "leaves");
        map.put(SandBlock.class, "colored_falling");
        return map;
    });
    private static final Map<KBlockSettings, KBlockSettings.MoreInfo> MORE_INFO = Maps.newHashMap();
    private static final Supplier<Yaml> YAML = Suppliers.memoize(() -> {
        DumperOptions dumperOptions = new DumperOptions();
        dumperOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.FLOW);
        return new Yaml(dumperOptions);
    });

    public static void register(LiteralArgumentBuilder<CommandSourceStack> builder) {
        builder.then(((LiteralArgumentBuilder)Commands.m_82127_((String)"blocks").executes(ctx -> ExportBlocksCommand.exportBlocks((CommandSourceStack)ctx.getSource(), BuiltInRegistries.f_257033_.m_7981_((Object)((CommandSourceStack)ctx.getSource()).m_81375_().m_21205_().m_41720_()).m_135827_()))).then(Commands.m_82129_((String)"modId", (ArgumentType)StringArgumentType.string()).executes(ctx -> ExportBlocksCommand.exportBlocks((CommandSourceStack)ctx.getSource(), StringArgumentType.getString((CommandContext)ctx, (String)"modId")))));
    }

    private static int exportBlocks(CommandSourceStack source, String modId) {
        LanguageManager languageManager = Minecraft.m_91087_().m_91102_();
        Language language = null;
        String languageCode = languageManager.m_264236_();
        if (!"en_us".equals(languageCode)) {
            languageManager.m_264110_("en_us");
            ResourceManager resourceManager = Minecraft.m_91087_().m_91098_();
            languageManager.m_6213_(resourceManager);
            language = Language.m_128107_();
            languageManager.m_264110_(languageCode);
            languageManager.m_6213_(resourceManager);
        }
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get("exported_blocks_" + modId + ".csv", new String[0]), new OpenOption[0]);){
            LinkedHashMap row = Maps.newLinkedHashMap();
            row.put("ID", "");
            if (language != null) {
                row.put("Name:en_us", "");
            }
            row.put("Name:" + languageCode, "");
            row.put("Template", "");
            row.put("RenderType", "");
            row.put("LightEmission", "");
            row.put("GlassType", "");
            row.put("SustainsPlant", "");
            row.put("WaterLoggable", "");
            row.put("BaseComponent", "");
            row.put("ExtraComponents", "");
            KBlockSettings.MoreInfo fallbackMoreInfo = new KBlockSettings.MoreInfo(null, null, null);
            if (KiwiClientConfig.exportBlocksMore) {
                row.put("Shape", "");
                row.put("CollisionShape", "");
                row.put("InteractionShape", "");
            }
            row.put("NoCollision", "");
            row.put("NoOcclusion", "");
            Set<KBlockComponent.Type<FrontAndTopComponent>> baseComponents = Set.of(KBlockComponents.DIRECTIONAL.get(), KBlockComponents.HORIZONTAL.get(), KBlockComponents.MOULDING.get(), KBlockComponents.HORIZONTAL_AXIS.get(), KBlockComponents.FRONT_AND_TOP.get());
            Codec componentsCodec = Codec.list((Codec)CustomizationRegistries.BLOCK_COMPONENT.m_194605_().dispatch("type", KBlockComponent::type, KBlockComponent.Type::codec));
            CsvOutput csvOutput = row.keySet().stream().reduce(CsvOutput.m_13619_(), CsvOutput.Builder::m_13630_, (builder1, builder2) -> {
                throw new UnsupportedOperationException();
            }).m_13628_((Writer)writer);
            for (Block block : GameObjectLookup.all(Registries.f_256747_, modId).toList()) {
                KBlockSettings settings;
                Object template = TEMPLATE_MAPPING.get().getOrDefault(block.getClass(), "block");
                if ("ignore".equals(template)) continue;
                if ("door".equals(template) || "trapdoor".equals(template)) {
                    Codec codec = BlockCodecs.get(new ResourceLocation((String)template)).codec();
                    template = (String)template + ExportBlocksCommand.toYaml(codec, block, json -> {
                        json.getAsJsonObject().remove("properties");
                        return json;
                    });
                }
                row.put("Template", template);
                row.put("ID", BuiltInRegistries.f_256975_.m_7981_((Object)block).m_135815_());
                row.put("Name:" + languageCode, block.m_49954_().getString());
                if (language != null && language.m_6722_(block.m_7705_())) {
                    String englishName = language.m_6834_(block.m_7705_());
                    row.put("Name:en_us", englishName);
                    if (englishName.equals(block.m_49954_().getString())) {
                        row.put("Name:" + languageCode, "");
                    }
                }
                KiwiModule.RenderLayer.Layer layer = null;
                RenderType renderType = ItemBlockRenderTypes.m_109282_((BlockState)block.m_49966_());
                if (renderType == RenderType.m_110463_()) {
                    layer = KiwiModule.RenderLayer.Layer.CUTOUT;
                } else if (renderType == RenderType.m_110457_()) {
                    layer = KiwiModule.RenderLayer.Layer.CUTOUT_MIPPED;
                } else if (renderType == RenderType.m_110466_()) {
                    layer = KiwiModule.RenderLayer.Layer.TRANSLUCENT;
                }
                row.put("RenderType", layer == null ? "solid" : layer.name().toLowerCase(Locale.ENGLISH));
                int lightEmission = -1;
                for (BlockState blockState : block.m_49965_().m_61056_()) {
                    if (lightEmission == -1) {
                        lightEmission = blockState.m_60791_();
                        continue;
                    }
                    if (lightEmission == blockState.m_60791_()) continue;
                    lightEmission = -2;
                    row.put("LightEmission", "custom");
                    break;
                }
                if (lightEmission >= 0) {
                    row.put("LightEmission", Integer.toString(lightEmission));
                }
                if ((settings = KBlockSettings.of(block)) == null) {
                    settings = KBlockSettings.empty();
                }
                if (settings.glassType == null) {
                    row.put("GlassType", "");
                } else {
                    row.put("GlassType", settings.glassType.name());
                }
                row.put("WaterLoggable", Boolean.toString(settings.hasComponent(KBlockComponents.WATER_LOGGABLE.get())));
                KBlockComponent.Type baseComponent = settings.components.keySet().stream().filter(baseComponents::contains).findFirst().orElse(null);
                row.put("BaseComponent", baseComponent == null ? "" : CustomizationRegistries.BLOCK_COMPONENT.m_7981_((Object)baseComponent).m_135815_());
                List<KBlockComponent> components = settings.components.values().stream().filter(component -> !KBlockComponents.WATER_LOGGABLE.is(component.type()) && !baseComponents.contains(component.type())).toList();
                if (components.isEmpty()) {
                    row.put("ExtraComponents", "");
                } else {
                    row.put("ExtraComponents", ExportBlocksCommand.toYaml(componentsCodec, components, null));
                }
                if (KiwiClientConfig.exportBlocksMore) {
                    KBlockSettings.MoreInfo moreInfo = MORE_INFO.getOrDefault(settings, fallbackMoreInfo);
                    row.put("Shape", Optional.ofNullable(moreInfo.shape()).map(Object::toString).orElse(""));
                    row.put("CollisionShape", Optional.ofNullable(moreInfo.collisionShape()).map(Object::toString).orElse(""));
                    row.put("InteractionShape", Optional.ofNullable(moreInfo.interactionShape()).map(Object::toString).orElse(""));
                }
                BlockBehaviour.Properties properties = block.f_60439_;
                row.put("NoCollision", Boolean.toString(!properties.f_60884_));
                row.put("NoOcclusion", Boolean.toString(!properties.f_60895_));
                csvOutput.m_13624_((Object[])row.values().toArray(Object[]::new));
            }
        }
        catch (Exception e) {
            Kiwi.LOGGER.error("Failed to export blocks", (Throwable)e);
            source.m_81352_((Component)Component.m_237113_((String)("Failed to export blocks: " + e.getMessage())));
            return 0;
        }
        source.m_288197_(() -> Component.m_237113_((String)"Blocks exported"), false);
        return 1;
    }

    public static void putMoreInfo(KBlockSettings settings, KBlockSettings.MoreInfo moreInfo) {
        MORE_INFO.put(settings, moreInfo);
    }

    public static <T> String toYaml(Codec<T> codec, T value, @Nullable UnaryOperator<JsonElement> decorator) {
        JsonElement json = (JsonElement)codec.encodeStart((DynamicOps)JsonOps.INSTANCE, value).result().orElseThrow();
        if (decorator != null) {
            json = (JsonElement)decorator.apply(json);
        }
        if (json.isJsonObject() && json.getAsJsonObject().size() == 0) {
            return "";
        }
        Yaml yaml = YAML.get();
        return yaml.dump(yaml.load(json.toString())).trim();
    }
}

