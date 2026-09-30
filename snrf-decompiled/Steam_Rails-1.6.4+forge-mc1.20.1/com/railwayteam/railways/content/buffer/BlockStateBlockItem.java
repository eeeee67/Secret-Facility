/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.tterrag.registrate.util.nullness.NonNullBiFunction
 *  com.tterrag.registrate.util.nullness.NonNullFunction
 *  com.tterrag.registrate.util.nullness.NonNullSupplier
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.buffer;

import com.tterrag.registrate.util.nullness.NonNullBiFunction;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import java.util.Map;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BlockStateBlockItem<T extends Comparable<T>>
extends BlockItem {
    protected final Property<T> property;
    protected final T value;
    protected final boolean primary;

    protected BlockStateBlockItem(Block block, Item.Properties properties, Property<T> property, T value, boolean primary) {
        super(block, properties);
        this.property = property;
        this.value = value;
        this.primary = primary;
    }

    public static <T extends Comparable<T>> NonNullBiFunction<Block, Item.Properties, BlockStateBlockItem<T>> create(Property<T> property, T value, boolean primary) {
        return (b, p) -> new BlockStateBlockItem<Comparable>((Block)b, (Item.Properties)p, (Property<Comparable>)property, value, primary);
    }

    public static <T extends Comparable<T>> NonNullFunction<Item.Properties, BlockStateBlockItem<T>> create(NonNullSupplier<Block> blockSupplier, Property<T> property, T value, boolean primary) {
        return p -> new BlockStateBlockItem<Comparable>((Block)blockSupplier.get(), (Item.Properties)p, (Property<Comparable>)property, value, primary);
    }

    @NotNull
    public String m_5524_() {
        return this.m_41467_();
    }

    @Nullable
    protected BlockState m_5965_(@NotNull BlockPlaceContext context) {
        BlockState blockState = this.m_40614_().m_5573_(context);
        if (blockState != null) {
            blockState = (BlockState)blockState.m_61124_(this.property, this.value);
        }
        return blockState != null && this.m_40610_(context, blockState) ? blockState : null;
    }

    public void m_6192_(@NotNull Map<Block, Item> blockToItemMap, @NotNull Item item) {
        if (this.primary) {
            super.m_6192_(blockToItemMap, item);
        }
    }
}

