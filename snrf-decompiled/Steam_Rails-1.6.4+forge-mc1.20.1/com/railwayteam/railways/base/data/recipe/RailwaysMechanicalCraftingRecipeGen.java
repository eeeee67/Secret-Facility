/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.data.recipe.MechanicalCraftingRecipeBuilder
 *  com.simibubi.create.foundation.utility.RegisteredObjects
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.data.PackOutput
 *  net.minecraft.data.recipes.RecipeProvider
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 *  org.jetbrains.annotations.NotNull
 */
package com.railwayteam.railways.base.data.recipe;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.base.data.compat.emi.EmiRecipeDefaultsGen;
import com.railwayteam.railways.base.data.recipe.DyedRecipeList;
import com.railwayteam.railways.base.data.recipe.RailwaysRecipeProvider;
import com.railwayteam.railways.base.data.recipe.forge.RailwaysMechanicalCraftingRecipeGenImpl;
import com.railwayteam.railways.registry.CRPalettes;
import com.simibubi.create.foundation.data.recipe.MechanicalCraftingRecipeBuilder;
import com.simibubi.create.foundation.utility.RegisteredObjects;
import dev.architectury.injectables.annotations.ExpectPlatform;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;

public abstract class RailwaysMechanicalCraftingRecipeGen
extends RailwaysRecipeProvider {
    DyedRecipeList BOILERS = new DyedRecipeList.NullableDyedRecipeList(color -> this.create(() -> (ItemLike)CRPalettes.Styles.BOILER.get((DyeColor)color).get()).returns(4).setEmiDefault(color == null).recipe(b -> b.key(Character.valueOf('#'), (ItemLike)CRPalettes.Styles.SLASHED.get((DyeColor)color).get()).key(Character.valueOf('u'), (ItemLike)Items.f_42446_).key(Character.valueOf('/'), (ItemLike)Items.f_42585_).patternLine("  #  ").patternLine(" #u# ").patternLine("#///#").patternLine(" #/# ").patternLine("  #  ")));
    DyedRecipeList BRASS_WRAPPED_BOILERS = new DyedRecipeList.NullableDyedRecipeList(color -> this.create(() -> (ItemLike)CRPalettes.Styles.BRASS_WRAPPED_BOILER.get((DyeColor)color).get()).returns(4).setEmiDefault(color == null).recipe(b -> b.key(Character.valueOf('#'), (ItemLike)CRPalettes.Styles.BRASS_WRAPPED_SLASHED.get((DyeColor)color).get()).key(Character.valueOf('u'), (ItemLike)Items.f_42446_).key(Character.valueOf('/'), (ItemLike)Items.f_42585_).patternLine("  #  ").patternLine(" #u# ").patternLine("#///#").patternLine(" #/# ").patternLine("  #  ")));
    DyedRecipeList COPPER_WRAPPED_BOILERS = new DyedRecipeList.NullableDyedRecipeList(color -> this.create(() -> (ItemLike)CRPalettes.Styles.COPPER_WRAPPED_BOILER.get((DyeColor)color).get()).returns(4).setEmiDefault(color == null).recipe(b -> b.key(Character.valueOf('#'), (ItemLike)CRPalettes.Styles.COPPER_WRAPPED_SLASHED.get((DyeColor)color).get()).key(Character.valueOf('u'), (ItemLike)Items.f_42446_).key(Character.valueOf('/'), (ItemLike)Items.f_42585_).patternLine("  #  ").patternLine(" #u# ").patternLine("#///#").patternLine(" #/# ").patternLine("  #  ")));
    DyedRecipeList IRON_WRAPPED_BOILERS = new DyedRecipeList.NullableDyedRecipeList(color -> this.create(() -> (ItemLike)CRPalettes.Styles.IRON_WRAPPED_BOILER.get((DyeColor)color).get()).returns(4).setEmiDefault(color == null).recipe(b -> b.key(Character.valueOf('#'), (ItemLike)CRPalettes.Styles.IRON_WRAPPED_SLASHED.get((DyeColor)color).get()).key(Character.valueOf('u'), (ItemLike)Items.f_42446_).key(Character.valueOf('/'), (ItemLike)Items.f_42585_).patternLine("  #  ").patternLine(" #u# ").patternLine("#///#").patternLine(" #/# ").patternLine("  #  ")));

    protected RailwaysMechanicalCraftingRecipeGen(PackOutput pPackoutput) {
        super(pPackoutput);
    }

    GeneratedRecipeBuilder create(Supplier<ItemLike> result) {
        return new GeneratedRecipeBuilder(result);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static RecipeProvider create(PackOutput gen) {
        return RailwaysMechanicalCraftingRecipeGenImpl.create(gen);
    }

    @NotNull
    public String m_6055_() {
        return "Steam 'n' Rails Mechanical Crafting Recipes";
    }

    class GeneratedRecipeBuilder {
        private String suffix = "";
        private Supplier<ItemLike> result;
        private int amount;
        private boolean addToEmiDefaults;

        public GeneratedRecipeBuilder(Supplier<ItemLike> result) {
            this.result = result;
            this.amount = 1;
        }

        GeneratedRecipeBuilder returns(int amount) {
            this.amount = amount;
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

        private static ResourceLocation clean(ResourceLocation loc) {
            String path = loc.m_135815_();
            while (path.contains("//")) {
                path = path.replaceAll("//", "/");
            }
            return new ResourceLocation(loc.m_135827_(), path);
        }

        RailwaysRecipeProvider.GeneratedRecipe recipe(UnaryOperator<MechanicalCraftingRecipeBuilder> builder) {
            return RailwaysMechanicalCraftingRecipeGen.this.register(consumer -> {
                MechanicalCraftingRecipeBuilder b = (MechanicalCraftingRecipeBuilder)builder.apply(MechanicalCraftingRecipeBuilder.shapedRecipe((ItemLike)this.result.get(), (int)this.amount));
                ResourceLocation location = GeneratedRecipeBuilder.clean(Railways.asResource("mechanical_crafting/" + RegisteredObjects.getKeyOrThrow((Item)this.result.get().m_5456_()).m_135815_() + this.suffix));
                if (this.addToEmiDefaults) {
                    EmiRecipeDefaultsGen.DEFAULT_RECIPES.add(location);
                }
                b.build(consumer, location);
            });
        }
    }
}

