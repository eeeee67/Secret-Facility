/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.data.CachedOutput
 *  net.minecraft.data.DataProvider
 *  net.minecraft.data.PackOutput
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.item.Item
 *  org.jetbrains.annotations.NotNull
 */
package com.railwayteam.railways.base.data.compat.emi;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.railwayteam.railways.registry.CRPalettes;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;

public class EmiRecipeDefaultsGen
implements DataProvider {
    public static final List<ResourceLocation> DEFAULT_RECIPES = new ArrayList<ResourceLocation>();
    public static final Map<TagKey<Item>, ResourceLocation> TAG_DEFAULTS = new LinkedHashMap<TagKey<Item>, ResourceLocation>();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final PackOutput packOutput;

    public EmiRecipeDefaultsGen(PackOutput packOutput) {
        this.packOutput = packOutput;
    }

    public CompletableFuture<?> m_213708_(@NotNull CachedOutput output) {
        Path path = this.packOutput.m_245114_().resolve("assets/emi/recipe/defaults/railways.json");
        return DataProvider.m_253162_((CachedOutput)output, (JsonElement)this.run(), (Path)path);
    }

    private JsonElement run() {
        JsonObject object = new JsonObject();
        JsonArray added = new JsonArray();
        JsonObject tags = new JsonObject();
        DEFAULT_RECIPES.forEach(loc -> added.add(loc.toString()));
        TAG_DEFAULTS.put(CRPalettes.CYCLE_GROUPS.get(null), CRPalettes.Styles.RIVETED.get(null).getId());
        TAG_DEFAULTS.forEach((tag, itemLoc) -> {
            String tagString = "#item:" + tag.f_203868_();
            String itemString = "item:" + itemLoc;
            tags.addProperty(tagString, itemString);
        });
        object.add("added", (JsonElement)added);
        object.add("tags", (JsonElement)tags);
        object.add("resolutions", (JsonElement)new JsonObject());
        object.add("disabled", (JsonElement)new JsonArray());
        return object;
    }

    @NotNull
    public String m_6055_() {
        return "Steam 'n' Rails EMI recipe tree defaults";
    }
}

