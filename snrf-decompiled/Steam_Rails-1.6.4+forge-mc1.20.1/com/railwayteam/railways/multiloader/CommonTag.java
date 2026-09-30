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
package com.railwayteam.railways.multiloader;

import com.railwayteam.railways.Railways;
import com.railwayteam.railways.base.data.CRTagGen;
import com.tterrag.registrate.providers.RegistrateTagsProvider;
import java.util.function.Consumer;
import net.minecraft.core.Registry;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;

public class CommonTag<T> {
    public final TagKey<T> tag;
    public final TagKey<T> fabric;
    public final TagKey<T> forge;

    public CommonTag(TagKey<T> common, TagKey<T> fabric, TagKey<T> forge) {
        this.tag = common;
        this.fabric = fabric;
        this.forge = forge;
    }

    public CommonTag(ResourceKey<? extends Registry<T>> registry, ResourceLocation common, ResourceLocation fabric, ResourceLocation forge) {
        this(TagKey.m_203882_(registry, (ResourceLocation)common), TagKey.m_203882_(registry, (ResourceLocation)fabric), TagKey.m_203882_(registry, (ResourceLocation)forge));
    }

    public static <T> CommonTag<T> conventional(ResourceKey<? extends Registry<T>> registry, String common, String fabric, String forge) {
        return new CommonTag<T>(registry, Railways.asResource("internal/" + common), new ResourceLocation("c", fabric), new ResourceLocation("forge", forge));
    }

    public CommonTag<T> generateBoth(RegistrateTagsProvider<T> tags, Consumer<TagsProvider.TagAppender<T>> consumer) {
        consumer.accept(CRTagGen.tagAppender(tags, this.fabric));
        consumer.accept(CRTagGen.tagAppender(tags, this.forge));
        return this;
    }

    public CommonTag<T> generateCommon(RegistrateTagsProvider<T> tags) {
        CRTagGen.tagAppender(tags, this.tag).m_176841_(this.fabric.f_203868_()).m_176841_(this.forge.f_203868_());
        return this;
    }
}

