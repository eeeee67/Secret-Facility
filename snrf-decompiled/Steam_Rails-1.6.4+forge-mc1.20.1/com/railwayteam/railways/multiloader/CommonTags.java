/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Util
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.level.block.Block
 */
package com.railwayteam.railways.multiloader;

import com.railwayteam.railways.multiloader.CommonTag;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class CommonTags {
    public static final List<CommonTag<Item>> ALL_ITEMS = new ArrayList<CommonTag<Item>>();
    public static final List<CommonTag<Block>> ALL_BLOCKS = new ArrayList<CommonTag<Block>>();
    public static final CommonTag<Item> STRING = CommonTags.item("string");
    public static final CommonTag<Item> IRON_NUGGETS = CommonTags.item("nuggets/iron_nuggets", "iron_nuggets", "nuggets/iron");
    public static final CommonTag<Item> ZINC_NUGGETS = CommonTags.item("nuggets/zinc_nuggets", "zinc_nuggets", "nuggets/zinc");
    public static final CommonTag<Item> BRASS_NUGGETS = CommonTags.item("nuggets/brass_nuggets", "brass_nuggets", "nuggets/brass");
    public static final CommonTag<Item> IRON_PLATES = CommonTags.item("plates/iron_plates", "iron_plates", "plates/iron");
    public static final CommonTag<Item> BRASS_PLATES = CommonTags.item("plates/brass_plates", "brass_plates", "plates/brass");
    public static final CommonTag<Item> COPPER_INGOTS = CommonTags.item("ingots/copper_ingots", "copper_ingots", "ingots/copper");
    public static final CommonTag<Item> BRASS_INGOTS = CommonTags.item("ingots/brass_ingots", "brass_ingots", "ingots/brass");
    public static final CommonTag<Item> IRON_INGOTS = CommonTags.item("ingots/iron_ingots", "iron_ingots", "ingots/iron");
    public static final CommonTag<Item> WORKBENCH = CommonTags.item("workbench");
    public static final Map<DyeColor, CommonTag<Item>> DYES = (Map)Util.m_137469_(new EnumMap(DyeColor.class), dyes -> {
        for (DyeColor color : DyeColor.values()) {
            String name = color.m_41065_();
            String common = "dyes/" + name + "_dyes";
            String fabric = name + "_dyes";
            String forge = "dyes/" + name;
            dyes.put(color, CommonTags.item(common, fabric, forge));
        }
    });
    public static final CommonTag<Block> RELOCATION_NOT_SUPPORTED = CommonTags.block("relocation_not_supported");

    public static CommonTag<Block> block(String common, String fabric, String forge) {
        CommonTag<Block> tag = CommonTag.conventional(Registries.f_256747_, common, fabric, forge);
        ALL_BLOCKS.add(tag);
        return tag;
    }

    public static CommonTag<Block> block(String path) {
        return CommonTags.block(path, path, path);
    }

    public static CommonTag<Item> item(String common, String fabric, String forge) {
        CommonTag<Item> tag = CommonTag.conventional(Registries.f_256913_, common, fabric, forge);
        ALL_ITEMS.add(tag);
        return tag;
    }

    public static CommonTag<Item> item(String path) {
        return CommonTags.item(path, path, path);
    }
}

