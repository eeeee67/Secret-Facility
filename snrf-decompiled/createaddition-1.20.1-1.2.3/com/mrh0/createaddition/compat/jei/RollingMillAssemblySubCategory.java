/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.simibubi.create.compat.jei.category.sequencedAssembly.SequencedAssemblySubCategory
 *  com.simibubi.create.content.processing.sequenced.SequencedRecipe
 *  net.minecraft.client.gui.GuiGraphics
 */
package com.mrh0.createaddition.compat.jei;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mrh0.createaddition.compat.jei.AnimatedRollingMill;
import com.simibubi.create.compat.jei.category.sequencedAssembly.SequencedAssemblySubCategory;
import com.simibubi.create.content.processing.sequenced.SequencedRecipe;
import net.minecraft.client.gui.GuiGraphics;

public class RollingMillAssemblySubCategory
extends SequencedAssemblySubCategory {
    AnimatedRollingMill mill = new AnimatedRollingMill(false);

    public RollingMillAssemblySubCategory() {
        super(20);
    }

    public void draw(SequencedRecipe<?> sequencedRecipe, GuiGraphics gg, double mouseX, double mouseY, int index) {
        PoseStack ms = gg.m_280168_();
        ms.m_85836_();
        ms.m_252880_(0.0f, 51.5f, 0.0f);
        ms.m_85841_(0.6f, 0.6f, 0.6f);
        this.mill.draw(gg, this.getWidth() / 2, 30);
        ms.m_85849_();
    }
}

