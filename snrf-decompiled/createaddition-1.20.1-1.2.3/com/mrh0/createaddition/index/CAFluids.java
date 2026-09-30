/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllFluids$TintedFluidType
 *  com.tterrag.registrate.builders.FluidBuilder
 *  com.tterrag.registrate.util.entry.FluidEntry
 *  com.tterrag.registrate.util.entry.ItemEntry
 *  net.minecraft.core.BlockPos
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraftforge.fluids.FluidStack
 *  net.minecraftforge.fluids.FluidType$Properties
 *  net.minecraftforge.fluids.ForgeFlowingFluid$Flowing
 *  net.minecraftforge.fluids.ForgeFlowingFluid$Source
 */
package com.mrh0.createaddition.index;

import com.mrh0.createaddition.CreateAddition;
import com.mrh0.createaddition.index.CACreativeModeTabs;
import com.simibubi.create.AllFluids;
import com.tterrag.registrate.builders.FluidBuilder;
import com.tterrag.registrate.util.entry.FluidEntry;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;

public class CAFluids {
    public static FluidEntry<ForgeFlowingFluid.Flowing> SEED_OIL;
    public static FluidEntry<ForgeFlowingFluid.Flowing> BIOETHANOL;

    public static void register() {
        FluidBuilder seedOil = CreateAddition.REGISTRATE.fluid("seed_oil", new ResourceLocation("createaddition", "fluid/seed_oil_still"), new ResourceLocation("createaddition", "fluid/seed_oil_flow"), NoColorFluidAttributes::new).properties(b -> b.viscosity(2000).density(1400)).fluidProperties(p -> p.levelDecreasePerBlock(2).tickRate(15).slopeFindDistance(6).explosionResistance(100.0f)).source(ForgeFlowingFluid.Source::new);
        ItemEntry seedOilBucket = seedOil.bucket().properties(p -> p.m_41487_(1)).register();
        SEED_OIL = seedOil.register();
        FluidBuilder bioethanol = CreateAddition.REGISTRATE.fluid("bioethanol", new ResourceLocation("createaddition", "fluid/bioethanol_still"), new ResourceLocation("createaddition", "fluid/bioethanol_flow"), NoColorFluidAttributes::new).properties(b -> b.viscosity(2500).density(1600)).fluidProperties(p -> p.levelDecreasePerBlock(2).tickRate(15).slopeFindDistance(6).explosionResistance(100.0f)).source(ForgeFlowingFluid.Source::new);
        ItemEntry bioethanolBucket = bioethanol.bucket().properties(p -> p.m_41487_(1)).register();
        BIOETHANOL = bioethanol.register();
    }

    static {
        CreateAddition.REGISTRATE.setCreativeTab(CACreativeModeTabs.MAIN_TAB);
    }

    private static class NoColorFluidAttributes
    extends AllFluids.TintedFluidType {
        public NoColorFluidAttributes(FluidType.Properties properties, ResourceLocation stillTexture, ResourceLocation flowingTexture) {
            super(properties, stillTexture, flowingTexture);
        }

        protected int getTintColor(FluidStack stack) {
            return -1;
        }

        public int getTintColor(FluidState state, BlockAndTintGetter world, BlockPos pos) {
            return 0xFFFFFF;
        }
    }
}

