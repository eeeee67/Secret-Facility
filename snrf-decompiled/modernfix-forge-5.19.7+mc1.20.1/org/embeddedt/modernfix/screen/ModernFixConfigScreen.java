/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Util
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Button$Builder
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.CommonComponents
 *  net.minecraft.network.chat.Component
 */
package org.embeddedt.modernfix.screen;

import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.embeddedt.modernfix.screen.OptionList;

public class ModernFixConfigScreen
extends Screen {
    private OptionList optionList;
    private Screen lastScreen;
    public boolean madeChanges = false;
    private Button doneButton;
    private Button wikiButton;
    private double lastScrollAmount = 0.0;

    public ModernFixConfigScreen(Screen lastScreen) {
        super((Component)Component.m_237115_((String)"modernfix.config"));
        this.lastScreen = lastScreen;
    }

    protected void m_7856_() {
        this.optionList = new OptionList(this, this.f_96541_);
        this.optionList.m_93410_(this.lastScrollAmount);
        this.m_7787_((GuiEventListener)this.optionList);
        this.wikiButton = new Button.Builder((Component)Component.m_237115_((String)"modernfix.config.wiki"), arg -> Util.m_137581_().m_137646_("https://github.com/embeddedt/ModernFix/wiki/Summary-of-Patches")).m_252794_(this.f_96543_ / 2 - 155, this.f_96544_ - 29).m_253046_(150, 20).m_253136_();
        this.doneButton = new Button.Builder(CommonComponents.f_130655_, arg -> this.m_7379_()).m_252794_(this.f_96543_ / 2 - 155 + 160, this.f_96544_ - 29).m_253046_(150, 20).m_253136_();
        this.m_142416_((GuiEventListener)this.wikiButton);
        this.m_142416_((GuiEventListener)this.doneButton);
    }

    public void m_7379_() {
        this.f_96541_.m_91152_(this.lastScreen);
    }

    public void m_88315_(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.m_280273_(guiGraphics);
        this.optionList.m_88315_(guiGraphics, mouseX, mouseY, partialTicks);
        guiGraphics.m_280653_(this.f_96547_, this.f_96539_, this.f_96543_ / 2, 8, 0xFFFFFF);
        this.doneButton.m_93666_((Component)(this.madeChanges ? Component.m_237115_((String)"modernfix.config.done_restart") : CommonComponents.f_130655_));
        super.m_88315_(guiGraphics, mouseX, mouseY, partialTicks);
    }

    public void setLastScrollAmount(double d) {
        this.lastScrollAmount = d;
    }
}

