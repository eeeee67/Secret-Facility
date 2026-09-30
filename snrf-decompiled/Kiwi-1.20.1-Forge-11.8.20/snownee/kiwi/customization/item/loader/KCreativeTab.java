/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.util.ExtraCodecs
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.Item
 */
package snownee.kiwi.customization.item.loader;

import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;

public record KCreativeTab(int order, ResourceKey<Item> icon, Optional<ResourceKey<CreativeModeTab>> insert, List<ResourceKey<Item>> contents) {
    public static final Codec<KCreativeTab> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.optionalFieldOf("order", (Object)0).forGetter(KCreativeTab::order), (App)ResourceKey.m_195966_((ResourceKey)Registries.f_256913_).optionalFieldOf("icon").forGetter($ -> Optional.ofNullable($.icon())), (App)ResourceKey.m_195966_((ResourceKey)Registries.f_279569_).optionalFieldOf("insert").forGetter(KCreativeTab::insert), (App)ExtraCodecs.m_144637_((Codec)Codec.list((Codec)ResourceKey.m_195966_((ResourceKey)Registries.f_256913_))).optionalFieldOf("contents", List.of()).forGetter(KCreativeTab::contents)).apply((Applicative)instance, KCreativeTab::create));

    public static KCreativeTab create(int order, Optional<ResourceKey<Item>> icon, Optional<ResourceKey<CreativeModeTab>> insert, List<ResourceKey<Item>> contents) {
        if (icon.isPresent() && insert.isPresent()) {
            throw new IllegalArgumentException("Both icon and insert are present");
        }
        return new KCreativeTab(order, icon.orElse(contents.get(0)), insert, contents);
    }
}

