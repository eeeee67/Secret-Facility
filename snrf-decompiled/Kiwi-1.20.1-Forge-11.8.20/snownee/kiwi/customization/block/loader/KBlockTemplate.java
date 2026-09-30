/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 */
package snownee.kiwi.customization.block.loader;

import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import snownee.kiwi.customization.CustomizationRegistries;
import snownee.kiwi.customization.block.loader.BlockDefinitionProperties;
import snownee.kiwi.customization.block.loader.KMaterial;
import snownee.kiwi.util.resource.OneTimeLoader;

public abstract class KBlockTemplate {
    protected final Optional<BlockDefinitionProperties> properties;

    public static Codec<KBlockTemplate> codec(MapCodec<Optional<KMaterial>> materialCodec) {
        return CustomizationRegistries.BLOCK_TEMPLATE.m_194605_().dispatch("type", KBlockTemplate::type, type -> type.codec().apply(materialCodec));
    }

    protected KBlockTemplate(Optional<BlockDefinitionProperties> properties) {
        this.properties = properties;
    }

    public abstract Type<?> type();

    public abstract void resolve(ResourceLocation var1, OneTimeLoader.Context var2);

    abstract Block createBlock(ResourceLocation var1, BlockBehaviour.Properties var2, JsonObject var3);

    public final Optional<BlockDefinitionProperties> properties() {
        return this.properties;
    }

    public record Type<T extends KBlockTemplate>(Function<MapCodec<Optional<KMaterial>>, Codec<T>> codec) {
    }
}

