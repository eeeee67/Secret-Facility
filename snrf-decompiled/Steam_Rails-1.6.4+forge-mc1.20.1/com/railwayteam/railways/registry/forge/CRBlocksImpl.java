/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllMovementBehaviours
 *  com.simibubi.create.AllTags$AllItemTags
 *  com.simibubi.create.api.connectivity.ConnectivityHandler
 *  com.simibubi.create.content.contraptions.BlockMovementChecks
 *  com.simibubi.create.content.contraptions.BlockMovementChecks$CheckResult
 *  com.simibubi.create.content.contraptions.actors.psi.PortableStorageInterfaceMovement
 *  com.simibubi.create.content.contraptions.behaviour.MovementBehaviour
 *  com.simibubi.create.foundation.data.AssetLookup
 *  com.simibubi.create.foundation.data.CreateRegistrate
 *  com.simibubi.create.foundation.data.ModelGen
 *  com.simibubi.create.foundation.data.SharedProperties
 *  com.simibubi.create.foundation.data.TagGen
 *  com.tterrag.registrate.builders.BlockBuilder
 *  com.tterrag.registrate.providers.DataGenContext
 *  com.tterrag.registrate.providers.RegistrateBlockstateProvider
 *  com.tterrag.registrate.util.entry.BlockEntry
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.core.BlockPos
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.material.MapColor
 */
package com.railwayteam.railways.registry.forge;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.content.fuel.psi.PortableFuelInterfaceBlock;
import com.railwayteam.railways.content.fuel.tank.FuelTankBlock;
import com.railwayteam.railways.content.fuel.tank.FuelTankGenerator;
import com.railwayteam.railways.content.fuel.tank.FuelTankItem;
import com.railwayteam.railways.content.fuel.tank.FuelTankModel;
import com.simibubi.create.AllMovementBehaviours;
import com.simibubi.create.AllTags;
import com.simibubi.create.api.connectivity.ConnectivityHandler;
import com.simibubi.create.content.contraptions.BlockMovementChecks;
import com.simibubi.create.content.contraptions.actors.psi.PortableStorageInterfaceMovement;
import com.simibubi.create.content.contraptions.behaviour.MovementBehaviour;
import com.simibubi.create.foundation.data.AssetLookup;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.ModelGen;
import com.simibubi.create.foundation.data.SharedProperties;
import com.simibubi.create.foundation.data.TagGen;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class CRBlocksImpl {
    private static final CreateRegistrate REGISTRATE = Railways.registrate();
    public static final BlockEntry<FuelTankBlock> FUEL_TANK = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block("fuel_tank", FuelTankBlock::new).initialProperties(SharedProperties::copperMetal).properties(BlockBehaviour.Properties::m_60955_).properties(p -> p.m_60924_((p1, p2, p3) -> true)).transform(TagGen.pickaxeOnly())).blockstate((arg_0, arg_1) -> ((FuelTankGenerator)new FuelTankGenerator()).generate(arg_0, arg_1)).onRegister(CreateRegistrate.blockModel(() -> FuelTankModel::standard))).addLayer(() -> RenderType::m_110457_).item(FuelTankItem::new).model(AssetLookup.customBlockItemModel((String[])new String[]{"_", "block_single_window"})).build()).register();
    public static final BlockEntry<PortableFuelInterfaceBlock> PORTABLE_FUEL_INTERFACE = ((BlockBuilder)((BlockBuilder)((BlockBuilder)REGISTRATE.block("portable_fuel_interface", PortableFuelInterfaceBlock::new).initialProperties(SharedProperties::copperMetal).properties(p -> p.m_284180_(MapColor.f_283907_)).transform(TagGen.axeOrPickaxe())).blockstate((c, p) -> p.directionalBlock((Block)c.get(), AssetLookup.partialBaseModel((DataGenContext)c, (RegistrateBlockstateProvider)p, (String[])new String[0]))).onRegister(AllMovementBehaviours.movementBehaviour((MovementBehaviour)new PortableStorageInterfaceMovement()))).item().tag(new TagKey[]{AllTags.AllItemTags.CONTRAPTION_CONTROLLED.tag}).transform(ModelGen.customItemModel())).register();

    public static void platformBasedRegistration() {
        BlockMovementChecks.registerAttachedCheck((state, world, pos, direction) -> {
            if (state.m_60734_() instanceof FuelTankBlock && ConnectivityHandler.isConnected((BlockGetter)world, (BlockPos)pos, (BlockPos)pos.m_121945_(direction))) {
                return BlockMovementChecks.CheckResult.SUCCESS;
            }
            return BlockMovementChecks.CheckResult.PASS;
        });
    }
}

