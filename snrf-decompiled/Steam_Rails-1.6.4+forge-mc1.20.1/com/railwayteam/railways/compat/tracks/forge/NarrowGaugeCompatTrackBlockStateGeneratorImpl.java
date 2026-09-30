/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.track.TrackBlock
 *  com.simibubi.create.content.trains.track.TrackMaterial
 *  com.simibubi.create.content.trains.track.TrackShape
 *  com.tterrag.registrate.providers.DataGenContext
 *  com.tterrag.registrate.providers.RegistrateBlockstateProvider
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraftforge.client.model.generators.BlockModelBuilder
 *  net.minecraftforge.client.model.generators.ModelFile
 */
package com.railwayteam.railways.compat.tracks.forge;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.compat.tracks.NarrowGaugeCompatTrackBlockStateGenerator;
import com.simibubi.create.content.trains.track.TrackBlock;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.content.trains.track.TrackShape;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import java.util.HashMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile;

public class NarrowGaugeCompatTrackBlockStateGeneratorImpl
extends NarrowGaugeCompatTrackBlockStateGenerator {
    public <T extends Block> ModelFile getModel(DataGenContext<Block, T> ctx, RegistrateBlockstateProvider prov, BlockState state) {
        TrackShape value = (TrackShape)state.m_61143_((Property)TrackBlock.SHAPE);
        TrackMaterial material = ((TrackBlock)ctx.getEntry()).getMaterial();
        if (value == TrackShape.NONE) {
            return prov.models().getExistingFile(prov.mcLoc("block/air"));
        }
        String textureModId = material.id.m_135827_();
        String resName = material.resourceName().replaceFirst("_narrow", "");
        String texturePrefix = "block/track/" + resName + "/";
        String outputPrefix = "block/track/compat/" + material.id.m_135827_() + "/" + material.resourceName() + "/";
        HashMap<String, String> textureMap = new HashMap<String, String>();
        switch (value) {
            case TE: 
            case TN: 
            case TS: 
            case TW: {
                textureMap.put("1", "portal_track_");
                textureMap.put("2", "portal_track_mip_");
                textureMap.put("3", "standard_track_");
                break;
            }
            case AE: 
            case AW: 
            case AN: 
            case AS: {
                textureMap.put("0", "standard_track_");
                textureMap.put("1", "standard_track_mip_");
                break;
            }
            case CR_O: 
            case XO: 
            case ZO: 
            case ND: 
            case PD: 
            case CR_D: 
            case CR_NDX: 
            case CR_NDZ: 
            case CR_PDX: 
            case CR_PDZ: {
                textureMap.put("1", "standard_track_");
                textureMap.put("2", "standard_track_mip_");
                textureMap.put("3", "standard_track_crossing_");
                break;
            }
            default: {
                textureMap.put("0", "standard_track_");
                textureMap.put("1", "standard_track_mip_");
                textureMap.put("2", "standard_track_crossing_");
            }
        }
        BlockModelBuilder builder = (BlockModelBuilder)((BlockModelBuilder)prov.models().withExistingParent(outputPrefix + value.getModel(), Railways.asResource("block/narrow_gauge_base/" + value.getModel()))).texture("particle", material.particle);
        for (String k : textureMap.keySet()) {
            builder = (BlockModelBuilder)builder.texture(k, new ResourceLocation(textureModId, texturePrefix + (String)textureMap.get(k) + resName));
        }
        for (String k : new String[]{"segment_left", "segment_right", "tie"}) {
            ((BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)prov.models().withExistingParent(outputPrefix + k, Railways.asResource("block/narrow_gauge_base/" + k))).texture("0", new ResourceLocation(textureModId, texturePrefix + "standard_track_" + resName))).texture("1", new ResourceLocation(textureModId, texturePrefix + "standard_track_mip_" + resName))).texture("particle", material.particle);
        }
        return builder;
    }

    public static NarrowGaugeCompatTrackBlockStateGenerator create() {
        return new NarrowGaugeCompatTrackBlockStateGeneratorImpl();
    }
}

