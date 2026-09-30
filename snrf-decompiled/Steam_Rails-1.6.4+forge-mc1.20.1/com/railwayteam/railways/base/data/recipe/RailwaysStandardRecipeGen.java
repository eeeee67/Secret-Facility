/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.AllItems
 *  com.simibubi.create.foundation.utility.RegisteredObjects
 *  com.tterrag.registrate.util.entry.ItemProviderEntry
 *  net.minecraft.advancements.CriterionTriggerInstance
 *  net.minecraft.advancements.critereon.ItemPredicate
 *  net.minecraft.advancements.critereon.ItemPredicate$Builder
 *  net.minecraft.data.PackOutput
 *  net.minecraft.data.recipes.RecipeCategory
 *  net.minecraft.data.recipes.RecipeProvider
 *  net.minecraft.data.recipes.ShapedRecipeBuilder
 *  net.minecraft.data.recipes.ShapelessRecipeBuilder
 *  net.minecraft.data.recipes.SimpleCookingRecipeBuilder
 *  net.minecraft.data.recipes.SingleItemRecipeBuilder
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraft.world.item.crafting.RecipeSerializer
 *  net.minecraft.world.item.crafting.SimpleCookingSerializer
 *  net.minecraft.world.level.ItemLike
 */
package com.railwayteam.railways.base.data.recipe;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.base.data.compat.emi.EmiRecipeDefaultsGen;
import com.railwayteam.railways.base.data.recipe.DyedRecipeList;
import com.railwayteam.railways.base.data.recipe.RailwaysRecipeProvider;
import com.railwayteam.railways.registry.CRBlocks;
import com.railwayteam.railways.registry.CRItems;
import com.railwayteam.railways.registry.CRPalettes;
import com.railwayteam.railways.registry.CRTags;
import com.railwayteam.railways.util.AbstractionUtils;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.foundation.utility.RegisteredObjects;
import com.tterrag.registrate.util.entry.ItemProviderEntry;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCookingSerializer;
import net.minecraft.world.level.ItemLike;

public class RailwaysStandardRecipeGen
extends RailwaysRecipeProvider {
    RailwaysRecipeProvider.GeneratedRecipe TRACK_COUPLER = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.TRACK_COUPLER).unlockedBy(RailwaysRecipeProvider.Ingredients::railwayCasing).viaShaped(b -> b.m_206416_(Character.valueOf('='), RailwaysRecipeProvider.Ingredients.ironSheet()).m_126127_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.redstone()).m_126127_(Character.valueOf('T'), RailwaysRecipeProvider.Ingredients.railwayCasing()).m_126130_("=").m_126130_("#").m_126130_("T"));
    RailwaysRecipeProvider.GeneratedRecipe CONDUCTOR_WHISTLE = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.CONDUCTOR_WHISTLE_FLAG).unlockedByTag(() -> CRTags.AllItemTags.CONDUCTOR_CAPS.tag).viaShapeless(b -> b.m_206419_(RailwaysRecipeProvider.Ingredients.copperIngot()).m_206419_(RailwaysRecipeProvider.Ingredients.brassNugget()));
    RailwaysRecipeProvider.GeneratedRecipe REMOTE_LENS = this.create((ItemProviderEntry<? extends ItemLike>)CRItems.REMOTE_LENS).unlockedBy(RailwaysRecipeProvider.Ingredients::precisionMechanism).viaShapeless(b -> b.m_126209_(RailwaysRecipeProvider.Ingredients.precisionMechanism()).m_126209_(RailwaysRecipeProvider.Ingredients.eyeOfEnder()).m_206419_(RailwaysRecipeProvider.Ingredients.brassSheet()));
    RailwaysRecipeProvider.GeneratedRecipe COALBURNER_STACK = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.COALBURNER_STACK).unlockedBy(RailwaysRecipeProvider.Ingredients::campfire).viaShaped(b -> b.m_206416_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.ironSheet()).m_126127_(Character.valueOf('+'), RailwaysRecipeProvider.Ingredients.campfire()).m_126130_("# #").m_126130_("# #").m_126130_("#+#"));
    RailwaysRecipeProvider.GeneratedRecipe DIESEL_STACK = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.DIESEL_STACK).unlockedBy(RailwaysRecipeProvider.Ingredients::campfire).viaShaped(b -> b.m_206416_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.ironSheet()).m_126127_(Character.valueOf('*'), RailwaysRecipeProvider.Ingredients.propeller()).m_126130_("#*#"));
    RailwaysRecipeProvider.GeneratedRecipe CABOOSE_STACK = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.CABOOSESTYLE_STACK).unlockedBy(RailwaysRecipeProvider.Ingredients::campfire).viaShaped(b -> b.m_206416_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.ironSheet()).m_126127_(Character.valueOf('+'), RailwaysRecipeProvider.Ingredients.campfire()).m_206416_(Character.valueOf('.'), RailwaysRecipeProvider.Ingredients.ironNugget()).m_126130_(".#.").m_126130_(" + "));
    RailwaysRecipeProvider.GeneratedRecipe OILBURNER_STACK = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.OILBURNER_STACK).unlockedBy(RailwaysRecipeProvider.Ingredients::campfire).viaShaped(b -> b.m_206416_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.ironSheet()).m_126127_(Character.valueOf('+'), RailwaysRecipeProvider.Ingredients.campfire()).m_126130_("# #").m_126130_("#+#"));
    RailwaysRecipeProvider.GeneratedRecipe STREAMLINED_STACK = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.STREAMLINED_STACK).unlockedBy(RailwaysRecipeProvider.Ingredients::campfire).viaShaped(b -> b.m_206416_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.ironSheet()).m_126127_(Character.valueOf('+'), RailwaysRecipeProvider.Ingredients.campfire()).m_126130_("#+#"));
    RailwaysRecipeProvider.GeneratedRecipe WOODBURNER_STACK = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.WOODBURNER_STACK).unlockedBy(RailwaysRecipeProvider.Ingredients::campfire).viaShaped(b -> b.m_206416_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.ironSheet()).m_126127_(Character.valueOf('+'), RailwaysRecipeProvider.Ingredients.campfire()).m_206416_(Character.valueOf('.'), RailwaysRecipeProvider.Ingredients.ironNugget()).m_126130_(".#.").m_126130_("#+#"));
    RailwaysRecipeProvider.GeneratedRecipe LONG_STACK = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.LONG_STACK).unlockedBy(RailwaysRecipeProvider.Ingredients::campfire).viaShaped(b -> b.m_126127_(Character.valueOf('+'), RailwaysRecipeProvider.Ingredients.campfire()).m_206416_(Character.valueOf('.'), RailwaysRecipeProvider.Ingredients.ironNugget()).m_126130_(".+."));
    RailwaysRecipeProvider.GeneratedRecipe SEMAPHORE = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.SEMAPHORE).unlockedBy((Supplier<? extends ItemLike>)AllItems.ELECTRON_TUBE).returns(4).viaShaped(b -> b.m_126127_(Character.valueOf('C'), RailwaysRecipeProvider.Ingredients.andesiteCasing()).m_126127_(Character.valueOf('T'), RailwaysRecipeProvider.Ingredients.electronTube()).m_206416_(Character.valueOf('F'), RailwaysRecipeProvider.Ingredients.fence()).m_206416_(Character.valueOf('S'), RailwaysRecipeProvider.Ingredients.ironSheet()).m_126130_(" S ").m_126130_("FCT").m_126130_(" S "));
    RailwaysRecipeProvider.GeneratedRecipe ANDESITE_SWITCH = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.ANDESITE_SWITCH).unlockedBy(RailwaysRecipeProvider.Ingredients::andesiteCasing).viaShaped(b -> b.m_126127_(Character.valueOf('L'), RailwaysRecipeProvider.Ingredients.lever()).m_126127_(Character.valueOf('C'), RailwaysRecipeProvider.Ingredients.andesiteCasing()).m_126127_(Character.valueOf('W'), RailwaysRecipeProvider.Ingredients.cogwheel()).m_126130_("L").m_126130_("C").m_126130_("W"));
    RailwaysRecipeProvider.GeneratedRecipe BRASS_SWITCH = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.BRASS_SWITCH).unlockedBy(RailwaysRecipeProvider.Ingredients::precisionMechanism).viaShaped(b -> b.m_126127_(Character.valueOf('L'), RailwaysRecipeProvider.Ingredients.lever()).m_126127_(Character.valueOf('C'), RailwaysRecipeProvider.Ingredients.brassCasing()).m_126127_(Character.valueOf('P'), RailwaysRecipeProvider.Ingredients.precisionMechanism()).m_126130_("L").m_126130_("C").m_126130_("P"));
    RailwaysRecipeProvider.GeneratedRecipe HANDCAR = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.HANDCAR).unlockedBy(RailwaysRecipeProvider.Ingredients::contraptionControls).viaShaped(b -> b.m_126127_(Character.valueOf('/'), RailwaysRecipeProvider.Ingredients.stick()).m_126127_(Character.valueOf('%'), RailwaysRecipeProvider.Ingredients.andesiteAlloy()).m_206416_(Character.valueOf('_'), RailwaysRecipeProvider.Ingredients.woodenSlab()).m_126127_(Character.valueOf('C'), RailwaysRecipeProvider.Ingredients.contraptionControls()).m_126127_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.andesiteCasing()).m_126127_(Character.valueOf('*'), RailwaysRecipeProvider.Ingredients.smallCog()).m_126130_("/%/").m_126130_("_C_").m_126130_("#*#"));
    RailwaysRecipeProvider.GeneratedRecipe SMALL_BUFFER = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.SMALL_BUFFER).unlockedBy(RailwaysRecipeProvider.Ingredients::industrialIron).returns(4).viaShaped(b -> b.m_126127_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.industrialIron()).m_206416_(Character.valueOf('_'), RailwaysRecipeProvider.Ingredients.ironSheet()).m_126127_(Character.valueOf('I'), RailwaysRecipeProvider.Ingredients.shaft()).m_126130_("#I_"));
    RailwaysRecipeProvider.GeneratedRecipe BIG_BUFFER = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.BIG_BUFFER).unlockedBy(RailwaysRecipeProvider.Ingredients::smallBuffer).returns(4).viaShaped(b -> b.m_126127_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.industrialIron()).m_206416_(Character.valueOf('_'), RailwaysRecipeProvider.Ingredients.ironSheet()).m_126127_(Character.valueOf('I'), RailwaysRecipeProvider.Ingredients.smallBuffer()).m_126130_("#I_"));
    RailwaysRecipeProvider.GeneratedRecipe LINK_AND_PIN = this.create(RailwaysRecipeProvider.Ingredients::linkPin).unlockedBy(RailwaysRecipeProvider.Ingredients::industrialIron).returns(4).viaShaped(b -> b.m_126127_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.industrialIron()).m_206416_(Character.valueOf('_'), RailwaysRecipeProvider.Ingredients.ironSheet()).m_126127_(Character.valueOf('I'), RailwaysRecipeProvider.Ingredients.shaft()).m_206416_(Character.valueOf(','), RailwaysRecipeProvider.Ingredients.ironNugget()).m_126130_("__ ").m_126130_("#I,").m_126130_("__ "));
    RailwaysRecipeProvider.GeneratedRecipe HEADSTOCK = this.create(RailwaysRecipeProvider.Ingredients::headstock).unlockedBy(RailwaysRecipeProvider.Ingredients::linkPin).viaShaped(b -> b.m_206416_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.linkPinTag()).m_206416_(Character.valueOf('_'), RailwaysRecipeProvider.Ingredients.woodenSlab()).m_126130_(" # ").m_126130_("___"));
    RailwaysRecipeProvider.GeneratedRecipe COPYCAT_HEADSTOCK = this.create(RailwaysRecipeProvider.Ingredients::copycatHeadstock).unlockedBy(RailwaysRecipeProvider.Ingredients::linkPin).viaShaped(b -> b.m_206416_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.linkPinTag()).m_126127_(Character.valueOf('_'), RailwaysRecipeProvider.Ingredients.copycatPanel()).m_126130_(" # ").m_126130_("___"));
    RailwaysRecipeProvider.GeneratedRecipe BUFFER = this.create((ItemProviderEntry<? extends ItemLike>)CRBlocks.TRACK_BUFFER).unlockedBy(RailwaysRecipeProvider.Ingredients::headstock).viaShaped(b -> b.m_126127_(Character.valueOf('#'), RailwaysRecipeProvider.Ingredients.industrialIron()).m_206416_(Character.valueOf('>'), RailwaysRecipeProvider.Ingredients.headstockTag()).m_126127_(Character.valueOf('='), RailwaysRecipeProvider.Ingredients.girder()).m_126130_(">>>").m_126130_("===").m_126130_("# #"));
    RailwaysRecipeProvider.GeneratedRecipe RIVETED_LOCOMETAL = this.create((ItemProviderEntry<? extends ItemLike>)CRPalettes.Styles.RIVETED.get(null)).returns(8).setEmiDefault().viaStonecutting(RailwaysRecipeProvider.Ingredients::ironBlock).create();
    CRPalettes.StyledList<DyedRecipeList> LOCOMETAL_DYEING_8x = new CRPalettes.StyledList<DyedRecipeList>(style -> new DyedRecipeList(color -> new GeneratedRecipeBuilder("palettes/dyeing_8x", (Supplier<? extends ItemLike>)style.get((DyeColor)color)).unlockedByTag(() -> style.dyeGroupTag).returns(8).setEmiDefault().viaShaped(b -> b.m_206416_(Character.valueOf('#'), style.dyeGroupTag).m_206416_(Character.valueOf('d'), RailwaysRecipeProvider.Ingredients.dye(color)).m_126130_("###").m_126130_("#d#").m_126130_("###"))));
    CRPalettes.StyledList<DyedRecipeList> LOCOMETAL_DYEING_1x = new CRPalettes.StyledList<DyedRecipeList>(style -> new DyedRecipeList(color -> new GeneratedRecipeBuilder("palettes/dyeing_1x", (Supplier<? extends ItemLike>)style.get((DyeColor)color)).unlockedByTag(() -> style.dyeGroupTag).viaShapeless(b -> b.m_206419_(style.dyeGroupTag).m_206419_(RailwaysRecipeProvider.Ingredients.dye(color)))));
    DyedRecipeList LOCOMETAL_WRAPPING_BRASS = new DyedRecipeList.NullableDyedRecipeList(color -> new GeneratedRecipeBuilder("palettes/wrapping", (Supplier<? extends ItemLike>)CRPalettes.Styles.BRASS_WRAPPED_SLASHED.get((DyeColor)color)).unlockedBy(() -> (ItemLike)CRPalettes.Styles.SLASHED.get((DyeColor)color).get()).returns(8).setEmiDefault(color == null).viaShaped(b -> b.m_126127_(Character.valueOf('#'), (ItemLike)CRPalettes.Styles.SLASHED.get((DyeColor)color).get()).m_206416_(Character.valueOf('d'), RailwaysRecipeProvider.Ingredients.brassIngot()).m_126130_("###").m_126130_("#d#").m_126130_("###")));
    DyedRecipeList LOCOMETAL_WRAPPING_COPPER = new DyedRecipeList.NullableDyedRecipeList(color -> new GeneratedRecipeBuilder("palettes/wrapping", (Supplier<? extends ItemLike>)CRPalettes.Styles.COPPER_WRAPPED_SLASHED.get((DyeColor)color)).unlockedBy(() -> (ItemLike)CRPalettes.Styles.SLASHED.get((DyeColor)color).get()).returns(8).setEmiDefault(color == null).viaShaped(b -> b.m_126127_(Character.valueOf('#'), (ItemLike)CRPalettes.Styles.SLASHED.get((DyeColor)color).get()).m_206416_(Character.valueOf('d'), RailwaysRecipeProvider.Ingredients.copperIngot()).m_126130_("###").m_126130_("#d#").m_126130_("###")));
    DyedRecipeList LOCOMETAL_WRAPPING_IRON = new DyedRecipeList.NullableDyedRecipeList(color -> new GeneratedRecipeBuilder("palettes/wrapping", (Supplier<? extends ItemLike>)CRPalettes.Styles.IRON_WRAPPED_SLASHED.get((DyeColor)color)).unlockedBy(() -> (ItemLike)CRPalettes.Styles.SLASHED.get((DyeColor)color).get()).returns(8).setEmiDefault(color == null).viaShaped(b -> b.m_126127_(Character.valueOf('#'), (ItemLike)CRPalettes.Styles.SLASHED.get((DyeColor)color).get()).m_206416_(Character.valueOf('d'), RailwaysRecipeProvider.Ingredients.ironIngot()).m_126130_("###").m_126130_("#d#").m_126130_("###")));
    CRPalettes.CyclingStyleList<DyedRecipeList> LOCOMETAL_CYCLING = new CRPalettes.CyclingStyleList<DyedRecipeList>(style -> new DyedRecipeList.NullableDyedRecipeList(color -> new GeneratedRecipeBuilder("palettes/cycling", (Supplier<? extends ItemLike>)style.get((DyeColor)color)).setEmiDefault(color == null && style != CRPalettes.Styles.RIVETED).viaStonecuttingTag(() -> CRPalettes.CYCLE_GROUPS.get(color)).create()));
    RailwaysRecipeProvider.GeneratedRecipe FUEL_TANK = this.create((ItemProviderEntry<? extends ItemLike>)AbstractionUtils.getFluidTankBlockEntry()).unlockedBy((Supplier<? extends ItemLike>)AllBlocks.FLUID_TANK).viaShaped(b -> b.m_126127_(Character.valueOf('S'), RailwaysRecipeProvider.Ingredients.sturdySheet()).m_126127_(Character.valueOf('F'), (ItemLike)AllBlocks.FLUID_TANK.get()).m_126130_("S").m_126130_("F").m_126130_("S"));
    RailwaysRecipeProvider.GeneratedRecipe PORTABLE_FUEL_INTERFACE = this.create((ItemProviderEntry<? extends ItemLike>)AbstractionUtils.getPortableFuelInterfaceBlockEntry()).unlockedBy((Supplier<? extends ItemLike>)AllBlocks.PORTABLE_FLUID_INTERFACE).viaShapeless(b -> b.m_126209_(RailwaysRecipeProvider.Ingredients.railwayCasing()).m_126209_(RailwaysRecipeProvider.Ingredients.chute()));

    GeneratedRecipeBuilder create(Supplier<ItemLike> result) {
        return new GeneratedRecipeBuilder("/", result);
    }

    GeneratedRecipeBuilder create(ResourceLocation result) {
        return new GeneratedRecipeBuilder("/", result);
    }

    GeneratedRecipeBuilder create(ItemProviderEntry<? extends ItemLike> result) {
        return this.create(() -> result.get());
    }

    public RailwaysStandardRecipeGen(PackOutput pOutput) {
        super(pOutput);
    }

    public String m_6055_() {
        return "Steam 'n' Rails Standard Recipes";
    }

    class GeneratedRecipeBuilder {
        private final String path;
        private String suffix;
        private Supplier<? extends ItemLike> result;
        private ResourceLocation compatDatagenOutput;
        private Supplier<ItemPredicate> unlockedBy;
        private int amount;
        private boolean addToEmiDefaults;

        private GeneratedRecipeBuilder(String path) {
            this.path = path;
            this.suffix = "";
            this.amount = 1;
        }

        public GeneratedRecipeBuilder(String path, Supplier<? extends ItemLike> result) {
            this(path);
            this.result = result;
        }

        public GeneratedRecipeBuilder(String path, ResourceLocation result) {
            this(path);
            this.compatDatagenOutput = result;
        }

        GeneratedRecipeBuilder returns(int amount) {
            this.amount = amount;
            return this;
        }

        GeneratedRecipeBuilder unlockedBy(Supplier<? extends ItemLike> item) {
            this.unlockedBy = () -> ItemPredicate.Builder.m_45068_().m_151445_(new ItemLike[]{(ItemLike)item.get()}).m_45077_();
            return this;
        }

        GeneratedRecipeBuilder unlockedByTag(Supplier<TagKey<Item>> tag) {
            this.unlockedBy = () -> ItemPredicate.Builder.m_45068_().m_204145_((TagKey)tag.get()).m_45077_();
            return this;
        }

        GeneratedRecipeBuilder withSuffix(String suffix) {
            this.suffix = suffix;
            return this;
        }

        GeneratedRecipeBuilder setEmiDefault() {
            return this.setEmiDefault(true);
        }

        GeneratedRecipeBuilder setEmiDefault(boolean addToEmiDefaults) {
            this.addToEmiDefaults = addToEmiDefaults;
            return this;
        }

        RailwaysRecipeProvider.GeneratedRecipe viaShaped(UnaryOperator<ShapedRecipeBuilder> builder) {
            return RailwaysStandardRecipeGen.this.register(consumer -> {
                ShapedRecipeBuilder b = (ShapedRecipeBuilder)builder.apply(ShapedRecipeBuilder.m_246608_((RecipeCategory)RecipeCategory.MISC, (ItemLike)this.result.get(), (int)this.amount));
                if (this.unlockedBy != null) {
                    b.m_126132_("has_item", (CriterionTriggerInstance)RecipeProvider.m_126011_((ItemPredicate[])new ItemPredicate[]{this.unlockedBy.get()}));
                }
                b.m_126140_(consumer, this.createLocation("crafting"));
            });
        }

        RailwaysRecipeProvider.GeneratedRecipe viaShapeless(UnaryOperator<ShapelessRecipeBuilder> builder) {
            return RailwaysStandardRecipeGen.this.register(consumer -> {
                ShapelessRecipeBuilder b = (ShapelessRecipeBuilder)builder.apply(ShapelessRecipeBuilder.m_246517_((RecipeCategory)RecipeCategory.MISC, (ItemLike)this.result.get(), (int)this.amount));
                if (this.unlockedBy != null) {
                    b.m_126132_("has_item", (CriterionTriggerInstance)RecipeProvider.m_126011_((ItemPredicate[])new ItemPredicate[]{this.unlockedBy.get()}));
                }
                b.m_126140_(consumer, this.createLocation("crafting"));
            });
        }

        private static ResourceLocation clean(ResourceLocation loc) {
            String path = loc.m_135815_();
            while (path.contains("//")) {
                path = path.replaceAll("//", "/");
            }
            return new ResourceLocation(loc.m_135827_(), path);
        }

        private ResourceLocation createSimpleLocation(String recipeType) {
            ResourceLocation loc = GeneratedRecipeBuilder.clean(Railways.asResource(recipeType + "/" + this.getRegistryName().m_135815_() + this.suffix));
            if (this.addToEmiDefaults) {
                EmiRecipeDefaultsGen.DEFAULT_RECIPES.add(loc);
            }
            return loc;
        }

        private ResourceLocation createLocation(String recipeType) {
            ResourceLocation loc = GeneratedRecipeBuilder.clean(Railways.asResource(recipeType + "/" + this.path + "/" + this.getRegistryName().m_135815_() + this.suffix));
            if (this.addToEmiDefaults) {
                EmiRecipeDefaultsGen.DEFAULT_RECIPES.add(loc);
            }
            return loc;
        }

        private ResourceLocation getRegistryName() {
            return this.compatDatagenOutput == null ? RegisteredObjects.getKeyOrThrow((Item)this.result.get().m_5456_()) : this.compatDatagenOutput;
        }

        GeneratedCookingRecipeBuilder viaCooking(Supplier<? extends ItemLike> item) {
            return this.unlockedBy(item).viaCookingIngredient(() -> Ingredient.m_43929_((ItemLike[])new ItemLike[]{(ItemLike)item.get()}));
        }

        GeneratedCookingRecipeBuilder viaCookingTag(Supplier<TagKey<Item>> tag) {
            return this.unlockedByTag(tag).viaCookingIngredient(() -> Ingredient.m_204132_((TagKey)((TagKey)tag.get())));
        }

        GeneratedCookingRecipeBuilder viaCookingIngredient(Supplier<Ingredient> ingredient) {
            return new GeneratedCookingRecipeBuilder(ingredient);
        }

        GeneratedStonecuttingRecipeBuilder viaStonecutting(Supplier<? extends ItemLike> item) {
            return this.unlockedBy(item).viaStonecuttingIngrdient(() -> Ingredient.m_43929_((ItemLike[])new ItemLike[]{(ItemLike)item.get()}));
        }

        GeneratedStonecuttingRecipeBuilder viaStonecuttingTag(Supplier<TagKey<Item>> tag) {
            return this.unlockedByTag(tag).viaStonecuttingIngrdient(() -> Ingredient.m_204132_((TagKey)((TagKey)tag.get())));
        }

        GeneratedStonecuttingRecipeBuilder viaStonecuttingIngrdient(Supplier<Ingredient> ingredient) {
            return new GeneratedStonecuttingRecipeBuilder(ingredient);
        }

        class GeneratedCookingRecipeBuilder {
            private final Supplier<Ingredient> ingredient;
            private float exp;
            private int cookingTime;
            private final SimpleCookingSerializer<?> FURNACE = (SimpleCookingSerializer)RecipeSerializer.f_44091_;
            private final SimpleCookingSerializer<?> SMOKER = (SimpleCookingSerializer)RecipeSerializer.f_44093_;
            private final SimpleCookingSerializer<?> BLAST = (SimpleCookingSerializer)RecipeSerializer.f_44092_;
            private final SimpleCookingSerializer<?> CAMPFIRE = (SimpleCookingSerializer)RecipeSerializer.f_44094_;

            GeneratedCookingRecipeBuilder(Supplier<Ingredient> ingredient) {
                this.ingredient = ingredient;
                this.cookingTime = 200;
                this.exp = 0.0f;
            }

            GeneratedCookingRecipeBuilder forDuration(int duration) {
                this.cookingTime = duration;
                return this;
            }

            GeneratedCookingRecipeBuilder rewardXP(float xp) {
                this.exp = xp;
                return this;
            }

            RailwaysRecipeProvider.GeneratedRecipe inFurnace() {
                return this.inFurnace(b -> b);
            }

            RailwaysRecipeProvider.GeneratedRecipe inFurnace(UnaryOperator<SimpleCookingRecipeBuilder> builder) {
                return this.create(this.FURNACE, builder, 1.0f);
            }

            RailwaysRecipeProvider.GeneratedRecipe inSmoker() {
                return this.inSmoker(b -> b);
            }

            RailwaysRecipeProvider.GeneratedRecipe inSmoker(UnaryOperator<SimpleCookingRecipeBuilder> builder) {
                this.create(this.FURNACE, builder, 1.0f);
                this.create(this.CAMPFIRE, builder, 3.0f);
                return this.create(this.SMOKER, builder, 0.5f);
            }

            RailwaysRecipeProvider.GeneratedRecipe inBlastFurnace() {
                return this.inBlastFurnace(b -> b);
            }

            RailwaysRecipeProvider.GeneratedRecipe inBlastFurnace(UnaryOperator<SimpleCookingRecipeBuilder> builder) {
                this.create(this.FURNACE, builder, 1.0f);
                return this.create(this.BLAST, builder, 0.5f);
            }

            private RailwaysRecipeProvider.GeneratedRecipe create(SimpleCookingSerializer<?> serializer, UnaryOperator<SimpleCookingRecipeBuilder> builder, float cookingTimeModifier) {
                return RailwaysStandardRecipeGen.this.register(consumer -> {
                    boolean isOtherMod = GeneratedRecipeBuilder.this.compatDatagenOutput != null;
                    SimpleCookingRecipeBuilder b = (SimpleCookingRecipeBuilder)builder.apply(SimpleCookingRecipeBuilder.m_247020_((Ingredient)this.ingredient.get(), (RecipeCategory)RecipeCategory.MISC, (ItemLike)(isOtherMod ? Items.f_42329_ : GeneratedRecipeBuilder.this.result.get()), (float)this.exp, (int)((int)((float)this.cookingTime * cookingTimeModifier))));
                    if (GeneratedRecipeBuilder.this.unlockedBy != null) {
                        b.m_126132_("has_item", (CriterionTriggerInstance)RecipeProvider.m_126011_((ItemPredicate[])new ItemPredicate[]{GeneratedRecipeBuilder.this.unlockedBy.get()}));
                    }
                    b.m_126140_(consumer, GeneratedRecipeBuilder.this.createSimpleLocation(RegisteredObjects.getKeyOrThrow((RecipeSerializer)serializer).m_135815_()));
                });
            }
        }

        class GeneratedStonecuttingRecipeBuilder {
            private final Supplier<Ingredient> ingredient;

            GeneratedStonecuttingRecipeBuilder(Supplier<Ingredient> ingredient) {
                this.ingredient = ingredient;
            }

            private RailwaysRecipeProvider.GeneratedRecipe create(UnaryOperator<SingleItemRecipeBuilder> builder) {
                return RailwaysStandardRecipeGen.this.register(consumer -> {
                    SingleItemRecipeBuilder b = (SingleItemRecipeBuilder)builder.apply(SingleItemRecipeBuilder.m_246944_((Ingredient)this.ingredient.get(), (RecipeCategory)RecipeCategory.MISC, (ItemLike)GeneratedRecipeBuilder.this.result.get(), (int)GeneratedRecipeBuilder.this.amount));
                    if (GeneratedRecipeBuilder.this.unlockedBy != null) {
                        b.m_126132_("has_item", (CriterionTriggerInstance)RecipeProvider.m_126011_((ItemPredicate[])new ItemPredicate[]{GeneratedRecipeBuilder.this.unlockedBy.get()}));
                    }
                    b.m_126140_(consumer, GeneratedRecipeBuilder.this.createLocation("stonecutting"));
                });
            }

            private RailwaysRecipeProvider.GeneratedRecipe create() {
                return this.create(b -> b);
            }
        }
    }
}

