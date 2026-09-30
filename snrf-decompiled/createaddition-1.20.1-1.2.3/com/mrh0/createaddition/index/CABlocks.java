/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllMovementBehaviours
 *  com.simibubi.create.AllTags$AllBlockTags
 *  com.simibubi.create.content.contraptions.behaviour.MovementBehaviour
 *  com.simibubi.create.content.kinetics.BlockStressDefaults
 *  com.simibubi.create.content.processing.AssemblyOperatorBlockItem
 *  com.simibubi.create.content.processing.burner.BlazeBurnerBlock
 *  com.simibubi.create.content.redstone.displayLink.AllDisplayBehaviours
 *  com.simibubi.create.content.redstone.displayLink.DisplayBehaviour
 *  com.simibubi.create.foundation.data.AssetLookup
 *  com.simibubi.create.foundation.data.CreateRegistrate
 *  com.simibubi.create.foundation.data.ModelGen
 *  com.simibubi.create.foundation.data.SharedProperties
 *  com.simibubi.create.foundation.data.TagGen
 *  com.simibubi.create.foundation.utility.Couple
 *  com.tterrag.registrate.builders.BlockBuilder
 *  com.tterrag.registrate.providers.DataGenContext
 *  com.tterrag.registrate.providers.RegistrateBlockstateProvider
 *  com.tterrag.registrate.util.entry.BlockEntry
 *  com.tterrag.registrate.util.nullness.NonNullFunction
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.Rarity
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.SoundType
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.material.MapColor
 */
package com.mrh0.createaddition.index;

import com.mrh0.createaddition.CreateAddition;
import com.mrh0.createaddition.blocks.alternator.AlternatorBlock;
import com.mrh0.createaddition.blocks.barbed_wire.BarbedWireBlock;
import com.mrh0.createaddition.blocks.cake.CACakeBlock;
import com.mrh0.createaddition.blocks.connector.LargeConnectorBlock;
import com.mrh0.createaddition.blocks.connector.SmallConnectorBlock;
import com.mrh0.createaddition.blocks.connector.SmallLightConnectorBlock;
import com.mrh0.createaddition.blocks.creative_energy.CreativeEnergyBlock;
import com.mrh0.createaddition.blocks.digital_adapter.DigitalAdapterBlock;
import com.mrh0.createaddition.blocks.digital_adapter.DigitalAdapterBlockItem;
import com.mrh0.createaddition.blocks.digital_adapter.DigitalAdapterDisplaySource;
import com.mrh0.createaddition.blocks.electric_motor.ElectricMotorBlock;
import com.mrh0.createaddition.blocks.liquid_blaze_burner.LiquidBlazeBurnerBlock;
import com.mrh0.createaddition.blocks.modular_accumulator.ModularAccumulatorBlock;
import com.mrh0.createaddition.blocks.modular_accumulator.ModularAccumulatorBlockItem;
import com.mrh0.createaddition.blocks.modular_accumulator.ModularAccumulatorCTBehaviour;
import com.mrh0.createaddition.blocks.modular_accumulator.ModularAccumulatorDisplaySource;
import com.mrh0.createaddition.blocks.modular_accumulator.ModularAccumulatorMovement;
import com.mrh0.createaddition.blocks.portable_energy_interface.PortableEnergyInterfaceBlock;
import com.mrh0.createaddition.blocks.portable_energy_interface.PortableEnergyInterfaceMovement;
import com.mrh0.createaddition.blocks.redstone_relay.RedstoneRelayBlock;
import com.mrh0.createaddition.blocks.rolling_mill.RollingMillBlock;
import com.mrh0.createaddition.blocks.tesla_coil.TeslaCoilBlock;
import com.mrh0.createaddition.config.Config;
import com.mrh0.createaddition.energy.NodeMovementBehaviour;
import com.mrh0.createaddition.index.CACreativeModeTabs;
import com.mrh0.createaddition.item.BiomassPelletBlock;
import com.simibubi.create.AllMovementBehaviours;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.contraptions.behaviour.MovementBehaviour;
import com.simibubi.create.content.kinetics.BlockStressDefaults;
import com.simibubi.create.content.processing.AssemblyOperatorBlockItem;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import com.simibubi.create.content.redstone.displayLink.AllDisplayBehaviours;
import com.simibubi.create.content.redstone.displayLink.DisplayBehaviour;
import com.simibubi.create.foundation.data.AssetLookup;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.ModelGen;
import com.simibubi.create.foundation.data.SharedProperties;
import com.simibubi.create.foundation.data.TagGen;
import com.simibubi.create.foundation.utility.Couple;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class CABlocks {
    public static final BlockEntry<ElectricMotorBlock> ELECTRIC_MOTOR;
    public static final BlockEntry<AlternatorBlock> ALTERNATOR;
    public static final BlockEntry<RollingMillBlock> ROLLING_MILL;
    public static final BlockEntry<CreativeEnergyBlock> CREATIVE_ENERGY;
    public static final BlockEntry<SmallConnectorBlock> SMALL_CONNECTOR;
    public static final BlockEntry<SmallLightConnectorBlock> SMALL_LIGHT_CONNECTOR;
    public static final BlockEntry<LargeConnectorBlock> LARGE_CONNECTOR;
    public static final BlockEntry<RedstoneRelayBlock> REDSTONE_RELAY;
    public static final BlockEntry<CACakeBlock> CHOCOLATE_CAKE;
    public static final BlockEntry<CACakeBlock> HONEY_CAKE;
    public static final BlockEntry<BarbedWireBlock> BARBED_WIRE;
    public static final BlockEntry<TeslaCoilBlock> TESLA_COIL;
    public static final BlockEntry<ModularAccumulatorBlock> MODULAR_ACCUMULATOR;
    public static final BlockEntry<LiquidBlazeBurnerBlock> LIQUID_BLAZE_BURNER;
    public static final BlockEntry<PortableEnergyInterfaceBlock> PORTABLE_ENERGY_INTERFACE;
    public static final BlockEntry<Block> BIOMASS_PALLET;
    public static final BlockEntry<DigitalAdapterBlock> DIGITAL_ADAPTER;

    public static void register() {
    }

    static {
        CreateAddition.REGISTRATE.setCreativeTab(CACreativeModeTabs.MAIN_TAB);
        ELECTRIC_MOTOR = ((BlockBuilder)((BlockBuilder)((BlockBuilder)CreateAddition.REGISTRATE.block("electric_motor", ElectricMotorBlock::new).initialProperties(SharedProperties::softMetal).tag(new TagKey[]{AllTags.AllBlockTags.SAFE_NBT.tag}).transform((NonNullFunction)BlockStressDefaults.setCapacity((double)((float)((Integer)Config.MAX_STRESS.get()).intValue() / 256.0f)))).transform((NonNullFunction)BlockStressDefaults.setGeneratorSpeed(() -> Couple.create((Object)0, (Object)256)))).item().transform(ModelGen.customItemModel())).register();
        ALTERNATOR = ((BlockBuilder)((BlockBuilder)CreateAddition.REGISTRATE.block("alternator", AlternatorBlock::new).initialProperties(SharedProperties::softMetal).transform((NonNullFunction)BlockStressDefaults.setImpact((double)((float)((Integer)Config.MAX_STRESS.get()).intValue() / 256.0f)))).tag(new TagKey[]{AllTags.AllBlockTags.SAFE_NBT.tag}).item().transform(ModelGen.customItemModel())).register();
        ROLLING_MILL = ((BlockBuilder)((BlockBuilder)CreateAddition.REGISTRATE.block("rolling_mill", RollingMillBlock::new).initialProperties(SharedProperties::stone).transform((NonNullFunction)BlockStressDefaults.setImpact((double)((Integer)Config.ROLLING_MILL_STRESS.get()).intValue()))).tag(new TagKey[]{AllTags.AllBlockTags.SAFE_NBT.tag}).item().transform(ModelGen.customItemModel())).register();
        CREATIVE_ENERGY = ((BlockBuilder)CreateAddition.REGISTRATE.block("creative_energy", CreativeEnergyBlock::new).initialProperties(SharedProperties::softMetal).item().properties(p -> p.m_41497_(Rarity.EPIC)).transform(ModelGen.customItemModel())).register();
        SMALL_CONNECTOR = ((BlockBuilder)((BlockBuilder)CreateAddition.REGISTRATE.block("connector", SmallConnectorBlock::new).initialProperties(SharedProperties::stone).onRegister(AllMovementBehaviours.movementBehaviour((MovementBehaviour)new NodeMovementBehaviour()))).item().transform(ModelGen.customItemModel())).register();
        SMALL_LIGHT_CONNECTOR = ((BlockBuilder)((BlockBuilder)CreateAddition.REGISTRATE.block("small_light_connector", SmallLightConnectorBlock::new).initialProperties(SharedProperties::stone).onRegister(AllMovementBehaviours.movementBehaviour((MovementBehaviour)new NodeMovementBehaviour()))).item().transform(ModelGen.customItemModel())).register();
        LARGE_CONNECTOR = ((BlockBuilder)((BlockBuilder)CreateAddition.REGISTRATE.block("large_connector", LargeConnectorBlock::new).initialProperties(SharedProperties::stone).onRegister(AllMovementBehaviours.movementBehaviour((MovementBehaviour)new NodeMovementBehaviour()))).item().transform(ModelGen.customItemModel())).register();
        REDSTONE_RELAY = ((BlockBuilder)((BlockBuilder)CreateAddition.REGISTRATE.block("redstone_relay", RedstoneRelayBlock::new).initialProperties(SharedProperties::stone).onRegister(AllMovementBehaviours.movementBehaviour((MovementBehaviour)new NodeMovementBehaviour()))).item().transform(ModelGen.customItemModel())).register();
        CHOCOLATE_CAKE = ((BlockBuilder)CreateAddition.REGISTRATE.block("chocolate_cake", CACakeBlock::new).initialProperties(() -> Blocks.f_50145_).properties(props -> props.m_60918_(SoundType.f_56745_).m_60978_(0.5f)).item().transform(ModelGen.customItemModel())).register();
        HONEY_CAKE = ((BlockBuilder)CreateAddition.REGISTRATE.block("honey_cake", CACakeBlock::new).initialProperties(() -> Blocks.f_50145_).properties(props -> props.m_60918_(SoundType.f_56745_).m_60978_(0.5f)).item().transform(ModelGen.customItemModel())).register();
        BARBED_WIRE = ((BlockBuilder)CreateAddition.REGISTRATE.block("barbed_wire", BarbedWireBlock::new).initialProperties(() -> Blocks.f_50033_).properties(props -> props.m_60910_().m_60999_().m_60978_(4.0f)).item().transform(ModelGen.customItemModel())).register();
        TESLA_COIL = ((BlockBuilder)CreateAddition.REGISTRATE.block("tesla_coil", TeslaCoilBlock::new).initialProperties(SharedProperties::softMetal).item(AssemblyOperatorBlockItem::new).transform(ModelGen.customItemModel())).register();
        MODULAR_ACCUMULATOR = ((BlockBuilder)((BlockBuilder)((BlockBuilder)((BlockBuilder)CreateAddition.REGISTRATE.block("modular_accumulator", ModularAccumulatorBlock::regular).initialProperties(SharedProperties::softMetal).properties(BlockBehaviour.Properties::m_60955_).onRegister(AllMovementBehaviours.movementBehaviour((MovementBehaviour)new ModularAccumulatorMovement()))).onRegister(CreateRegistrate.connectedTextures(ModularAccumulatorCTBehaviour::new))).onRegister(AllDisplayBehaviours.assignDataBehaviour((DisplayBehaviour)new ModularAccumulatorDisplaySource(), (String[])new String[]{"modular_accumulator"}))).addLayer(() -> RenderType::m_110457_).item(ModularAccumulatorBlockItem::new).transform(ModelGen.customItemModel())).register();
        LIQUID_BLAZE_BURNER = ((BlockBuilder)CreateAddition.REGISTRATE.block("liquid_blaze_burner", LiquidBlazeBurnerBlock::new).initialProperties(SharedProperties::softMetal).properties(p -> p.m_284268_(DyeColor.GRAY)).properties(p -> p.m_60953_(BlazeBurnerBlock::getLight)).transform(TagGen.pickaxeOnly())).addLayer(() -> RenderType::m_110457_).blockstate((c, p) -> p.simpleBlock((Block)c.getEntry(), AssetLookup.partialBaseModel((DataGenContext)c, (RegistrateBlockstateProvider)p, (String[])new String[0]))).register();
        PORTABLE_ENERGY_INTERFACE = ((BlockBuilder)((BlockBuilder)CreateAddition.REGISTRATE.block("portable_energy_interface", PortableEnergyInterfaceBlock::new).initialProperties(SharedProperties::softMetal).onRegister(AllMovementBehaviours.movementBehaviour((MovementBehaviour)new PortableEnergyInterfaceMovement()))).addLayer(() -> RenderType::m_110457_).item().transform(ModelGen.customItemModel())).register();
        BIOMASS_PALLET = ((BlockBuilder)CreateAddition.REGISTRATE.block("biomass_pellet_block", Block::new).initialProperties(() -> Blocks.f_50577_).properties(p -> p.m_284180_(MapColor.f_283784_)).item(BiomassPelletBlock::new).transform(ModelGen.customItemModel())).register();
        DIGITAL_ADAPTER = ((BlockBuilder)((BlockBuilder)CreateAddition.REGISTRATE.block("digital_adapter", DigitalAdapterBlock::new).initialProperties(SharedProperties::softMetal).onRegister(AllDisplayBehaviours.assignDataBehaviour((DisplayBehaviour)new DigitalAdapterDisplaySource(), (String[])new String[]{"digital_adapter"}))).properties(p -> p.m_284268_(DyeColor.GRAY)).item(DigitalAdapterBlockItem::new).transform(ModelGen.customItemModel())).register();
    }
}

