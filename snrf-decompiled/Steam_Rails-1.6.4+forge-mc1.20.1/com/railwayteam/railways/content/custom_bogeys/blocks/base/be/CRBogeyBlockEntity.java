/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.equipment.goggles.IHaveGoggleInformation
 *  com.simibubi.create.content.trains.bogey.AbstractBogeyBlockEntity
 *  com.simibubi.create.content.trains.bogey.BogeyStyle
 *  com.simibubi.create.foundation.utility.Components
 *  com.simibubi.create.foundation.utility.Lang
 *  net.minecraft.ChatFormatting
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.railwayteam.railways.content.custom_bogeys.blocks.base.be;

import com.railwayteam.railways.content.custom_bogeys.blocks.base.CRBogeyBlock;
import com.railwayteam.railways.registry.CRBogeyStyles;
import com.simibubi.create.content.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.content.trains.bogey.AbstractBogeyBlockEntity;
import com.simibubi.create.content.trains.bogey.BogeyStyle;
import com.simibubi.create.foundation.utility.Components;
import com.simibubi.create.foundation.utility.Lang;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class CRBogeyBlockEntity
extends AbstractBogeyBlockEntity
implements IHaveGoggleInformation {
    public CRBogeyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public BogeyStyle getDefaultStyle() {
        Block block = this.m_58900_().m_60734_();
        if (block instanceof CRBogeyBlock) {
            CRBogeyBlock bogeyBlock = (CRBogeyBlock)block;
            return bogeyBlock.getDefaultStyle();
        }
        return CRBogeyStyles.SINGLEAXLE;
    }

    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        Lang.builder().add(Components.empty().m_7220_(this.getStyle().displayName).m_130940_(ChatFormatting.GOLD)).forGoggles(tooltip);
        return true;
    }
}

