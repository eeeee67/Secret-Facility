/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.redstone.displayLink.DisplayLinkContext
 *  com.simibubi.create.content.redstone.displayLink.source.DisplaySource
 *  com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.world.level.block.entity.BlockEntity
 */
package com.mrh0.createaddition.blocks.digital_adapter;

import com.mrh0.createaddition.blocks.digital_adapter.DigitalAdapterBlockEntity;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.DisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;
import java.util.List;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.entity.BlockEntity;

public class DigitalAdapterDisplaySource
extends DisplaySource {
    public List<MutableComponent> provideText(DisplayLinkContext context, DisplayTargetStats stats) {
        if (context.getSourceBlockEntity() == null) {
            return List.of();
        }
        BlockEntity blockEntity = context.getSourceBlockEntity();
        if (blockEntity instanceof DigitalAdapterBlockEntity) {
            DigitalAdapterBlockEntity date = (DigitalAdapterBlockEntity)blockEntity;
            return date.textLines;
        }
        return List.of();
    }
}

