/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.decoration.palettes.ConnectedGlassPaneBlock
 *  com.simibubi.create.foundation.data.CreateRegistrate
 *  com.tterrag.registrate.providers.DataGenContext
 *  com.tterrag.registrate.providers.RegistrateBlockstateProvider
 *  com.tterrag.registrate.providers.RegistrateItemModelProvider
 *  com.tterrag.registrate.util.nullness.NonNullBiConsumer
 *  com.tterrag.registrate.util.nullness.NonNullFunction
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.DoorBlock
 *  net.minecraft.world.level.block.SlabBlock
 *  net.minecraft.world.level.block.StairBlock
 *  net.minecraft.world.level.block.WallBlock
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraftforge.client.model.generators.ConfiguredModel
 *  net.minecraftforge.client.model.generators.ModelFile
 */
package com.github.talrey.createdeco.forge;

import com.simibubi.create.content.decoration.palettes.ConnectedGlassPaneBlock;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.providers.RegistrateItemModelProvider;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;

public class BlockStateGeneratorImpl {
    public static void bar(String base, String post, ResourceLocation barTexture, ResourceLocation postTexture, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void barItem(String base, String suf, ResourceLocation bartex, DataGenContext<Item, ?> ctx, RegistrateItemModelProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void fence(String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void cageLamp(ResourceLocation cage, ResourceLocation lampOn, ResourceLocation lampOff, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        prov.getVariantBuilder((Block)ctx.get()).forAllStates(state -> ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName() + ((Boolean)state.m_61143_((Property)BlockStateProperties.f_61443_) != false ? "" : "_off")))).build());
    }

    public static void catwalk(CreateRegistrate reg, String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void catwalkItem(String metal, DataGenContext<Item, ?> ctx, RegistrateItemModelProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void catwalkStair(String texture, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void catwalkRailing(CreateRegistrate reg, String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void catwalkRailingItem(CreateRegistrate reg, String metal, DataGenContext<Item, ?> ctx, RegistrateItemModelProvider prov) {
        prov.withExistingParent(ctx.getName(), prov.modLoc("block/" + ctx.getName()));
    }

    public static void door(CreateRegistrate reg, String metal, boolean locked, DataGenContext<DoorBlock, ?> ctx, RegistrateBlockstateProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void doorItem(CreateRegistrate reg, String metal, DataGenContext<Item, ?> ctx, RegistrateItemModelProvider prov) {
        prov.withExistingParent(ctx.getName(), prov.modLoc("block/" + ctx.getName()));
    }

    public static void hull(CreateRegistrate reg, String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void support(CreateRegistrate reg, String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void supportWedge(CreateRegistrate reg, String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void trapdoorItem(CreateRegistrate reg, String metal, DataGenContext<Item, ?> ctx, RegistrateItemModelProvider prov) {
        prov.withExistingParent(ctx.getName(), prov.modLoc("block/" + ctx.getName()));
    }

    public static void placard(CreateRegistrate reg, DyeColor color, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void shippingContainer(CreateRegistrate reg, DyeColor color, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void coinstackBlock(ResourceLocation side, ResourceLocation bottom, ResourceLocation top, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void brick(DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov, String color) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void brickStair(DataGenContext<Block, StairBlock> ctx, RegistrateBlockstateProvider prov, String color) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void brickSlab(DataGenContext<Block, SlabBlock> ctx, RegistrateBlockstateProvider prov, String color) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void brickWall(DataGenContext<Block, WallBlock> ctx, RegistrateBlockstateProvider prov, String color) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static void window(DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov, NonNullFunction<String, ResourceLocation> sideTexture, NonNullFunction<String, ResourceLocation> endTexture) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }

    public static NonNullBiConsumer<DataGenContext<Block, ConnectedGlassPaneBlock>, RegistrateBlockstateProvider> windowPane(String CGPparents, String prefix, ResourceLocation sideTexture, ResourceLocation topTexture) {
        return (ctx, prov) -> BlockStateGeneratorImpl.window(ctx, prov, (NonNullFunction<String, ResourceLocation>)((NonNullFunction)s -> sideTexture), (NonNullFunction<String, ResourceLocation>)((NonNullFunction)s -> topTexture));
    }

    public static void ladder(DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov, String regName) {
        ConfiguredModel.builder().modelFile((ModelFile)prov.models().getExistingFile(prov.modLoc(ctx.getName())));
    }
}

