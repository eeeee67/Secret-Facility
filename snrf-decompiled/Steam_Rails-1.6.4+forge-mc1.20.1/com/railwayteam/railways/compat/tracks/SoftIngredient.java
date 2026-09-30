/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.crafting.Ingredient
 *  org.jetbrains.annotations.NotNull
 */
package com.railwayteam.railways.compat.tracks;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.stream.Stream;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.NotNull;

public class SoftIngredient
extends Ingredient {
    public final ResourceLocation item;

    public SoftIngredient(ResourceLocation item) {
        super(Stream.empty());
        this.item = item;
    }

    public static SoftIngredient of(ResourceLocation item) {
        return new SoftIngredient(item);
    }

    @NotNull
    public JsonElement m_43942_() {
        JsonObject jsonobject = new JsonObject();
        jsonobject.addProperty("item", this.item.toString());
        return jsonobject;
    }

    public boolean m_43947_() {
        return false;
    }
}

