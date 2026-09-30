/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.network.chat.Component
 *  net.minecraft.util.FormattedCharSequence
 */
package de.markusbordihn.easynpc.client.screen.components;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

public class Text {
    private Text() {
    }

    public static void drawString(GuiGraphics guiGraphics, Font font, String text, int x, int y) {
        guiGraphics.m_280614_(font, (Component)Component.m_237113_((String)text), x, y, 0x404040, false);
    }

    public static void drawString(GuiGraphics guiGraphics, Font font, String text, int x, int y, int color) {
        guiGraphics.m_280614_(font, (Component)Component.m_237113_((String)text), x, y, color, false);
    }

    public static void drawString(GuiGraphics guiGraphics, Font font, Component component, int x, int y) {
        guiGraphics.m_280614_(font, component, x, y, 0x404040, false);
    }

    public static void drawString(GuiGraphics guiGraphics, Font font, Component component, int x, int y, int color) {
        guiGraphics.m_280614_(font, component, x, y, color, false);
    }

    public static void drawStringShadow(GuiGraphics guiGraphics, Font font, String text, int x, int y, int color) {
        guiGraphics.m_280614_(font, (Component)Component.m_237113_((String)text), x, y, color, false);
    }

    public static void drawStringShadow(GuiGraphics guiGraphics, Font font, Component component, int x, int y) {
        guiGraphics.m_280614_(font, component, x, y, 0x404040, false);
    }

    public static void drawStringShadow(GuiGraphics guiGraphics, Font font, Component component, int x, int y, int color) {
        guiGraphics.m_280614_(font, component, x, y, color, true);
    }

    public static void drawString(GuiGraphics guiGraphics, Font font, FormattedCharSequence formattedCharSequence, int x, int y) {
        guiGraphics.m_280649_(font, formattedCharSequence, x, y, 0x404040, false);
    }

    public static void drawString(GuiGraphics guiGraphics, Font font, FormattedCharSequence formattedCharSequence, int x, int y, int color) {
        guiGraphics.m_280649_(font, formattedCharSequence, x, y, color, false);
    }

    public static void drawConfigString(GuiGraphics guiGraphics, Font font, String translationKey, int x, int y) {
        Text.drawConfigString(guiGraphics, font, translationKey, x, y, 0x404040);
    }

    public static void drawConfigString(GuiGraphics guiGraphics, Font font, String translationKey, int x, int y, int color) {
        Text.drawString(guiGraphics, font, (Component)Component.m_237115_((String)("text.easy_npc.config." + translationKey)), x, y, color);
    }

    public static void drawConfigStringShadow(GuiGraphics guiGraphics, Font font, String translationKey, int x, int y) {
        Text.drawConfigStringShadow(guiGraphics, font, translationKey, x, y, 0x404040);
    }

    public static void drawConfigStringShadow(GuiGraphics guiGraphics, Font font, String translationKey, int x, int y, int color) {
        Text.drawStringShadow(guiGraphics, font, (Component)Component.m_237115_((String)("text.easy_npc.config." + translationKey)), x, y, color);
    }

    public static void drawConfigStringWithData(GuiGraphics guiGraphics, Font font, String translationKey, Object data, int x, int y, int color) {
        Text.drawString(guiGraphics, font, (Component)Component.m_237110_((String)("text.easy_npc.config." + translationKey), (Object[])new Object[]{data}), x, y, color);
    }

    public static void drawConfigStringShadowWithData(GuiGraphics guiGraphics, Font font, String translationKey, Object data, int x, int y, int color) {
        Text.drawStringShadow(guiGraphics, font, (Component)Component.m_237110_((String)("text.easy_npc.config." + translationKey), (Object[])new Object[]{data}), x, y, color);
    }
}

