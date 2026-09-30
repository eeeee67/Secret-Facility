/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.github.talrey.createdeco.items;

import com.github.talrey.createdeco.BlockRegistry;
import com.github.talrey.createdeco.blocks.CoinStackBlock;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;

public class CoinStackItem
extends Item {
    public final String material;

    public CoinStackItem(Item.Properties props) {
        this(props, "iron");
    }

    public CoinStackItem(Item.Properties props, String material) {
        super(props);
        this.material = material;
    }

    protected boolean placeBlock(UseOnContext ctx) {
        BlockPlaceContext bictx = new BlockPlaceContext(ctx);
        BlockState target = ctx.m_43725_().m_8055_(ctx.m_8083_());
        if (target.m_60734_() instanceof CoinStackBlock && this.material.equals(((CoinStackBlock)target.m_60734_()).material) && (Integer)target.m_61143_((Property)BlockStateProperties.f_61417_) < 8) {
            int height = (Integer)target.m_61143_((Property)BlockStateProperties.f_61417_);
            if (!ctx.m_43725_().m_5776_()) {
                ctx.m_43725_().m_46597_(ctx.m_8083_(), (BlockState)((BlockState)BlockRegistry.COIN_BLOCKS.get(this.material).getDefaultState().m_61124_((Property)BlockStateProperties.f_61417_, (Comparable)Integer.valueOf(height + 1))).m_61124_((Property)BlockStateProperties.f_61362_, (Comparable)Boolean.valueOf(ctx.m_43725_().m_46801_(ctx.m_8083_()) && height + 1 != 8)));
            }
            return true;
        }
        if (target.m_60629_(bictx)) {
            if (!ctx.m_43725_().m_5776_()) {
                ctx.m_43725_().m_46597_(ctx.m_8083_(), BlockRegistry.COIN_BLOCKS.get(this.material).getDefaultState());
            }
            return true;
        }
        target = ctx.m_43725_().m_8055_(ctx.m_8083_().m_121955_(ctx.m_43719_().m_122436_()));
        if (target.m_60629_(bictx)) {
            if (!ctx.m_43725_().m_5776_()) {
                ctx.m_43725_().m_46597_(ctx.m_8083_().m_121955_(ctx.m_43719_().m_122436_()), BlockRegistry.COIN_BLOCKS.get(this.material).getDefaultState());
            }
            return true;
        }
        return false;
    }

    public InteractionResult m_6225_(UseOnContext ctx) {
        if (this.placeBlock(ctx)) {
            ctx.m_43722_().m_41774_(1);
            ctx.m_43725_().m_5594_(null, ctx.m_8083_(), SoundEvents.f_11745_, SoundSource.BLOCKS, 1.0f, 1.0f);
            return InteractionResult.SUCCESS;
        }
        return super.m_6225_(ctx);
    }
}

