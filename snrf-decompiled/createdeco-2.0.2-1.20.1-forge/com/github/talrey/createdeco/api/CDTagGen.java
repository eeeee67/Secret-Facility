/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.tterrag.registrate.providers.RegistrateItemTagsProvider
 *  com.tterrag.registrate.providers.RegistrateTagsProvider
 *  net.minecraft.data.tags.TagsProvider$TagAppender
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.item.Item
 */
package com.github.talrey.createdeco.api;

import com.tterrag.registrate.providers.RegistrateItemTagsProvider;
import com.tterrag.registrate.providers.RegistrateTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class CDTagGen {
    public static TagsProvider.TagAppender<Item> append(RegistrateItemTagsProvider prov, TagKey<Item> tag) {
        return CDTagGen.append(prov, tag);
    }

    public static <T> TagsProvider.TagAppender append(RegistrateTagsProvider<T> prov, TagKey<T> tag) {
        return prov.addTag(tag);
    }
}

