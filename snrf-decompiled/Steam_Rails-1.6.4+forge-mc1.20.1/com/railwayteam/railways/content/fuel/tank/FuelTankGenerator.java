/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.data.AssetLookup
 *  com.simibubi.create.foundation.data.SpecialBlockStateGen
 *  com.tterrag.registrate.providers.DataGenContext
 *  com.tterrag.registrate.providers.RegistrateBlockstateProvider
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraftforge.client.model.generators.BlockModelBuilder
 *  net.minecraftforge.client.model.generators.ModelFile
 */
package com.railwayteam.railways.content.fuel.tank;

import com.railwayteam.railways.content.fuel.tank.FuelTankBlock;
import com.simibubi.create.foundation.data.AssetLookup;
import com.simibubi.create.foundation.data.SpecialBlockStateGen;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile;

public class FuelTankGenerator
extends SpecialBlockStateGen {
    private String prefix;

    public FuelTankGenerator() {
        this("");
    }

    public FuelTankGenerator(String prefix) {
        this.prefix = prefix;
    }

    protected int getXRotation(BlockState state) {
        return 0;
    }

    protected int getYRotation(BlockState state) {
        return 0;
    }

    public <T extends Block> ModelFile getModel(DataGenContext<Block, T> ctx, RegistrateBlockstateProvider prov, BlockState state) {
        Boolean top = (Boolean)state.m_61143_((Property)FuelTankBlock.TOP);
        Boolean bottom = (Boolean)state.m_61143_((Property)FuelTankBlock.BOTTOM);
        FuelTankBlock.Shape shape = (FuelTankBlock.Shape)((Object)state.m_61143_(FuelTankBlock.SHAPE));
        String shapeName = "middle";
        if (top.booleanValue() && bottom.booleanValue()) {
            shapeName = "single";
        } else if (top.booleanValue()) {
            shapeName = "top";
        } else if (bottom.booleanValue()) {
            shapeName = "bottom";
        }
        String modelName = shapeName + (String)(shape == FuelTankBlock.Shape.PLAIN ? "" : "_" + shape.m_7912_());
        if (!this.prefix.isEmpty()) {
            return ((BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)((BlockModelBuilder)prov.models().withExistingParent(this.prefix + modelName, prov.modLoc("block/fuel_tank/block_" + modelName))).texture("0", prov.modLoc("block/" + this.prefix + "casing"))).texture("1", prov.modLoc("block/" + this.prefix + "fuel_tank"))).texture("3", prov.modLoc("block/" + this.prefix + "fuel_tank_window"))).texture("4", prov.modLoc("block/" + this.prefix + "casing"))).texture("5", prov.modLoc("block/" + this.prefix + "fuel_tank_window_single"))).texture("particle", prov.modLoc("block/" + this.prefix + "fuel_tank"));
        }
        return AssetLookup.partialBaseModel(ctx, (RegistrateBlockstateProvider)prov, (String[])new String[]{modelName});
    }
}

