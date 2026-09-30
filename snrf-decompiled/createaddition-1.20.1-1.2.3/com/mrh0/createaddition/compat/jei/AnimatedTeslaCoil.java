/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.simibubi.create.compat.jei.category.animations.AnimatedKinetics
 *  com.simibubi.create.foundation.gui.AllGuiTextures
 *  com.simibubi.create.foundation.gui.element.GuiGameElement
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.mrh0.createaddition.compat.jei;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mrh0.createaddition.blocks.tesla_coil.TeslaCoilBlock;
import com.mrh0.createaddition.index.CABlocks;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import com.simibubi.create.foundation.gui.AllGuiTextures;
import com.simibubi.create.foundation.gui.element.GuiGameElement;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class AnimatedTeslaCoil
extends AnimatedKinetics {
    public void draw(GuiGraphics gg, int xOffset, int yOffset) {
        PoseStack matrixStack = gg.m_280168_();
        matrixStack.m_85836_();
        matrixStack.m_252880_((float)xOffset, (float)yOffset, 0.0f);
        AllGuiTextures.JEI_SHADOW.render(gg, -16, 13);
        matrixStack.m_252880_(-2.0f, 18.0f, 0.0f);
        int scale = 22;
        GuiGameElement.of((BlockState)((BlockState)((BlockState)CABlocks.TESLA_COIL.getDefaultState().m_61124_((Property)TeslaCoilBlock.FACING, (Comparable)Direction.DOWN)).m_61124_((Property)TeslaCoilBlock.POWERED, (Comparable)Boolean.valueOf(true)))).rotateBlock(22.5, 22.5, 0.0).scale((double)scale).render(gg);
        matrixStack.m_85849_();
    }
}

