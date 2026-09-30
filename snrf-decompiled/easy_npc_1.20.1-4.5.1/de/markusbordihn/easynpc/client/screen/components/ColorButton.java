/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.world.item.DyeColor
 */
package de.markusbordihn.easynpc.client.screen.components;

import de.markusbordihn.easynpc.client.screen.components.CustomButton;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.world.item.DyeColor;

public class ColorButton
extends CustomButton {
    public static final int DEFAULT_WIDTH = 18;
    public static final int DEFAULT_HEIGHT = 18;
    DyeColor color = DyeColor.WHITE;

    public ColorButton(int x, int y, Button.OnPress onPress) {
        this(x, y, 18, 18, onPress);
    }

    public ColorButton(int x, int y, int width, int height, Button.OnPress onPress) {
        super(x, y, width, height, onPress);
    }

    public void m_5716_(double x, double y) {
        int colorIndex = this.color.m_41060_() + 1;
        if (colorIndex >= DyeColor.values().length) {
            colorIndex = 0;
        }
        this.color = DyeColor.m_41053_((int)colorIndex);
        super.m_5716_(x, y);
    }

    @Override
    public void renderButton(GuiGraphics guiGraphics, int left, int top, float partialTicks) {
        super.renderButton(guiGraphics, left, top, partialTicks);
        int textColor = this.getColorValue();
        if (textColor >= 0) {
            guiGraphics.m_280509_(this.m_252754_() + 2, this.m_252907_() + 2, this.m_252754_() + this.m_5711_() - 2, this.m_252907_() + this.m_93694_() - 2, 0xFF000000 | textColor);
        }
    }

    public DyeColor getColor() {
        return this.color;
    }

    public void setColor(DyeColor color) {
        this.color = color;
    }

    public int getColorValue() {
        return this.color.m_41071_();
    }
}

