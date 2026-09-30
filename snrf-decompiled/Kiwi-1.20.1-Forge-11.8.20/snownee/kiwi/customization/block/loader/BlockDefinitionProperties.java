/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.level.block.state.BlockBehaviour$OffsetType
 *  net.minecraft.world.level.block.state.BlockBehaviour$StateArgumentPredicate
 *  net.minecraft.world.level.block.state.BlockBehaviour$StatePredicate
 *  net.minecraft.world.level.material.PushReaction
 */
package snownee.kiwi.customization.block.loader;

import com.google.common.collect.Lists;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import snownee.kiwi.KiwiModule;
import snownee.kiwi.customization.block.GlassType;
import snownee.kiwi.customization.block.behavior.CanSurviveHandler;
import snownee.kiwi.customization.block.behavior.CanSurviveHandlerCodec;
import snownee.kiwi.customization.block.component.KBlockComponent;
import snownee.kiwi.customization.block.loader.KMaterial;
import snownee.kiwi.util.codec.CustomizationCodecs;

public record BlockDefinitionProperties(List<Either<KBlockComponent, String>> components, Optional<KMaterial> material, Optional<GlassType> glassType, Optional<KiwiModule.RenderLayer.Layer> renderType, Optional<ResourceLocation> colorProvider, Optional<ResourceLocation> shape, Optional<ResourceLocation> collisionShape, Optional<ResourceLocation> interactionShape, Optional<CanSurviveHandler> canSurviveHandler, PartialVanillaProperties vanillaProperties) {
    public static MapCodec<BlockDefinitionProperties> mapCodec(MapCodec<Optional<KMaterial>> materialCodec) {
        return RecordCodecBuilder.mapCodec((T instance) -> instance.group((App)CustomizationCodecs.strictOptionalField(Codec.either(KBlockComponent.DIRECT_CODEC, (Codec)Codec.STRING).listOf(), "components", List.of()).forGetter(BlockDefinitionProperties::components), (App)materialCodec.forGetter(BlockDefinitionProperties::material), (App)CustomizationCodecs.strictOptionalField(CustomizationCodecs.GLASS_TYPE_CODEC, "glass_type").forGetter(BlockDefinitionProperties::glassType), (App)CustomizationCodecs.strictOptionalField(CustomizationCodecs.RENDER_TYPE, "render_type").forGetter(BlockDefinitionProperties::renderType), (App)CustomizationCodecs.strictOptionalField(ResourceLocation.f_135803_, "color_provider").forGetter(BlockDefinitionProperties::colorProvider), (App)CustomizationCodecs.strictOptionalField(ResourceLocation.f_135803_, "shape").forGetter(BlockDefinitionProperties::shape), (App)CustomizationCodecs.strictOptionalField(ResourceLocation.f_135803_, "collision_shape").forGetter(BlockDefinitionProperties::collisionShape), (App)CustomizationCodecs.strictOptionalField(ResourceLocation.f_135803_, "interaction_shape").forGetter(BlockDefinitionProperties::interactionShape), (App)CustomizationCodecs.strictOptionalField(new CanSurviveHandlerCodec(), "can_survive_handler").forGetter(BlockDefinitionProperties::canSurviveHandler), (App)PartialVanillaProperties.MAP_CODEC.forGetter(BlockDefinitionProperties::vanillaProperties)).apply((Applicative)instance, BlockDefinitionProperties::new));
    }

    public static MapCodec<Optional<BlockDefinitionProperties>> mapCodecField(MapCodec<Optional<KMaterial>> materialCodec) {
        return CustomizationCodecs.strictOptionalField(BlockDefinitionProperties.mapCodec(materialCodec).codec(), "properties");
    }

    public BlockDefinitionProperties merge(BlockDefinitionProperties templateProps) {
        ArrayList components;
        if (this.components.isEmpty()) {
            components = templateProps.components;
        } else if (templateProps.components.isEmpty()) {
            components = this.components;
        } else {
            components = Lists.newArrayListWithExpectedSize((int)(this.components.size() + templateProps.components.size()));
            components.addAll(this.components);
            components.addAll(templateProps.components);
        }
        return new BlockDefinitionProperties(components, BlockDefinitionProperties.or(this.material, templateProps.material), BlockDefinitionProperties.or(this.glassType, templateProps.glassType), BlockDefinitionProperties.or(this.renderType, templateProps.renderType), BlockDefinitionProperties.or(this.colorProvider, templateProps.colorProvider), BlockDefinitionProperties.or(this.shape, templateProps.shape), BlockDefinitionProperties.or(this.collisionShape, templateProps.collisionShape), BlockDefinitionProperties.or(this.interactionShape, templateProps.interactionShape), BlockDefinitionProperties.or(this.canSurviveHandler, templateProps.canSurviveHandler), this.vanillaProperties.merge(templateProps.vanillaProperties));
    }

    private static <T> Optional<T> or(Optional<T> a, Optional<T> b) {
        return a.isPresent() ? a : b;
    }

    public record PartialVanillaProperties(Optional<Boolean> noCollision, Optional<Boolean> isRandomlyTicking, Optional<Integer> lightEmission, Optional<Boolean> dynamicShape, Optional<Boolean> noOcclusion, Optional<PushReaction> pushReaction, Optional<BlockBehaviour.OffsetType> offsetType, Optional<Boolean> replaceable, Optional<BlockBehaviour.StateArgumentPredicate<EntityType<?>>> isValidSpawn, Optional<BlockBehaviour.StatePredicate> isRedstoneConductor, Optional<BlockBehaviour.StatePredicate> isSuffocating, Optional<BlockBehaviour.StatePredicate> isViewBlocking, Optional<BlockBehaviour.StatePredicate> hasPostProcess, Optional<BlockBehaviour.StatePredicate> emissiveRendering) {
        public static final MapCodec<PartialVanillaProperties> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.optionalFieldOf("no_collision").forGetter(PartialVanillaProperties::noCollision), (App)Codec.BOOL.optionalFieldOf("is_randomly_ticking").forGetter(PartialVanillaProperties::isRandomlyTicking), (App)Codec.INT.optionalFieldOf("light_emission").forGetter(PartialVanillaProperties::lightEmission), (App)Codec.BOOL.optionalFieldOf("dynamic_shape").forGetter(PartialVanillaProperties::dynamicShape), (App)Codec.BOOL.optionalFieldOf("no_occlusion").forGetter(PartialVanillaProperties::noOcclusion), (App)CustomizationCodecs.PUSH_REACTION.optionalFieldOf("push_reaction").forGetter(PartialVanillaProperties::pushReaction), (App)CustomizationCodecs.OFFSET_TYPE.optionalFieldOf("offset_function").forGetter(PartialVanillaProperties::offsetType), (App)Codec.BOOL.optionalFieldOf("replaceable").forGetter(PartialVanillaProperties::replaceable), (App)CustomizationCodecs.stateArgumentPredicate().optionalFieldOf("is_valid_spawn").forGetter(PartialVanillaProperties::isValidSpawn), (App)CustomizationCodecs.STATE_PREDICATE.optionalFieldOf("is_redstone_conductor").forGetter(PartialVanillaProperties::isRedstoneConductor), (App)CustomizationCodecs.STATE_PREDICATE.optionalFieldOf("is_suffocating").forGetter(PartialVanillaProperties::isSuffocating), (App)CustomizationCodecs.STATE_PREDICATE.optionalFieldOf("is_view_blocking").forGetter(PartialVanillaProperties::isViewBlocking), (App)CustomizationCodecs.STATE_PREDICATE.optionalFieldOf("has_post_process").forGetter(PartialVanillaProperties::hasPostProcess), (App)CustomizationCodecs.STATE_PREDICATE.optionalFieldOf("emissive_rendering").forGetter(PartialVanillaProperties::emissiveRendering)).apply((Applicative)instance, PartialVanillaProperties::new));

        public PartialVanillaProperties merge(PartialVanillaProperties templateProps) {
            return new PartialVanillaProperties(BlockDefinitionProperties.or(this.noCollision, templateProps.noCollision), BlockDefinitionProperties.or(this.isRandomlyTicking, templateProps.isRandomlyTicking), BlockDefinitionProperties.or(this.lightEmission, templateProps.lightEmission), BlockDefinitionProperties.or(this.dynamicShape, templateProps.dynamicShape), BlockDefinitionProperties.or(this.noOcclusion, templateProps.noOcclusion), BlockDefinitionProperties.or(this.pushReaction, templateProps.pushReaction), BlockDefinitionProperties.or(this.offsetType, templateProps.offsetType), BlockDefinitionProperties.or(this.replaceable, templateProps.replaceable), BlockDefinitionProperties.or(this.isValidSpawn, templateProps.isValidSpawn), BlockDefinitionProperties.or(this.isRedstoneConductor, templateProps.isRedstoneConductor), BlockDefinitionProperties.or(this.isSuffocating, templateProps.isSuffocating), BlockDefinitionProperties.or(this.isViewBlocking, templateProps.isViewBlocking), BlockDefinitionProperties.or(this.hasPostProcess, templateProps.hasPostProcess), BlockDefinitionProperties.or(this.emissiveRendering, templateProps.emissiveRendering));
        }
    }
}

