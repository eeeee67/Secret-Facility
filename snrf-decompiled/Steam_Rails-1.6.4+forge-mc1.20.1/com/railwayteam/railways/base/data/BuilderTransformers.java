/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.AllTags$AllBlockTags
 *  com.simibubi.create.foundation.data.SharedProperties
 *  com.simibubi.create.foundation.data.TagGen
 *  com.simibubi.create.foundation.item.ItemDescription
 *  com.tterrag.registrate.builders.BlockBuilder
 *  com.tterrag.registrate.builders.ItemBuilder
 *  com.tterrag.registrate.providers.DataGenContext
 *  com.tterrag.registrate.providers.RegistrateBlockstateProvider
 *  com.tterrag.registrate.util.nullness.NonNullBiConsumer
 *  com.tterrag.registrate.util.nullness.NonNullUnaryOperator
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.core.Direction
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.RotatedPillarBlock
 *  net.minecraft.world.level.block.SoundType
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.material.MapColor
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.base.data;

import com.railwayteam.railways.base.data.forge.BuilderTransformersImpl;
import com.railwayteam.railways.content.buffer.MonoTrackBufferBlock;
import com.railwayteam.railways.content.buffer.TrackBufferBlock;
import com.railwayteam.railways.content.buffer.headstock.CopycatHeadstockBarsBlock;
import com.railwayteam.railways.content.buffer.headstock.CopycatHeadstockBlock;
import com.railwayteam.railways.content.buffer.headstock.HeadstockBlock;
import com.railwayteam.railways.content.buffer.single_deco.GenericDyeableSingleBufferBlock;
import com.railwayteam.railways.content.buffer.single_deco.LinkPinBlock;
import com.railwayteam.railways.content.conductor.vent.VentBlock;
import com.railwayteam.railways.content.conductor.whistle.ConductorWhistleFlagBlock;
import com.railwayteam.railways.content.coupling.coupler.TrackCouplerBlock;
import com.railwayteam.railways.content.custom_bogeys.blocks.base.CRBogeyBlock;
import com.railwayteam.railways.content.custom_bogeys.special.invisible.InvisibleBogeyBlock;
import com.railwayteam.railways.content.custom_bogeys.special.monobogey.InvisibleMonoBogeyBlock;
import com.railwayteam.railways.content.custom_bogeys.special.monobogey.MonoBogeyBlock;
import com.railwayteam.railways.content.custom_tracks.casing.CasingCollisionBlock;
import com.railwayteam.railways.content.custom_tracks.generic_crossing.GenericCrossingBlock;
import com.railwayteam.railways.content.handcar.HandcarBlock;
import com.railwayteam.railways.content.palettes.boiler.BoilerBlock;
import com.railwayteam.railways.content.palettes.boiler.BoilerGenerator;
import com.railwayteam.railways.content.palettes.smokebox.PalettesSmokeboxBlock;
import com.railwayteam.railways.content.semaphore.SemaphoreBlock;
import com.railwayteam.railways.content.smokestack.block.DieselSmokeStackBlock;
import com.railwayteam.railways.content.smokestack.block.SmokeStackBlock;
import com.railwayteam.railways.content.switches.TrackSwitchBlock;
import com.railwayteam.railways.registry.CRPalettes;
import com.railwayteam.railways.registry.CRTags;
import com.railwayteam.railways.util.ColorUtils;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllTags;
import com.simibubi.create.foundation.data.SharedProperties;
import com.simibubi.create.foundation.data.TagGen;
import com.simibubi.create.foundation.item.ItemDescription;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import com.tterrag.registrate.util.nullness.NonNullUnaryOperator;
import dev.architectury.injectables.annotations.ExpectPlatform;
import java.util.Locale;
import java.util.function.Function;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

public class BuilderTransformers {
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends MonoBogeyBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> monobogey() {
        return BuilderTransformersImpl.monobogey();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends InvisibleBogeyBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> invisibleBogey() {
        return BuilderTransformersImpl.invisibleBogey();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends InvisibleMonoBogeyBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> invisibleMonoBogey() {
        return BuilderTransformersImpl.invisibleMonoBogey();
    }

    @ApiStatus.Internal
    public static <B extends CRBogeyBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> sharedBogey() {
        return b -> ((BlockBuilder)b.initialProperties(SharedProperties::softMetal).properties(p -> p.m_60918_(SoundType.f_56725_)).properties(BlockBehaviour.Properties::m_60955_).transform(TagGen.pickaxeOnly())).tag(new TagKey[]{AllTags.AllBlockTags.SAFE_NBT.tag}).loot((p, l) -> p.m_246125_((Block)l, (ItemLike)AllBlocks.RAILWAY_CASING.get()));
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends CRBogeyBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> standardBogey() {
        return BuilderTransformersImpl.standardBogey();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends CRBogeyBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> wideBogey() {
        return BuilderTransformersImpl.wideBogey();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends CRBogeyBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> narrowBogey() {
        return BuilderTransformersImpl.narrowBogey();
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends SmokeStackBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> smokestack(boolean rotates, ResourceLocation modelLoc) {
        void var1_1;
        return BuilderTransformersImpl.smokestack(rotates, (ResourceLocation)var1_1);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends SemaphoreBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> semaphore() {
        return BuilderTransformersImpl.semaphore();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends TrackCouplerBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> trackCoupler() {
        return BuilderTransformersImpl.trackCoupler();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends TrackSwitchBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> trackSwitch(boolean andesite) {
        return BuilderTransformersImpl.trackSwitch(andesite);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends ConductorWhistleFlagBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> conductorWhistleFlag() {
        return BuilderTransformersImpl.conductorWhistleFlag();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends DieselSmokeStackBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> dieselSmokeStack() {
        return BuilderTransformersImpl.dieselSmokeStack();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends VentBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> conductorVent() {
        return BuilderTransformersImpl.conductorVent();
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static NonNullBiConsumer<DataGenContext<Block, SmokeStackBlock>, RegistrateBlockstateProvider> defaultSmokeStack(String variant, SmokeStackBlock.RotationType rotType) {
        void var1_1;
        return BuilderTransformersImpl.defaultSmokeStack(variant, (SmokeStackBlock.RotationType)var1_1);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends CasingCollisionBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> casingCollision() {
        return BuilderTransformersImpl.casingCollision();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends HandcarBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> handcar() {
        return BuilderTransformersImpl.handcar();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends GenericCrossingBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> genericCrossing() {
        return BuilderTransformersImpl.genericCrossing();
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends Block, P> NonNullUnaryOperator<BlockBuilder<B, P>> locoMetalBase(@Nullable DyeColor color, @Nullable String type) {
        void var1_1;
        return BuilderTransformersImpl.locoMetalBase(color, (String)var1_1);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends RotatedPillarBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> locoMetalPillar(@Nullable DyeColor color) {
        return BuilderTransformersImpl.locoMetalPillar(color);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends PalettesSmokeboxBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> locoMetalSmokeBox(@Nullable DyeColor color) {
        return BuilderTransformersImpl.locoMetalSmokeBox(color);
    }

    public static <B extends BoilerBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> locoMetalBoiler(@Nullable DyeColor color, @Nullable CRPalettes.Wrapping wrapping) {
        return b -> ((BlockBuilder)((BlockBuilder)b.initialProperties(SharedProperties::softMetal).properties(p -> p.m_284180_(ColorUtils.mapColorFromDye(color, MapColor.f_283927_)).m_60918_(SoundType.f_56725_).m_60955_()).tag(new TagKey[]{CRTags.AllBlockTags.LOCOMETAL.tag}).tag(new TagKey[]{CRTags.AllBlockTags.LOCOMETAL_BOILERS.tag}).tag(new TagKey[]{AllTags.AllBlockTags.COPYCAT_DENY.tag}).transform(TagGen.pickaxeOnly())).onRegisterAfter(Registries.f_256913_, v -> ItemDescription.useKey((ItemLike)v, (String)"block.railways.boiler"))).blockstate((arg_0, arg_1) -> ((BoilerGenerator)BoilerGenerator.create(color, wrapping)).generate(arg_0, arg_1));
    }

    public static String colorNameUnderscore(@Nullable DyeColor color) {
        return color == null ? "" : color.name().toLowerCase(Locale.ROOT) + "_";
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends Block, P> NonNullUnaryOperator<BlockBuilder<B, P>> variantBuffer() {
        return BuilderTransformersImpl.variantBuffer();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <I extends Item, P> NonNullUnaryOperator<ItemBuilder<I, P>> variantBufferItem() {
        return BuilderTransformersImpl.variantBufferItem();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends CopycatHeadstockBarsBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> copycatHeadstockBars() {
        return BuilderTransformersImpl.copycatHeadstockBars();
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends TrackBufferBlock<?>, P> NonNullUnaryOperator<BlockBuilder<B, P>> bufferBlockState(Function<BlockState, ResourceLocation> modelFunc, Function<BlockState, Direction> facingFunc) {
        void var1_1;
        return BuilderTransformersImpl.bufferBlockState(modelFunc, (Function<BlockState, Direction>)var1_1);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends MonoTrackBufferBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> monoBuffer() {
        return BuilderTransformersImpl.monoBuffer();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends LinkPinBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> linkAndPin() {
        return BuilderTransformersImpl.linkAndPin();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends HeadstockBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> headstock() {
        return BuilderTransformersImpl.headstock();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends Block, P> NonNullUnaryOperator<BlockBuilder<B, P>> invisibleBlockState() {
        return BuilderTransformersImpl.invisibleBlockState();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends CopycatHeadstockBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> copycatHeadstock() {
        return BuilderTransformersImpl.copycatHeadstock();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <I extends Item, P> NonNullUnaryOperator<ItemBuilder<I, P>> copycatHeadstockItem() {
        return BuilderTransformersImpl.copycatHeadstockItem();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends GenericDyeableSingleBufferBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> bigBuffer() {
        return BuilderTransformersImpl.bigBuffer();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static <B extends GenericDyeableSingleBufferBlock, P> NonNullUnaryOperator<BlockBuilder<B, P>> smallBuffer() {
        return BuilderTransformersImpl.smallBuffer();
    }
}

