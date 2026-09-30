/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 */
package snownee.kiwi.customization.item.loader;

import com.google.common.collect.Maps;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import snownee.kiwi.customization.item.MultipleBlockItem;

public class ItemCodecs {
    private static final Map<ResourceLocation, MapCodec<Item>> CODECS = Maps.newHashMap();
    public static final String ITEM_PROPERTIES_KEY = "properties";
    private static final Codec<Item.Properties> ITEM_PROPERTIES = Codec.unit(Item.Properties::new);
    public static final Function<Item.Properties, Item> SIMPLE_ITEM_FACTORY = Item::new;
    public static final MapCodec<Item> ITEM = ItemCodecs.simpleCodec(SIMPLE_ITEM_FACTORY);

    public static <I extends Item> RecordCodecBuilder<I, Item.Properties> propertiesCodec() {
        return ITEM_PROPERTIES.fieldOf(ITEM_PROPERTIES_KEY).forGetter(item -> {
            throw new UnsupportedOperationException();
        });
    }

    public static <I extends Item> MapCodec<I> simpleCodec(Function<Item.Properties, I> function) {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(ItemCodecs.propertiesCodec()).apply((Applicative)instance, function));
    }

    public static void register(ResourceLocation key, MapCodec<? extends Item> codec) {
        CODECS.put(key, codec);
    }

    public static MapCodec<Item> get(ResourceLocation key) {
        return Objects.requireNonNull(CODECS.get(key), () -> ((ResourceLocation)key).toString());
    }

    static {
        ItemCodecs.register(new ResourceLocation("item"), ITEM);
        ItemCodecs.register(new ResourceLocation("blocks"), MultipleBlockItem.CODEC);
    }
}

