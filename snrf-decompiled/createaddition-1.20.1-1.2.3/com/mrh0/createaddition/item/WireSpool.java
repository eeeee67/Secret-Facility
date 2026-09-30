/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BlockEntity
 */
package com.mrh0.createaddition.item;

import com.mrh0.createaddition.energy.IWireNode;
import com.mrh0.createaddition.energy.WireConnectResult;
import com.mrh0.createaddition.energy.WireType;
import com.mrh0.createaddition.index.CAItems;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

public class WireSpool
extends Item {
    public WireSpool(Item.Properties props) {
        super(props);
    }

    public InteractionResult m_6225_(UseOnContext c) {
        CompoundTag nbt = c.m_43722_().m_41783_();
        if (nbt == null) {
            nbt = new CompoundTag();
        }
        BlockPos clickedPos = c.m_8083_();
        BlockEntity te = c.m_43725_().m_7702_(clickedPos);
        if (te == null) {
            return InteractionResult.PASS;
        }
        if (!(te instanceof IWireNode)) {
            return InteractionResult.PASS;
        }
        IWireNode node = (IWireNode)te;
        Item heldItem = c.m_43722_().m_41720_();
        if (WireSpool.hasPos(nbt)) {
            WireType connectionType = IWireNode.getTypeOfConnection(c.m_43725_(), clickedPos, WireSpool.getPos(nbt));
            WireConnectResult result = WireSpool.isRemover(heldItem) ? IWireNode.disconnect(c.m_43725_(), clickedPos, WireSpool.getPos(nbt)) : IWireNode.connect(c.m_43725_(), WireSpool.getPos(nbt), WireSpool.getNode(nbt), clickedPos, node.getAvailableNode(c.m_43720_()), WireType.of(c.m_43722_().m_41720_()));
            if (result.isLinked()) {
                c.m_43725_().m_7785_((double)clickedPos.m_123341_(), (double)clickedPos.m_123342_(), (double)clickedPos.m_123343_(), (SoundEvent)SoundEvents.f_12218_.get(), SoundSource.BLOCKS, 0.7f, 1.0f, false);
            } else if (result.isConnect()) {
                c.m_43725_().m_7785_((double)clickedPos.m_123341_(), (double)clickedPos.m_123342_(), (double)clickedPos.m_123343_(), SoundEvents.f_11714_, SoundSource.BLOCKS, 1.0f, 1.0f, false);
            } else if (result == WireConnectResult.REMOVED) {
                c.m_43725_().m_7785_((double)clickedPos.m_123341_(), (double)clickedPos.m_123342_(), (double)clickedPos.m_123343_(), (SoundEvent)SoundEvents.f_12218_.get(), SoundSource.BLOCKS, 0.7f, 0.5f, false);
            } else {
                c.m_43725_().m_7785_((double)clickedPos.m_123341_(), (double)clickedPos.m_123342_(), (double)clickedPos.m_123343_(), (SoundEvent)SoundEvents.f_12169_.get(), SoundSource.BLOCKS, 0.7f, 1.0f, false);
            }
            te.m_6596_();
            if (c.m_43723_() != null && !c.m_43723_().m_7500_()) {
                if (result == WireConnectResult.REMOVED) {
                    boolean shouldDrop;
                    c.m_43722_().m_41774_(1);
                    ItemStack stack = connectionType.getSourceDrop();
                    boolean bl = shouldDrop = !c.m_43723_().m_36356_(stack);
                    if (shouldDrop) {
                        c.m_43723_().m_36176_(stack, false);
                    }
                } else if (result.isLinked()) {
                    boolean shouldDrop;
                    c.m_43722_().m_41774_(1);
                    ItemStack stack = new ItemStack((ItemLike)CAItems.SPOOL.get(), 1);
                    boolean bl = shouldDrop = !c.m_43723_().m_36356_(stack);
                    if (shouldDrop) {
                        c.m_43723_().m_36176_(stack, false);
                    }
                }
            }
            c.m_43722_().m_41751_(null);
            c.m_43723_().m_5661_(result.getMessage(), true);
        } else {
            if (c.m_43723_() == null) {
                return InteractionResult.PASS;
            }
            if (WireSpool.isRemover(heldItem) && !node.hasAnyConnection()) {
                c.m_43723_().m_5661_(WireConnectResult.NO_CONNECTION.getMessage(), true);
                c.m_43725_().m_7785_((double)clickedPos.m_123341_(), (double)clickedPos.m_123342_(), (double)clickedPos.m_123343_(), (SoundEvent)SoundEvents.f_12169_.get(), SoundSource.BLOCKS, 0.7f, 1.0f, false);
                return InteractionResult.CONSUME;
            }
            int index = node.getAvailableNode(c.m_43720_());
            if (index < 0) {
                return InteractionResult.PASS;
            }
            if (!WireSpool.isRemover(heldItem)) {
                c.m_43723_().m_5661_(WireConnectResult.getConnect(node.isNodeInput(index), node.isNodeOutput(index)).getMessage(), true);
            }
            c.m_43722_().m_41751_(null);
            c.m_43722_().m_41751_(WireSpool.setContent(nbt, node.getPos(), index));
        }
        return InteractionResult.CONSUME;
    }

    public static boolean hasPos(CompoundTag nbt) {
        if (nbt == null) {
            return false;
        }
        return nbt.m_128441_("x") && nbt.m_128441_("y") && nbt.m_128441_("z") && nbt.m_128441_("node");
    }

    public static BlockPos getPos(CompoundTag nbt) {
        if (nbt == null) {
            return null;
        }
        return new BlockPos(nbt.m_128451_("x"), nbt.m_128451_("y"), nbt.m_128451_("z"));
    }

    public static int getNode(CompoundTag nbt) {
        if (nbt == null) {
            return -1;
        }
        return nbt.m_128451_("node");
    }

    public static CompoundTag setContent(CompoundTag nbt, BlockPos pos, int node) {
        if (nbt == null) {
            return new CompoundTag();
        }
        nbt.m_128405_("x", pos.m_123341_());
        nbt.m_128405_("y", pos.m_123342_());
        nbt.m_128405_("z", pos.m_123343_());
        nbt.m_128405_("node", node);
        return nbt;
    }

    public void m_7373_(ItemStack stack, Level worldIn, List<Component> tooltip, TooltipFlag flagIn) {
        CompoundTag nbt = stack.m_41783_();
        super.m_7373_(stack, worldIn, tooltip, flagIn);
        if (WireSpool.hasPos(nbt)) {
            tooltip.add((Component)Component.m_237115_((String)"item.createaddition.spool.nbt"));
        }
    }

    public static boolean isRemover(Item item) {
        return item == CAItems.SPOOL.get();
    }
}

