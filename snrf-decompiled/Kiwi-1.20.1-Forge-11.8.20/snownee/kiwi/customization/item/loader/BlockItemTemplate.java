/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.google.gson.JsonObject
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.BedItem
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.DoubleHighBlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ScaffoldingBlockItem
 *  net.minecraft.world.level.block.BedBlock
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.DoorBlock
 *  net.minecraft.world.level.block.DoublePlantBlock
 *  net.minecraft.world.level.block.ScaffoldingBlock
 */
package snownee.kiwi.customization.item.loader;

import com.google.common.base.Preconditions;
import com.google.gson.JsonObject;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import java.util.function.BiFunction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BedItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ScaffoldingBlockItem;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.ScaffoldingBlock;
import snownee.kiwi.customization.item.loader.ItemDefinitionProperties;
import snownee.kiwi.customization.item.loader.KItemTemplate;
import snownee.kiwi.customization.item.loader.KItemTemplates;
import snownee.kiwi.util.resource.OneTimeLoader;

public final class BlockItemTemplate
extends KItemTemplate {
    private final Optional<ResourceLocation> block;
    private final String clazz;
    private BiFunction<Block, Item.Properties, Item> constructor;

    public BlockItemTemplate(Optional<ItemDefinitionProperties> properties, Optional<ResourceLocation> block, String clazz) {
        super(properties);
        this.block = block;
        this.clazz = clazz;
    }

    public static Codec<BlockItemTemplate> directCodec() {
        return RecordCodecBuilder.create(instance -> instance.group((App)ItemDefinitionProperties.mapCodecField().forGetter(KItemTemplate::properties), (App)ResourceLocation.f_135803_.optionalFieldOf("block").forGetter(BlockItemTemplate::block), (App)Codec.STRING.optionalFieldOf("class", (Object)"").forGetter(BlockItemTemplate::clazz)).apply((Applicative)instance, BlockItemTemplate::new));
    }

    @Override
    public KItemTemplate.Type<?> type() {
        return KItemTemplates.BLOCK.getOrCreate();
    }

    @Override
    public void resolve(ResourceLocation key, OneTimeLoader.Context context) {
        if (this.clazz.isEmpty()) {
            this.constructor = (block, properties) -> {
                if (block instanceof DoorBlock || block instanceof DoublePlantBlock) {
                    return new DoubleHighBlockItem(block, properties);
                }
                if (block instanceof BedBlock) {
                    return new BedItem(block, properties);
                }
                if (block instanceof ScaffoldingBlock) {
                    return new ScaffoldingBlockItem(block, properties);
                }
                return new BlockItem(block, properties);
            };
            return;
        }
        try {
            Class<?> clazz = Class.forName(this.clazz);
            this.constructor = (block, properties) -> {
                try {
                    return (Item)clazz.getConstructor(Block.class, Item.Properties.class).newInstance(block, properties);
                }
                catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            };
        }
        catch (Throwable e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public Item createItem(ResourceLocation id, Item.Properties properties, JsonObject json) {
        Block block = (Block)BuiltInRegistries.f_256975_.m_7745_(this.block.orElse(id));
        Preconditions.checkState((block != Blocks.f_50016_ ? 1 : 0) != 0, (String)"Block %s not found", this.block);
        return this.constructor.apply(block, properties);
    }

    public Optional<ResourceLocation> block() {
        return this.block;
    }

    public String clazz() {
        return this.clazz;
    }

    public String toString() {
        return "BlockItemTemplate[properties=" + this.properties + ", block=" + this.block + "]";
    }
}

