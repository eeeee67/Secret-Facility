/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package team.creative.creativecore.common.gui.controls.simple;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import team.creative.creativecore.client.render.GuiRenderHelper;
import team.creative.creativecore.common.gui.GuiChildControl;
import team.creative.creativecore.common.gui.controls.simple.GuiColorPicker;
import team.creative.creativecore.common.gui.controls.simple.GuiSteppedSlider;
import team.creative.creativecore.common.util.math.geo.Rect;
import team.creative.creativecore.common.util.mc.ColorUtils;
import team.creative.creativecore.common.util.type.Color;

public class GuiColoredSteppedSlider
extends GuiSteppedSlider {
    public GuiColorPicker picker;
    public ColorUtils.ColorPart part;

    public GuiColoredSteppedSlider(String name, GuiColorPicker picker, ColorUtils.ColorPart part) {
        super(name, part.get(picker.color), 0, 255);
        this.picker = picker;
        this.part = part;
    }

    @Override
    public void setValue(double value) {
        super.setValue((int)value);
        if (this.part != null) {
            this.part.set(this.picker.color, this.getIntValue());
            this.picker.onColorChanged();
        }
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    protected void renderContent(GuiGraphics graphics, GuiChildControl control, Rect rect, int mouseX, int mouseY) {
        PoseStack pose = graphics.m_280168_();
        if (this.part == ColorUtils.ColorPart.ALPHA) {
            Color startColor = new Color(this.picker.color);
            startColor.setAlpha(0);
            Color endColor = new Color(this.picker.color);
            endColor.setAlpha(255);
            GuiRenderHelper.horizontalGradientRect(pose, 0, 0, (int)rect.getWidth(), (int)rect.getHeight(), startColor.toInt(), endColor.toInt());
        } else {
            GuiRenderHelper.horizontalGradientMaskRect(pose, 0, 0, (int)rect.getWidth(), (int)rect.getHeight(), this.picker.color.toInt(), this.part.code);
        }
        super.renderContent(graphics, control, rect, mouseX, mouseY);
    }
}

