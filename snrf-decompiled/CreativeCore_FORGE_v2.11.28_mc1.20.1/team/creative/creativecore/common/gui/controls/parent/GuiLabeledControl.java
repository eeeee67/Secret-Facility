/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 */
package team.creative.creativecore.common.gui.controls.parent;

import java.util.List;
import net.minecraft.network.chat.Component;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.GuiParent;
import team.creative.creativecore.common.gui.VAlign;
import team.creative.creativecore.common.gui.controls.simple.GuiLabel;
import team.creative.creativecore.common.gui.flow.GuiFlow;

public class GuiLabeledControl
extends GuiParent {
    public final GuiLabel label;

    public GuiLabeledControl(Component text, GuiControl control) {
        this.flow = GuiFlow.STACK_X;
        this.valign = VAlign.CENTER;
        this.label = new GuiLabel("label");
        if (text != null) {
            this.label.setTitle(text);
        }
        this.add((GuiControl)this.label);
        this.add(control);
    }

    public GuiLabeledControl(String translate, GuiControl control) {
        this((Component)GuiControl.translatable(translate), control);
    }

    public GuiLabeledControl(GuiControl control) {
        this((Component)null, control);
    }

    public GuiLabeledControl setTranslate(String translate) {
        this.label.setTranslate(translate);
        return this;
    }

    public GuiLabeledControl setTranslate(String translate, Object ... params) {
        this.label.setTranslate(translate, params);
        return this;
    }

    public GuiLabeledControl setTitle(Component component) {
        this.label.setTitle(component);
        return this;
    }

    public GuiLabeledControl setTitle(List<Component> components) {
        this.label.setTitle(components);
        return this;
    }

    @Override
    public GuiLabeledControl setTooltip(List<Component> tooltip) {
        this.label.setTooltip(tooltip);
        return this;
    }

    @Override
    public GuiLabeledControl setTooltip(String text) {
        this.label.setTooltip(text);
        return this;
    }
}

