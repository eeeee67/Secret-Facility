/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.tterrag.registrate.providers.RegistrateTagsProvider
 *  net.minecraft.core.Registry
 *  net.minecraft.data.tags.TagsProvider$TagAppender
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 */
package com.github.talrey.createdeco.api;

import com.github.talrey.createdeco.api.CDTagGen;
import com.tterrag.registrate.providers.RegistrateTagsProvider;
import java.util.function.Consumer;
import net.minecraft.core.Registry;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;

public class LoaderTag<T> {
    public TagKey<T> tag;
    public TagKey<T> forge;
    public TagKey<T> fabric;

    public LoaderTag(TagKey<T> common, TagKey<T> forge, TagKey<T> fabric) {
        this.tag = common;
        this.forge = forge;
        this.fabric = fabric;
    }

    public LoaderTag(ResourceKey<? extends Registry<T>> registry, ResourceLocation common, ResourceLocation forge, ResourceLocation fabric) {
        this(TagKey.m_203882_(registry, (ResourceLocation)common), TagKey.m_203882_(registry, (ResourceLocation)forge), TagKey.m_203882_(registry, (ResourceLocation)fabric));
    }

    public static <T> LoaderTag<T> standard(ResourceKey<? extends Registry<T>> registry, String common, String forge, String fabric) {
        return new LoaderTag<T>(registry, new ResourceLocation("createdeco", "internal/" + common), new ResourceLocation("forge", forge), new ResourceLocation("c", fabric));
    }

    public static <T> LoaderTag<T> same(ResourceKey<? extends Registry<T>> registry, String path) {
        return LoaderTag.standard(registry, path, path, path);
    }

    public LoaderTag<T> genBoth(RegistrateTagsProvider<T> tags, Consumer<TagsProvider.TagAppender> cons) {
        cons.accept(CDTagGen.append(tags, this.fabric));
        cons.accept(CDTagGen.append(tags, this.forge));
        return this;
    }

    public LoaderTag<T> genCommon(RegistrateTagsProvider<T> tags) {
        CDTagGen.append(tags, this.tag).m_176839_(this.forge.f_203868_()).m_176839_(this.fabric.f_203868_());
        return this;
    }
}

