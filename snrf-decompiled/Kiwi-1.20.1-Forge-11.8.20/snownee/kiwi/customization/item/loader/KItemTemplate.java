/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.serialization.Codec
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 */
package snownee.kiwi.customization.item.loader;

import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import snownee.kiwi.customization.CustomizationRegistries;
import snownee.kiwi.customization.item.loader.ItemDefinitionProperties;
import snownee.kiwi.util.resource.OneTimeLoader;

public abstract class KItemTemplate {
    protected final Optional<ItemDefinitionProperties> properties;

    public static Codec<KItemTemplate> codec() {
        return CustomizationRegistries.ITEM_TEMPLATE.m_194605_().dispatch("type", KItemTemplate::type, type -> type.codec().get());
    }

    protected KItemTemplate(Optional<ItemDefinitionProperties> properties) {
        this.properties = properties;
    }

    public abstract Type<?> type();

    public abstract void resolve(ResourceLocation var1, OneTimeLoader.Context var2);

    abstract Item createItem(ResourceLocation var1, Item.Properties var2, JsonObject var3);

    public final Optional<ItemDefinitionProperties> properties() {
        return this.properties;
    }

    public record Type<T extends KItemTemplate>(Supplier<Codec<T>> codec) {
    }
}

