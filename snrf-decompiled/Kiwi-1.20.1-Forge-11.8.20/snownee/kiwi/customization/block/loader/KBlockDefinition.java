/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 */
package snownee.kiwi.customization.block.loader;

import com.google.common.base.Preconditions;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import java.util.Optional;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import snownee.kiwi.Kiwi;
import snownee.kiwi.customization.CustomizationRegistries;
import snownee.kiwi.customization.block.KBlockSettings;
import snownee.kiwi.customization.block.behavior.BlockBehaviorRegistry;
import snownee.kiwi.customization.block.component.KBlockComponent;
import snownee.kiwi.customization.block.loader.BlockDefinitionProperties;
import snownee.kiwi.customization.block.loader.ConfiguredBlockTemplate;
import snownee.kiwi.customization.block.loader.KBlockComponents;
import snownee.kiwi.customization.block.loader.KBlockTemplate;
import snownee.kiwi.customization.block.loader.KMaterial;
import snownee.kiwi.customization.shape.BlockShapeType;
import snownee.kiwi.customization.shape.ChoicesShape;
import snownee.kiwi.customization.shape.ConfiguringShape;
import snownee.kiwi.customization.shape.DirectionalShape;
import snownee.kiwi.customization.shape.HorizontalShape;
import snownee.kiwi.customization.shape.MouldingShape;
import snownee.kiwi.customization.shape.ShapeGenerator;
import snownee.kiwi.customization.shape.ShapeStorage;
import snownee.kiwi.loader.Platform;
import snownee.kiwi.util.VanillaActions;
import snownee.kiwi.util.VoxelUtil;
import snownee.kiwi.util.codec.CustomizationCodecs;

public record KBlockDefinition(ConfiguredBlockTemplate template, BlockDefinitionProperties properties) {
    public KBlockDefinition(ConfiguredBlockTemplate template, BlockDefinitionProperties properties) {
        this.template = template;
        this.properties = template.template().properties().map(properties::merge).orElse(properties);
    }

    public static Codec<KBlockDefinition> codec(Map<ResourceLocation, KBlockTemplate> templates, MapCodec<Optional<KMaterial>> materialCodec) {
        KBlockTemplate defaultTemplate = templates.get(new ResourceLocation("block"));
        Preconditions.checkNotNull((Object)defaultTemplate);
        ConfiguredBlockTemplate defaultConfiguredTemplate = new ConfiguredBlockTemplate(defaultTemplate);
        return RecordCodecBuilder.create(instance -> instance.group((App)CustomizationCodecs.strictOptionalField(ConfiguredBlockTemplate.codec(templates), "template", defaultConfiguredTemplate).forGetter(KBlockDefinition::template), (App)BlockDefinitionProperties.mapCodec(materialCodec).forGetter(KBlockDefinition::properties)).apply((Applicative)instance, KBlockDefinition::new));
    }

    public KBlockSettings.Builder createSettings(ResourceLocation id, ShapeStorage shapes) {
        KBlockSettings.Builder builder = KBlockSettings.builder();
        this.properties.glassType().ifPresent(builder::glassType);
        BlockDefinitionProperties.PartialVanillaProperties vanilla = this.properties.vanillaProperties();
        builder.configure($ -> {
            vanilla.lightEmission().ifPresent(i -> $.m_60953_($$ -> i));
            vanilla.pushReaction().ifPresent(arg_0 -> ((BlockBehaviour.Properties)$).m_278166_(arg_0));
            vanilla.emissiveRendering().ifPresent(arg_0 -> ((BlockBehaviour.Properties)$).m_60991_(arg_0));
            vanilla.hasPostProcess().ifPresent(arg_0 -> ((BlockBehaviour.Properties)$).m_60982_(arg_0));
            vanilla.isRedstoneConductor().ifPresent(arg_0 -> ((BlockBehaviour.Properties)$).m_60924_(arg_0));
            vanilla.isSuffocating().ifPresent(arg_0 -> ((BlockBehaviour.Properties)$).m_60960_(arg_0));
            vanilla.isViewBlocking().ifPresent(arg_0 -> ((BlockBehaviour.Properties)$).m_60971_(arg_0));
            vanilla.isValidSpawn().ifPresent(arg_0 -> ((BlockBehaviour.Properties)$).m_60922_(arg_0));
            vanilla.offsetType().ifPresent(arg_0 -> ((BlockBehaviour.Properties)$).m_222979_(arg_0));
            if (vanilla.noCollision().orElse(false).booleanValue()) {
                $.m_60910_();
            }
            if (vanilla.noOcclusion().orElse(this.properties.glassType().isPresent()).booleanValue()) {
                $.m_60955_();
            }
            if (vanilla.isRandomlyTicking().orElse(false).booleanValue()) {
                $.m_60977_();
            }
            if (vanilla.dynamicShape().orElse(false).booleanValue()) {
                $.m_60988_();
            }
            if (vanilla.replaceable().orElse(false).booleanValue()) {
                $.m_280170_();
            }
        });
        this.properties.material().ifPresent(mat -> builder.configure($ -> {
            $.m_60913_(mat.destroyTime(), mat.explosionResistance());
            $.m_60918_(mat.soundType());
            $.m_280658_(mat.instrument());
            $.m_284180_(mat.defaultMapColor());
            if (mat.ignitedByLava()) {
                $.m_278183_();
            }
            if (mat.requiresCorrectToolForDrops()) {
                $.m_60999_();
            }
        }));
        if (this.properties.material().isEmpty()) {
            builder.configure($ -> $.m_60913_(2.0f, 3.0f));
        }
        this.properties.canSurviveHandler().ifPresent(builder::canSurviveHandler);
        for (Either<KBlockComponent, String> component : this.properties.components()) {
            if (component.left().isPresent()) {
                builder.component((KBlockComponent)component.left().get());
                continue;
            }
            String s = (String)component.right().orElseThrow();
            boolean remove = s.startsWith("-");
            if (remove) {
                s = s.substring(1);
            }
            KBlockComponent.Type type = (KBlockComponent.Type)CustomizationRegistries.BLOCK_COMPONENT.m_7745_(new ResourceLocation(s));
            Preconditions.checkNotNull((Object)type, (String)"Unknown component type %s", (Object)s);
            if (remove) {
                builder.removeComponent(type);
                continue;
            }
            builder.component(KBlockComponents.getSimpleInstance(type));
        }
        if (!Platform.isDataGen()) {
            this.deriveAndSetShape(shapes, builder, BlockShapeType.MAIN, this.properties.shape());
            this.deriveAndSetShape(shapes, builder, BlockShapeType.COLLISION, this.properties.collisionShape());
            this.deriveAndSetShape(shapes, builder, BlockShapeType.INTERACTION, this.properties.interactionShape());
        }
        return builder;
    }

    public Block createBlock(ResourceLocation id, ShapeStorage shapes) {
        KBlockSettings.Builder builder = this.createSettings(id, shapes);
        Block block = this.template.template().createBlock(id, builder.get(), this.template.json());
        KBlockDefinition.setConfiguringShape(block);
        this.properties.material().ifPresent(mat -> VanillaActions.setFireInfo(block, mat.igniteOdds(), mat.burnOdds()));
        KBlockSettings settings = KBlockSettings.of(block);
        BlockBehaviorRegistry behaviorRegistry = BlockBehaviorRegistry.getInstance();
        for (KBlockComponent component : settings.components.values()) {
            behaviorRegistry.setContext(block);
            component.addBehaviors(behaviorRegistry);
        }
        behaviorRegistry.setContext(null);
        return block;
    }

    public static void setConfiguringShape(Block block) {
        KBlockSettings settings = KBlockSettings.of(block);
        if (settings == null) {
            return;
        }
        for (BlockShapeType shapeType : BlockShapeType.VALUES) {
            ConfiguringShape shape = settings.removeIfPossible(shapeType);
            if (shape == null) continue;
            shape.configure(block, shapeType);
        }
    }

    private void deriveAndSetShape(ShapeStorage shapes, KBlockSettings.Builder builder, BlockShapeType type, Optional<ResourceLocation> shapeId) {
        if (shapeId.isEmpty()) {
            return;
        }
        ShapeGenerator shape = shapes.get(shapeId.get());
        if (shape == null) {
            Kiwi.LOGGER.warn("Shape {} is not registered", (Object)shapeId.get());
            return;
        }
        if (shape.getClass() != ShapeGenerator.Unit.class) {
            builder.shape(type, shape);
            return;
        }
        if (builder.hasComponent(KBlockComponents.HORIZONTAL.getOrCreate())) {
            shape = shapes.transform(shape, KBlockComponents.HORIZONTAL.getOrCreate(), HorizontalShape::create);
        } else if (builder.hasComponent(KBlockComponents.DIRECTIONAL.getOrCreate())) {
            shape = shapes.transform(shape, KBlockComponents.DIRECTIONAL.getOrCreate(), $ -> DirectionalShape.create($, "facing"));
        } else if (builder.hasComponent(KBlockComponents.MOULDING.getOrCreate())) {
            shape = shapes.transform(shape, KBlockComponents.MOULDING.getOrCreate(), MouldingShape::create);
        } else if (builder.hasComponent(KBlockComponents.FRONT_AND_TOP.getOrCreate())) {
            shape = shapes.transform(shape, KBlockComponents.FRONT_AND_TOP.getOrCreate(), $ -> DirectionalShape.create($, "orientation"));
        } else if (builder.hasComponent(KBlockComponents.HORIZONTAL_AXIS.getOrCreate())) {
            shape = shapes.transform(shape, KBlockComponents.HORIZONTAL_AXIS.getOrCreate(), $ -> ChoicesShape.chooseOneProperty(BlockStateProperties.f_61364_, Map.of(Direction.Axis.X, $, Direction.Axis.Z, ShapeGenerator.unit(VoxelUtil.rotateHorizontal(ShapeGenerator.Unit.unboxOrThrow($), Direction.EAST)))));
        }
        builder.shape(type, shape);
    }
}

