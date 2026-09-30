/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button$Builder
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.CommonComponents
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.util.FormattedCharSequence
 */
package org.embeddedt.modernfix.screen;

import java.util.Objects;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;

public class ModernFixOptionInfoScreen
extends Screen {
    private final Screen lastScreen;
    private final Component description;

    public ModernFixOptionInfoScreen(Screen lastScreen, String optionName) {
        super((Component)Component.m_237113_((String)optionName));
        this.lastScreen = lastScreen;
        this.description = Component.m_237115_((String)("modernfix.option." + optionName));
    }

    protected void m_7856_() {
        super.m_7856_();
        this.m_142416_((GuiEventListener)new Button.Builder(CommonComponents.f_130655_, button -> this.m_7379_()).m_252794_(this.f_96543_ / 2 - 100, this.f_96544_ - 29).m_253046_(200, 20).m_253136_());
    }

    public void m_7379_() {
        this.f_96541_.m_91152_(this.lastScreen);
    }

    private void drawMultilineString(GuiGraphics guiGraphics, Font fr, Component str, int x, int y) {
        for (FormattedCharSequence s : fr.m_92923_((FormattedText)str, this.f_96543_ - 50)) {
            guiGraphics.m_280649_(fr, s, x, y, 0xFFFFFF, true);
            Objects.requireNonNull(fr);
            y += 9;
        }
    }

    public void m_88315_(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.m_280273_(guiGraphics);
        guiGraphics.m_280653_(this.f_96547_, this.f_96539_, this.f_96543_ / 2, 8, 0xFFFFFF);
        this.drawMultilineString(guiGraphics, this.f_96541_.f_91062_, this.description, 10, 50);
        super.m_88315_(guiGraphics, mouseX, mouseY, partialTicks);
    }
}

