/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.data.CachedOutput
 *  net.minecraft.data.DataProvider
 *  net.minecraft.data.PackOutput
 *  net.minecraft.world.item.Item
 *  org.jetbrains.annotations.NotNull
 */
package com.railwayteam.railways.base.data.compat.emi;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.railwayteam.railways.multiloader.CommonTag;
import com.railwayteam.railways.multiloader.CommonTags;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;

public class EmiExcludedTagGen
implements DataProvider {
    private static final String INDENT = "  ";
    private final PackOutput packOutput;

    public EmiExcludedTagGen(PackOutput packOutput) {
        this.packOutput = packOutput;
    }

    @NotNull
    public CompletableFuture<?> m_213708_(@NotNull CachedOutput output) {
        Path path = this.packOutput.m_245114_().resolve("assets/emi/tag/exclusions/railways.json");
        return DataProvider.m_253162_((CachedOutput)output, (JsonElement)this.run(), (Path)path);
    }

    private JsonElement run() {
        JsonObject object = new JsonObject();
        JsonArray item = new JsonArray();
        for (CommonTag<Item> commonTag : CommonTags.ALL_ITEMS) {
            item.add(commonTag.tag.f_203868_().toString());
        }
        object.add("item", (JsonElement)item);
        JsonArray block = new JsonArray();
        for (CommonTag<Item> commonTag : CommonTags.ALL_BLOCKS) {
            block.add(commonTag.tag.f_203868_().toString());
        }
        object.add("block", (JsonElement)block);
        return object;
    }

    public String m_6055_() {
        return "Steam 'n' Rails EMI excluded tags";
    }
}

