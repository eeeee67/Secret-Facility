/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.network.chat.Component
 *  net.minecraft.util.Mth
 */
package de.markusbordihn.easynpc.client.screen.components;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

public class CustomButton
extends Button {
    public CustomButton(int left, int top, int width, int height, Button.OnPress onPress) {
        this(left, top, width, height, null, onPress);
    }

    public CustomButton(int left, int top, int width, int height, Component text, Button.OnPress onPress) {
        super(left, top, width, height, (Component)(text != null ? text : Component.m_237113_((String)"")), onPress, Button.f_252438_);
    }

    public boolean m_274382_() {
        return this.f_93622_;
    }

    public void renderButtonText(GuiGraphics guiGraphics, Font font, Component component, int x, int y) {
        if (component != null && !component.getString().isEmpty()) {
            int fgColor = this.f_93623_ ? 0xFFFFFF : 0xA0A0A0;
            guiGraphics.m_280653_(font, component, this.m_252754_() + this.f_93618_ / 2, this.m_252907_() + (this.f_93619_ - 8) / 2, fgColor | Mth.m_14167_((float)(this.f_93625_ * 255.0f)) << 24);
        }
    }

    public void m_87963_(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderButton(guiGraphics, mouseX, mouseY, partialTicks);
    }

    public void renderButton(GuiGraphics guiGraphics, int left, int top, float partialTicks) {
        Minecraft minecraft = Minecraft.m_91087_();
        Font font = minecraft.f_91062_;
        int i = this.getYImage(this.m_198029_());
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        guiGraphics.m_280218_(f_93617_, this.m_252754_(), this.m_252907_(), 0, 46 + i * 20, this.f_93618_ / 2, this.f_93619_ - 4);
        guiGraphics.m_280218_(f_93617_, this.m_252754_() + this.f_93618_ / 2, this.m_252907_(), 200 - this.f_93618_ / 2, 46 + i * 20, this.f_93618_ / 2, this.f_93619_ - 4);
        guiGraphics.m_280218_(f_93617_, this.m_252754_(), this.m_252907_() + this.f_93619_ - 4, 0, 46 + i * 20 + 20 - 4, this.f_93618_ / 2, 4);
        guiGraphics.m_280218_(f_93617_, this.m_252754_() + this.f_93618_ / 2, this.m_252907_() + this.f_93619_ - 4, 200 - this.f_93618_ / 2, 46 + i * 20 + 20 - 4, this.f_93618_ / 2, 4);
        this.renderButtonText(guiGraphics, font, this.m_6035_(), this.m_252754_(), this.m_252907_());
    }

    protected int getYImage(boolean isHoverOrFocused) {
        if (!this.f_93623_) {
            return 0;
        }
        if (isHoverOrFocused) {
            return 2;
        }
        return 1;
    }
}

