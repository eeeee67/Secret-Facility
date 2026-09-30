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
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.SlabBlock
 *  net.minecraft.world.level.block.StairBlock
 *  net.minecraft.world.level.block.WallBlock
 */
package com.github.talrey.createdeco;

import com.github.talrey.createdeco.forge.BlockStateGeneratorImpl;
import com.simibubi.create.content.decoration.palettes.ConnectedGlassPaneBlock;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.providers.RegistrateItemModelProvider;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;

public class BlockStateGenerator {
    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void bar(String base, String suf, ResourceLocation barTexture, ResourceLocation postTexture, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var5_5;
        void var4_4;
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.bar(base, (String)var1_1, (ResourceLocation)var2_2, (ResourceLocation)var3_3, var4_4, (RegistrateBlockstateProvider)var5_5);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void barItem(String base, String suf, ResourceLocation bartex, DataGenContext<Item, ?> ctx, RegistrateItemModelProvider prov) {
        void var4_4;
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.barItem(base, (String)var1_1, (ResourceLocation)var2_2, var3_3, (RegistrateItemModelProvider)var4_4);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void sheetMetal(String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.sheetMetal((String)metal, (DataGenContext)var1_1, (RegistrateBlockstateProvider)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void fence(String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.fence(metal, var1_1, (RegistrateBlockstateProvider)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void decal(CreateRegistrate reg, String type, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.decal((CreateRegistrate)reg, (String)var1_1, (DataGenContext)var2_2, (RegistrateBlockstateProvider)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void cageLamp(ResourceLocation cage, ResourceLocation lampOn, ResourceLocation lampOff, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var4_4;
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.cageLamp(cage, (ResourceLocation)var1_1, (ResourceLocation)var2_2, var3_3, (RegistrateBlockstateProvider)var4_4);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void catwalk(CreateRegistrate reg, String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.catwalk(reg, (String)var1_1, var2_2, (RegistrateBlockstateProvider)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void catwalkItem(String metal, DataGenContext<Item, ?> ctx, RegistrateItemModelProvider prov) {
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.catwalkItem(metal, var1_1, (RegistrateItemModelProvider)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void catwalkStair(String texture, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.catwalkStair(texture, var1_1, (RegistrateBlockstateProvider)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void catwalkRailing(CreateRegistrate reg, String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.catwalkRailing(reg, (String)var1_1, var2_2, (RegistrateBlockstateProvider)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void catwalkRailingItem(CreateRegistrate reg, String metal, DataGenContext<Item, ?> ctx, RegistrateItemModelProvider prov) {
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.catwalkRailingItem(reg, (String)var1_1, var2_2, (RegistrateItemModelProvider)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void door(CreateRegistrate reg, String metal, boolean locked, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var4_4;
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.door(reg, (String)var1_1, (boolean)var2_2, var3_3, (RegistrateBlockstateProvider)var4_4);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void doorItem(CreateRegistrate reg, String metal, DataGenContext<Item, ?> ctx, RegistrateItemModelProvider prov) {
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.doorItem(reg, (String)var1_1, var2_2, (RegistrateItemModelProvider)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void hull(CreateRegistrate reg, String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.hull(reg, (String)var1_1, var2_2, (RegistrateBlockstateProvider)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void support(CreateRegistrate reg, String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.support(reg, (String)var1_1, var2_2, (RegistrateBlockstateProvider)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void supportWedge(CreateRegistrate reg, String metal, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.supportWedge(reg, (String)var1_1, var2_2, (RegistrateBlockstateProvider)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void trapdoorItem(CreateRegistrate reg, String metal, DataGenContext<Item, ?> ctx, RegistrateItemModelProvider prov) {
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.trapdoorItem(reg, (String)var1_1, var2_2, (RegistrateItemModelProvider)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void shippingContainer(CreateRegistrate reg, DyeColor color, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.shippingContainer(reg, (DyeColor)var1_1, var2_2, (RegistrateBlockstateProvider)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void placard(CreateRegistrate reg, DyeColor color, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.placard(reg, (DyeColor)var1_1, var2_2, (RegistrateBlockstateProvider)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void coinstackBlock(ResourceLocation side, ResourceLocation bottom, ResourceLocation top, DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov) {
        void var4_4;
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.coinstackBlock(side, (ResourceLocation)var1_1, (ResourceLocation)var2_2, var3_3, (RegistrateBlockstateProvider)var4_4);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void brick(DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov, String color) {
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.brick(ctx, (RegistrateBlockstateProvider)var1_1, (String)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void brickStair(DataGenContext<Block, StairBlock> ctx, RegistrateBlockstateProvider prov, String color) {
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.brickStair(ctx, (RegistrateBlockstateProvider)var1_1, (String)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void brickSlab(DataGenContext<Block, SlabBlock> ctx, RegistrateBlockstateProvider prov, String color) {
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.brickSlab(ctx, (RegistrateBlockstateProvider)var1_1, (String)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void brickWall(DataGenContext<Block, WallBlock> ctx, RegistrateBlockstateProvider prov, String color) {
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.brickWall(ctx, (RegistrateBlockstateProvider)var1_1, (String)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void brickWallItem(DataGenContext<Item, BlockItem> ctx, RegistrateItemModelProvider prov, String color) {
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.brickWallItem(ctx, (RegistrateItemModelProvider)var1_1, (String)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void window(DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov, NonNullFunction<String, ResourceLocation> sideTexture, NonNullFunction<String, ResourceLocation> endTexture) {
        void var3_3;
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.window(ctx, (RegistrateBlockstateProvider)var1_1, (NonNullFunction<String, ResourceLocation>)var2_2, (NonNullFunction<String, ResourceLocation>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static NonNullBiConsumer<DataGenContext<Block, ConnectedGlassPaneBlock>, RegistrateBlockstateProvider> windowPane(String CGPparents, String prefix, ResourceLocation sideTexture, ResourceLocation topTexture) {
        void var3_3;
        void var2_2;
        void var1_1;
        return BlockStateGeneratorImpl.windowPane(CGPparents, (String)var1_1, (ResourceLocation)var2_2, (ResourceLocation)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static void ladder(DataGenContext<Block, ?> ctx, RegistrateBlockstateProvider prov, String regName) {
        void var2_2;
        void var1_1;
        BlockStateGeneratorImpl.ladder(ctx, (RegistrateBlockstateProvider)var1_1, (String)var2_2);
    }
}

