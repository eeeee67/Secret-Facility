/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  com.simibubi.create.compat.jei.category.animations.AnimatedKinetics
 *  com.simibubi.create.foundation.gui.AllGuiTextures
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.core.Direction$Axis
 */
package com.mrh0.createaddition.compat.jei;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.mrh0.createaddition.index.CABlocks;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import com.simibubi.create.foundation.gui.AllGuiTextures;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Direction;

public class AnimatedRollingMill
extends AnimatedKinetics {
    boolean shadow = true;

    public AnimatedRollingMill(boolean shadow) {
        this.shadow = shadow;
    }

    public AnimatedRollingMill() {
    }

    public void draw(GuiGraphics gg, int xOffset, int yOffset) {
        PoseStack matrixStack = gg.m_280168_();
        matrixStack.m_85836_();
        matrixStack.m_252880_((float)xOffset, (float)yOffset, 0.0f);
        if (this.shadow) {
            AllGuiTextures.JEI_SHADOW.render(gg, -16, 13);
        }
        matrixStack.m_252880_(-2.0f, 18.0f, 0.0f);
        matrixStack.m_252781_(Axis.f_252529_.m_252977_(-22.5f));
        matrixStack.m_252781_(Axis.f_252436_.m_252977_(22.5f));
        int scale = 22;
        this.blockElement(this.shaft(Direction.Axis.Z)).rotateBlock(0.0, 0.0, (double)(-AnimatedRollingMill.getCurrentAngle())).scale((double)scale).render(gg);
        this.blockElement(this.shaft(Direction.Axis.Z)).atLocal(0.0, -0.25, 0.0).rotateBlock(0.0, 0.0, (double)AnimatedRollingMill.getCurrentAngle()).scale((double)scale).render(gg);
        this.blockElement(CABlocks.ROLLING_MILL.getDefaultState()).rotateBlock(0.0, 0.0, 0.0).scale((double)scale).render(gg);
        matrixStack.m_85849_();
    }
}

