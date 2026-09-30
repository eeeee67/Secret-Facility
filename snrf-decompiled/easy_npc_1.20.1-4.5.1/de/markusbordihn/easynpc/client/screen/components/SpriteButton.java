/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.Mth
 */
package de.markusbordihn.easynpc.client.screen.components;

import de.markusbordihn.easynpc.Constants;
import de.markusbordihn.easynpc.client.screen.components.CustomButton;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class SpriteButton
extends CustomButton {
    public static final int DEFAULT_HEIGHT = 16;
    public static final ResourceLocation DEFAULT_SPRITE = Constants.TEXTURE_CONFIGURATION;
    private final ResourceLocation sprite;
    private final int spriteX;
    private final int spriteY;
    private final int spriteOffsetX;
    private final int spriteOffsetY;
    private final int spriteWidth;
    private final int spriteHeight;
    private boolean renderBackground = true;

    public SpriteButton(int left, int top, int width, ResourceLocation sprite, int spriteOffsetX, int spriteOffsetY, Button.OnPress onPress) {
        this(left, top, width, sprite, 0, 0, spriteOffsetX, spriteOffsetY, 16, 16, onPress);
    }

    public SpriteButton(int left, int top, int width, int spriteX, int spriteY, int spriteOffsetX, int spriteOffsetY, int spriteWidth, int spriteHeight, Button.OnPress onPress) {
        this(left, top, width, 16, DEFAULT_SPRITE, spriteX, spriteY, spriteOffsetX, spriteOffsetY, spriteWidth, spriteHeight, onPress);
    }

    public SpriteButton(int left, int top, int width, ResourceLocation sprite, int spriteX, int spriteY, int spriteOffsetX, int spriteOffsetY, int spriteWidth, int spriteHeight, Button.OnPress onPress) {
        this(left, top, width, 16, sprite, spriteX, spriteY, spriteOffsetX, spriteOffsetY, spriteWidth, spriteHeight, onPress);
    }

    public SpriteButton(int left, int top, int width, int height, ResourceLocation sprite, int spriteX, int spriteY, int spriteOffsetX, int spriteOffsetY, int spriteWidth, int spriteHeight, Button.OnPress onPress) {
        this(left, top, width, height, (Component)Component.m_237113_((String)""), sprite, spriteX, spriteY, spriteOffsetX, spriteOffsetY, spriteWidth, spriteHeight, onPress);
    }

    public SpriteButton(int left, int top, int width, int height, int spriteX, int spriteY, int spriteOffsetX, int spriteOffsetY, int spriteWidth, int spriteHeight, Button.OnPress onPress) {
        this(left, top, width, height, (Component)Component.m_237113_((String)""), DEFAULT_SPRITE, spriteX, spriteY, spriteOffsetX, spriteOffsetY, spriteWidth, spriteHeight, onPress);
    }

    public SpriteButton(int left, int top, int width, int height, ResourceLocation sprite, int spriteOffsetX, int spriteOffsetY, int spriteWidth, int spriteHeight, Button.OnPress onPress) {
        this(left, top, width, height, "", sprite, 0, 0, spriteOffsetX, spriteOffsetY, spriteWidth, spriteHeight, onPress);
    }

    public SpriteButton(int left, int top, int width, int height, String label, int spriteX, int spriteY, int spriteOffsetX, int spriteOffsetY, int spriteWidth, int spriteHeight, Button.OnPress onPress) {
        this(left, top, width, height, (Component)(label != null && !label.isBlank() && Character.isLowerCase(label.codePointAt(0)) ? Component.m_237115_((String)("text.easy_npc.config." + label)) : Component.m_237113_((String)(label != null ? label : ""))), DEFAULT_SPRITE, spriteX, spriteY, spriteOffsetX, spriteOffsetY, spriteWidth, spriteHeight, onPress);
    }

    public SpriteButton(int left, int top, int width, int height, String label, ResourceLocation sprite, int spriteX, int spriteY, int spriteOffsetX, int spriteOffsetY, int spriteWidth, int spriteHeight, Button.OnPress onPress) {
        this(left, top, width, height, (Component)(label != null && !label.isBlank() && Character.isLowerCase(label.codePointAt(0)) ? Component.m_237115_((String)("text.easy_npc.config." + label)) : Component.m_237113_((String)(label != null ? label : ""))), sprite, spriteX, spriteY, spriteOffsetX, spriteOffsetY, spriteWidth, spriteHeight, onPress);
    }

    public SpriteButton(int left, int top, int width, int height, Component text, ResourceLocation sprite, int spriteX, int spriteY, int spriteOffsetX, int spriteOffsetY, int spriteWidth, int spriteHeight, Button.OnPress onPress) {
        super(left, top, width, height, (Component)(text != null ? text : Component.m_237113_((String)"")), onPress);
        this.sprite = sprite;
        this.spriteX = spriteX;
        this.spriteY = spriteY;
        this.spriteOffsetX = spriteOffsetX;
        this.spriteOffsetY = spriteOffsetY;
        this.spriteWidth = spriteWidth;
        this.spriteHeight = spriteHeight;
    }

    public void setRenderBackground(boolean renderBackground) {
        this.renderBackground = renderBackground;
    }

    @Override
    public void renderButtonText(GuiGraphics guiGraphics, Font font, Component component, int x, int y) {
        if (component != null && !component.getString().isEmpty()) {
            int fgColor = this.f_93623_ ? 0xFFFFFF : 0xA0A0A0;
            guiGraphics.m_280653_(font, component, this.m_252754_() + (this.f_93618_ + this.spriteWidth) / 2, this.m_252907_() + (this.f_93619_ - 8) / 2, fgColor | Mth.m_14167_((float)(this.f_93625_ * 255.0f)) << 24);
        }
    }

    @Override
    public void renderButton(GuiGraphics guiGraphics, int left, int top, float partialTicks) {
        if (this.renderBackground) {
            super.renderButton(guiGraphics, left, top, partialTicks);
        }
        guiGraphics.m_280218_(this.sprite, this.m_252754_() + this.spriteX, this.m_252907_() + this.spriteY, this.spriteOffsetX, this.m_142518_() ? this.spriteOffsetY : this.spriteOffsetY + this.spriteHeight, this.spriteWidth, this.spriteHeight);
    }
}

