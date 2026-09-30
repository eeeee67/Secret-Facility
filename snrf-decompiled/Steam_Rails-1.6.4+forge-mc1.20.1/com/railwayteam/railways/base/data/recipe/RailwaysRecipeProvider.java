/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.AllItems
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.data.PackOutput
 *  net.minecraft.data.recipes.FinishedRecipe
 *  net.minecraft.data.recipes.RecipeProvider
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.ItemTags
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Blocks
 *  org.jetbrains.annotations.NotNull
 */
package com.railwayteam.railways.base.data.recipe;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.content.buffer.headstock.HeadstockStyle;
import com.railwayteam.railways.content.buffer.single_deco.LinkPinBlock;
import com.railwayteam.railways.multiloader.CommonTags;
import com.railwayteam.railways.registry.CRBlocks;
import com.railwayteam.railways.registry.CRTags;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;

public abstract class RailwaysRecipeProvider
extends RecipeProvider {
    protected final List<GeneratedRecipe> all = new ArrayList<GeneratedRecipe>();

    public RailwaysRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    public void m_245200_(@NotNull Consumer<FinishedRecipe> finishedRecipeConsumer) {
        this.all.forEach(c -> c.register(finishedRecipeConsumer));
        Railways.LOGGER.info(this.m_6055_() + " registered " + this.all.size() + " recipe" + (this.all.size() == 1 ? "" : "s"));
    }

    protected GeneratedRecipe register(GeneratedRecipe recipe) {
        this.all.add(recipe);
        return recipe;
    }

    @FunctionalInterface
    public static interface GeneratedRecipe {
        public void register(Consumer<FinishedRecipe> var1);
    }

    public static class Ingredients {
        public static TagKey<Item> string() {
            return CommonTags.STRING.tag;
        }

        public static ItemLike precisionMechanism() {
            return (ItemLike)AllItems.PRECISION_MECHANISM.get();
        }

        public static TagKey<Item> ironNugget() {
            return CommonTags.IRON_NUGGETS.tag;
        }

        public static TagKey<Item> ironIngot() {
            return CommonTags.IRON_INGOTS.tag;
        }

        public static TagKey<Item> zincNugget() {
            return CommonTags.ZINC_NUGGETS.tag;
        }

        public static ItemLike girder() {
            return (ItemLike)AllBlocks.METAL_GIRDER.get();
        }

        public static ItemLike metalBracket() {
            return (ItemLike)AllBlocks.METAL_BRACKET.get();
        }

        public static TagKey<Item> ironSheet() {
            return CommonTags.IRON_PLATES.tag;
        }

        public static TagKey<Item> fence() {
            return TagKey.m_203882_((ResourceKey)Registries.f_256913_, (ResourceLocation)new ResourceLocation("minecraft:fences"));
        }

        public static ItemLike campfire() {
            return Blocks.f_50683_;
        }

        public static ItemLike redstone() {
            return Items.f_42451_;
        }

        public static ItemLike lever() {
            return Items.f_41966_;
        }

        public static ItemLike cogwheel() {
            return (ItemLike)AllBlocks.COGWHEEL.get();
        }

        public static ItemLike railwayCasing() {
            return (ItemLike)AllBlocks.RAILWAY_CASING.get();
        }

        public static ItemLike brassCasing() {
            return (ItemLike)AllBlocks.BRASS_CASING.get();
        }

        public static ItemLike andesiteCasing() {
            return (ItemLike)AllBlocks.ANDESITE_CASING.get();
        }

        public static ItemLike propeller() {
            return (ItemLike)AllItems.PROPELLER.get();
        }

        public static ItemLike electronTube() {
            return (ItemLike)AllItems.ELECTRON_TUBE.get();
        }

        public static TagKey<Item> copperIngot() {
            return CommonTags.COPPER_INGOTS.tag;
        }

        public static TagKey<Item> brassNugget() {
            return CommonTags.BRASS_NUGGETS.tag;
        }

        public static ItemLike phantomMembrane() {
            return Items.f_42714_;
        }

        public static ItemLike eyeOfEnder() {
            return Items.f_42545_;
        }

        public static ItemLike industrialIron() {
            return (ItemLike)AllBlocks.INDUSTRIAL_IRON_BLOCK.get();
        }

        public static TagKey<Item> brassSheet() {
            return CommonTags.BRASS_PLATES.tag;
        }

        public static TagKey<Item> woodenSlab() {
            return ItemTags.f_13175_;
        }

        public static ItemLike contraptionControls() {
            return (ItemLike)AllBlocks.CONTRAPTION_CONTROLS.get();
        }

        public static ItemLike stick() {
            return Items.f_42398_;
        }

        public static ItemLike andesiteAlloy() {
            return (ItemLike)AllItems.ANDESITE_ALLOY.get();
        }

        public static ItemLike smallCog() {
            return (ItemLike)AllBlocks.COGWHEEL.get();
        }

        public static ItemLike ironBlock() {
            return Blocks.f_50075_;
        }

        public static TagKey<Item> dye(@NotNull DyeColor color) {
            return CommonTags.DYES.get((Object)color).tag;
        }

        public static TagKey<Item> brassIngot() {
            return CommonTags.BRASS_INGOTS.tag;
        }

        public static ItemLike shaft() {
            return (ItemLike)AllBlocks.SHAFT.get();
        }

        public static ItemLike smallBuffer() {
            return (ItemLike)CRBlocks.SMALL_BUFFER.get();
        }

        public static ItemLike linkPin() {
            return (ItemLike)CRBlocks.LINK_AND_PIN_GROUP.get(LinkPinBlock.Style.LINK).get();
        }

        public static TagKey<Item> linkPinTag() {
            return CRTags.AllItemTags.DECO_COUPLERS.tag;
        }

        public static ItemLike headstock() {
            return (ItemLike)CRBlocks.HEADSTOCK_GROUP.get(HeadstockStyle.LINK).get();
        }

        public static TagKey<Item> headstockTag() {
            return CRTags.AllItemTags.WOODEN_HEADSTOCKS.tag;
        }

        public static ItemLike copycatHeadstock() {
            return (ItemLike)CRBlocks.COPYCAT_HEADSTOCK_GROUP.get(HeadstockStyle.LINK).get();
        }

        public static ItemLike copycatPanel() {
            return (ItemLike)AllBlocks.COPYCAT_PANEL.get();
        }

        public static ItemLike sturdySheet() {
            return (ItemLike)AllItems.STURDY_SHEET.get();
        }

        public static ItemLike chute() {
            return (ItemLike)AllBlocks.CHUTE.get();
        }
    }
}

