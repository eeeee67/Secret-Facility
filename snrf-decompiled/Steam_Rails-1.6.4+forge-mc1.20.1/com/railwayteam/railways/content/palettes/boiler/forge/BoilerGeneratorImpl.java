/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.tterrag.registrate.providers.DataGenContext
 *  com.tterrag.registrate.providers.RegistrateBlockstateProvider
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraftforge.client.model.generators.BlockModelBuilder
 *  net.minecraftforge.client.model.generators.ModelFile
 *  net.minecraftforge.client.model.generators.loaders.ObjModelBuilder
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.palettes.boiler.forge;

import com.railwayteam.railways.content.palettes.boiler.BoilerBlock;
import com.railwayteam.railways.content.palettes.boiler.BoilerGenerator;
import com.railwayteam.railways.registry.CRPalettes;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import java.util.Locale;
import net.minecraft.core.Direction;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.loaders.ObjModelBuilder;
import org.jetbrains.annotations.Nullable;

public class BoilerGeneratorImpl
extends BoilerGenerator {
    protected BoilerGeneratorImpl(@Nullable DyeColor color,  @Nullable CRPalettes.Wrapping wrapping) {
        super(color, wrapping);
    }

    public <T extends Block> ModelFile getModel(DataGenContext<Block, T> ctx, RegistrateBlockstateProvider prov, BlockState state) {
        BoilerBlock.Style style = (BoilerBlock.Style)((Object)state.m_61143_(BoilerBlock.STYLE));
        Direction.Axis axis = (Direction.Axis)state.m_61143_(BoilerBlock.HORIZONTAL_AXIS);
        boolean raised = (Boolean)state.m_61143_((Property)BoilerBlock.RAISED);
        String colorName = this.color == null ? "netherite" : this.color.name().toLowerCase(Locale.ROOT);
        return ((BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)((ObjModelBuilder)((BlockModelBuilder)prov.models().withExistingParent(ctx.getName() + "_" + style.m_7912_() + "_" + axis.m_122477_() + (raised ? "_raised" : ""), prov.modLoc("block/palettes/boiler/boiler"))).customLoader(ObjModelBuilder::begin)).flipV(true).modelLocation(prov.modLoc("models/block/palettes/boiler/boiler_" + axis.m_122477_() + (raised ? "_raised" : "") + ".obj")).end()).texture("front", prov.modLoc("block/palettes/" + colorName + "/" + style.getTexture()))).texture("sides", prov.modLoc("block/palettes/" + colorName + "/" + (this.wrapping != null ? this.wrapping.prefix("wrapped_boiler_side") : "boiler_side")))).texture("particle", prov.modLoc("block/palettes/" + colorName + "/riveted_pillar_top"));
    }

    public static BoilerGenerator create(@Nullable DyeColor color, @Nullable CRPalettes.Wrapping wrapping) {
        return new BoilerGeneratorImpl(color, wrapping);
    }
}

