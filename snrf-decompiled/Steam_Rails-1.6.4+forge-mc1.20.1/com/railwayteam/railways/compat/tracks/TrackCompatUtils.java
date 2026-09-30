/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.jozufozu.flywheel.core.PartialModel
 *  com.simibubi.create.AllTags$AllBlockTags
 *  com.simibubi.create.content.trains.track.TrackBlock
 *  com.simibubi.create.content.trains.track.TrackBlockItem
 *  com.simibubi.create.content.trains.track.TrackMaterial
 *  com.simibubi.create.content.trains.track.TrackMaterialFactory
 *  com.simibubi.create.content.trains.track.TrackModel
 *  com.simibubi.create.foundation.data.CreateRegistrate
 *  com.simibubi.create.foundation.data.SharedProperties
 *  com.tterrag.registrate.builders.BlockBuilder
 *  com.tterrag.registrate.providers.DataGenContext
 *  com.tterrag.registrate.providers.RegistrateBlockstateProvider
 *  com.tterrag.registrate.util.entry.BlockEntry
 *  com.tterrag.registrate.util.nullness.NonNullBiConsumer
 *  com.tterrag.registrate.util.nullness.NonNullConsumer
 *  com.tterrag.registrate.util.nullness.NonNullSupplier
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.world.item.CreativeModeTabs
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.SoundType
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.material.MapColor
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package com.railwayteam.railways.compat.tracks;

import com.google.common.collect.ImmutableSet;
import com.jozufozu.flywheel.core.PartialModel;
import com.railwayteam.railways.Railways;
import com.railwayteam.railways.base.data.CRTagGen;
import com.railwayteam.railways.compat.Mods;
import com.railwayteam.railways.compat.tracks.CompatTrackBlockStateGenerator;
import com.railwayteam.railways.compat.tracks.GenericTrackCompat;
import com.railwayteam.railways.config.CRConfigs;
import com.railwayteam.railways.mixin.AccessorTrackMaterialFactory;
import com.railwayteam.railways.multiloader.CommonTags;
import com.railwayteam.railways.registry.CRTrackMaterials;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.trains.track.TrackBlock;
import com.simibubi.create.content.trains.track.TrackBlockItem;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.content.trains.track.TrackMaterialFactory;
import com.simibubi.create.content.trains.track.TrackModel;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.SharedProperties;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import com.tterrag.registrate.util.nullness.NonNullConsumer;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import java.util.Locale;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.ApiStatus;

public abstract class TrackCompatUtils {
    public static final Set<String> TRACK_COMPAT_MODS = ImmutableSet.of((Object)"hexcasting", (Object)"byg", (Object)"blue_skies", (Object)"twilightforest", (Object)"biomesoplenty", (Object)"natures_spirit", (Object[])new String[]{"create_dd", "quark", "tfc"});
    private static final CreateRegistrate REGISTRATE = Railways.registrate();

    public static boolean anyLoaded() {
        if (GenericTrackCompat.isDataGen() || ((Boolean)CRConfigs.common().registerMissingTracks.get()).booleanValue()) {
            return true;
        }
        for (String mod : TRACK_COMPAT_MODS) {
            if (!Mods.valueOf((String)mod.toUpperCase((Locale)Locale.ROOT)).isLoaded) continue;
            return true;
        }
        return false;
    }

    @ApiStatus.Internal
    public static boolean mixinSkipLootLoading(ResourceLocation resourceLocation) {
        if (resourceLocation.m_135827_().equals("railways")) {
            for (String compatMod : TRACK_COMPAT_MODS) {
                if (!resourceLocation.m_135815_().startsWith("blocks/track_" + compatMod)) continue;
                return !GenericTrackCompat.get(compatMod).shouldRegisterMissing();
            }
        }
        return false;
    }

    public static BlockEntry<TrackBlock> makeTrack(TrackMaterial material) {
        return TrackCompatUtils.makeTrack(material, (NonNullBiConsumer<DataGenContext<Block, TrackBlock>, RegistrateBlockstateProvider>)((NonNullBiConsumer)(arg_0, arg_1) -> ((CompatTrackBlockStateGenerator)CompatTrackBlockStateGenerator.create()).generate(arg_0, arg_1)));
    }

    public static BlockEntry<TrackBlock> makeTrack(TrackMaterial material, boolean hideInCreativeTabs) {
        return TrackCompatUtils.makeTrack(material, (NonNullBiConsumer<DataGenContext<Block, TrackBlock>, RegistrateBlockstateProvider>)((NonNullBiConsumer)(arg_0, arg_1) -> ((CompatTrackBlockStateGenerator)CompatTrackBlockStateGenerator.create()).generate(arg_0, arg_1)), (NonNullConsumer<? super TrackBlock>)((NonNullConsumer)t -> {}), p -> p, hideInCreativeTabs);
    }

    public static BlockEntry<TrackBlock> makeTrack(TrackMaterial material, NonNullBiConsumer<DataGenContext<Block, TrackBlock>, RegistrateBlockstateProvider> blockstateGen) {
        return TrackCompatUtils.makeTrack(material, blockstateGen, (NonNullConsumer<? super TrackBlock>)((NonNullConsumer)t -> {}));
    }

    public static BlockEntry<TrackBlock> makeTrack(TrackMaterial material, NonNullBiConsumer<DataGenContext<Block, TrackBlock>, RegistrateBlockstateProvider> blockstateGen, NonNullConsumer<? super TrackBlock> onRegister) {
        return TrackCompatUtils.makeTrack(material, blockstateGen, onRegister, p -> p);
    }

    public static BlockEntry<TrackBlock> makeTrack(TrackMaterial material, NonNullBiConsumer<DataGenContext<Block, TrackBlock>, RegistrateBlockstateProvider> blockstateGen, Function<BlockBehaviour.Properties, BlockBehaviour.Properties> collectProperties) {
        return TrackCompatUtils.makeTrack(material, blockstateGen, (NonNullConsumer<? super TrackBlock>)((NonNullConsumer)t -> {}), collectProperties);
    }

    public static BlockEntry<TrackBlock> makeTrack(TrackMaterial material, NonNullBiConsumer<DataGenContext<Block, TrackBlock>, RegistrateBlockstateProvider> blockstateGen, NonNullConsumer<? super TrackBlock> onRegister, Function<BlockBehaviour.Properties, BlockBehaviour.Properties> collectProperties) {
        return TrackCompatUtils.makeTrack(material, blockstateGen, onRegister, collectProperties, false);
    }

    public static BlockEntry<TrackBlock> makeTrack(TrackMaterial material, NonNullBiConsumer<DataGenContext<Block, TrackBlock>, RegistrateBlockstateProvider> blockstateGen, NonNullConsumer<? super TrackBlock> onRegister, Function<BlockBehaviour.Properties, BlockBehaviour.Properties> collectProperties, boolean hideInCreativeTabs) {
        String owningMod = material.id.m_135827_();
        String name = "track_" + owningMod + "_" + material.resourceName();
        CRTagGen.addOptionalTag(Railways.asResource(name), AllTags.AllBlockTags.TRACKS.tag, CommonTags.RELOCATION_NOT_SUPPORTED.forge, CommonTags.RELOCATION_NOT_SUPPORTED.fabric, BlockTags.f_144282_);
        if (material.trackType != CRTrackMaterials.CRTrackType.MONORAIL) {
            CRTagGen.addOptionalTag(Railways.asResource(name), AllTags.AllBlockTags.GIRDABLE_TRACKS.tag);
        }
        return ((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block(name, arg_0 -> ((TrackMaterial)material).createBlock(arg_0)).initialProperties(SharedProperties::stone).properties(p -> ((BlockBehaviour.Properties)collectProperties.apply((BlockBehaviour.Properties)p)).m_284180_(MapColor.f_283906_).m_60978_(0.8f).m_60918_(SoundType.f_56743_).m_60955_()).addLayer(() -> RenderType::m_110457_).blockstate(blockstateGen).lang(material.langName + " Train Track").onRegister(onRegister)).onRegister(CreateRegistrate.blockModel(() -> TrackModel::new))).onRegister(CRTrackMaterials::addToBlockEntityType)).item(TrackBlockItem::new).removeTab(hideInCreativeTabs ? null : CreativeModeTabs.f_256750_).model((c, p) -> p.generated((NonNullSupplier)c, new ResourceLocation[]{new ResourceLocation(owningMod, "item/track/track_" + material.resourceName())})).build()).register();
    }

    public static TrackMaterial buildCompatModels(GenericTrackCompat trackCompat, TrackMaterialFactory factory) {
        String namespace = ((AccessorTrackMaterialFactory)factory).getId().m_135827_();
        String path = ((AccessorTrackMaterialFactory)factory).getId().m_135815_();
        String prefix = "block/track/compat/" + namespace + "/" + path + "/";
        TrackMaterialFactory materialFactory = factory.customModels(() -> () -> new PartialModel(Railways.asResource(prefix + "tie")), () -> () -> new PartialModel(Railways.asResource(prefix + "segment_left")), () -> () -> new PartialModel(Railways.asResource(prefix + "segment_right")));
        String customLang = trackCompat.getLang(path);
        if (!path.equals(customLang)) {
            materialFactory.lang(customLang);
        }
        return materialFactory.build();
    }
}

