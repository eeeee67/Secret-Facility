/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.util.FormattedCharSequence
 */
package com.lowdragmc.shimmer.client;

import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;

public class Drawer {
    private final GuiGraphics guiGraphics;
    private int anchorX;
    private int anchorY;
    private int currentX;
    private int currentY;
    private int color = Integer.MAX_VALUE;
    private Font font;
    private int lineHeight;
    private boolean useShadow;
    private int lastLineWidth;
    private int blankLineCount;
    private int contentLineCount;
    private static final int ORTH_LINE_HEIGHT = 1;

    public Drawer(GuiGraphics guiGraphics) {
        this.font = Minecraft.m_91087_().f_91062_;
        Objects.requireNonNull(this.font);
        this.lineHeight = 9 + 2;
        this.useShadow = true;
        this.lastLineWidth = -1;
        this.blankLineCount = 0;
        this.contentLineCount = 0;
        this.guiGraphics = guiGraphics;
    }

    public Drawer anchor(int x, int y) {
        this.anchorX = x;
        this.anchorY = y;
        return this;
    }

    public Drawer lineHeight(int lineHeight) {
        this.lineHeight = lineHeight;
        return this;
    }

    public Drawer lineSpan(int lineSpan) {
        Objects.requireNonNull(this.font);
        this.lineHeight = 9 + this.lineHeight;
        return this;
    }

    public Drawer newLine() {
        if (this.currentX != this.anchorX) {
            ++this.blankLineCount;
            this.lastLineWidth = this.currentY - this.anchorX;
        } else {
            ++this.contentLineCount;
        }
        this.currentX = this.anchorX;
        this.currentY += this.lineHeight;
        return this;
    }

    public Drawer color(int color) {
        this.color = color;
        return this;
    }

    public Drawer resetPos() {
        this.currentX = this.anchorX;
        this.currentY = this.anchorY;
        return this;
    }

    public Drawer setFont(Font font) {
        this.font = font;
        return this;
    }

    public Drawer defaultFont() {
        this.font = Minecraft.m_91087_().f_91062_;
        return this;
    }

    public Drawer enableShadow() {
        this.useShadow = true;
        return this;
    }

    public Drawer disableShadow() {
        this.useShadow = false;
        return this;
    }

    public Drawer append(String str) {
        this.guiGraphics.m_280056_(this.font, str, this.currentX, this.currentY, this.color, this.useShadow);
        this.currentX += this.font.m_92895_(str);
        return this;
    }

    public Drawer append(Component str) {
        this.guiGraphics.m_280614_(this.font, str, this.currentX, this.currentY, this.color, this.useShadow);
        this.currentX += this.font.m_92852_((FormattedText)str);
        return this;
    }

    public Drawer append(FormattedCharSequence str) {
        this.guiGraphics.m_280649_(this.font, str, this.currentX, this.currentY, this.color, this.useShadow);
        this.currentX += this.font.m_92724_(str);
        return this;
    }

    public Drawer appendLine(String str) {
        this.nextLineIfNecessary();
        this.guiGraphics.m_280056_(this.font, str, this.currentX, this.currentY, this.color, this.useShadow);
        this.currentX += this.font.m_92895_(str);
        return this;
    }

    public Drawer appendLine(Component str) {
        this.nextLineIfNecessary();
        this.guiGraphics.m_280614_(this.font, str, this.currentX, this.currentY, this.color, this.useShadow);
        this.currentX += this.font.m_92852_((FormattedText)str);
        return this;
    }

    public Drawer appendLine(FormattedCharSequence str) {
        this.nextLineIfNecessary();
        this.guiGraphics.m_280649_(this.font, str, this.currentX, this.currentY, this.color, this.useShadow);
        this.currentX += this.font.m_92724_(str);
        return this;
    }

    private void nextLineIfNecessary() {
        if (this.currentX != this.anchorX) {
            this.newLine();
        }
    }

    public Drawer horizontalLine(int fromOffset, int length) {
        this.guiGraphics.m_280656_(this.currentX + fromOffset, this.currentX + fromOffset + length, this.currentY, this.color);
        ++this.currentY;
        return this;
    }

    public Drawer horizontalLineForLast() {
        if (this.lastLineWidth > 0) {
            this.horizontalLine(0, this.lastLineWidth);
        }
        return this;
    }

    public Drawer moveY(int offset) {
        this.currentX += offset;
        return this;
    }

    public Drawer flush() {
        this.guiGraphics.m_280262_();
        return this;
    }
}

