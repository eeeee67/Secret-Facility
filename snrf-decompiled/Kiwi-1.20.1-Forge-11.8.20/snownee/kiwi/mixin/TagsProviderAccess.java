/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Registry
 *  net.minecraft.data.tags.TagsProvider
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.tags.TagBuilder
 *  net.minecraft.tags.TagKey
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package snownee.kiwi.mixin;

import net.minecraft.core.Registry;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagBuilder;
import net.minecraft.tags.TagKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={TagsProvider.class})
public interface TagsProviderAccess<T> {
    @Accessor
    public ResourceKey<? extends Registry<T>> getRegistryKey();

    @Accessor(remap=false)
    public String getModId();

    @Invoker
    public TagBuilder callGetOrCreateRawBuilder(TagKey<T> var1);
}

