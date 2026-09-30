/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.graph.EdgePointType
 *  com.simibubi.create.content.trains.track.TrackBlockOutline$BezierPointSelection
 *  com.simibubi.create.content.trains.track.TrackTargetingBlockItem
 *  com.tterrag.registrate.util.nullness.NonNullBiFunction
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Block
 */
package com.railwayteam.railways.content.switches;

import com.simibubi.create.content.trains.graph.EdgePointType;
import com.simibubi.create.content.trains.track.TrackBlockOutline;
import com.simibubi.create.content.trains.track.TrackTargetingBlockItem;
import com.tterrag.registrate.util.nullness.NonNullBiFunction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

public class TrackSwitchBlockItem
extends TrackTargetingBlockItem {
    public static <T extends Block> NonNullBiFunction<? super T, Item.Properties, TrackTargetingBlockItem> ofType(EdgePointType<?> type) {
        return (b, p) -> new TrackSwitchBlockItem((Block)b, (Item.Properties)p, type);
    }

    public TrackSwitchBlockItem(Block block, Item.Properties properties, EdgePointType<?> type) {
        super(block, properties, type);
    }

    public boolean useOnCurve(TrackBlockOutline.BezierPointSelection selection, ItemStack stack) {
        return false;
    }
}

