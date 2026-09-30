/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 */
package team.creative.creativecore.common.config.gui;

import net.minecraft.network.chat.Component;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.GuiParent;
import team.creative.creativecore.common.gui.controls.simple.GuiLabel;
import team.creative.creativecore.common.gui.controls.simple.GuiTextfield;
import team.creative.creativecore.common.gui.flow.GuiFlow;
import team.creative.creativecore.common.gui.style.ControlFormatting;

public class GuiConfigSubControl
extends GuiParent {
    public GuiTextfield nameField;
    public GuiLabel nameLabel;
    public boolean defaultHolder;

    public GuiConfigSubControl(String name) {
        super(name, GuiFlow.STACK_X);
        this.setExpandableX();
    }

    public String getName() {
        if (this.nameLabel != null) {
            return this.nameLabel.name;
        }
        if (this.nameField != null) {
            return this.nameField.getText();
        }
        return "";
    }

    public void addNameUnmodifieable(String name) {
        this.nameLabel = new GuiLabel(name).setTitle((Component)Component.m_237113_((String)name));
        this.add((GuiControl)this.nameLabel);
    }

    public void addNameTextfield(String name) {
        this.nameField = new GuiTextfield(name, name).setDim(50, 8);
        this.add((GuiControl)this.nameField);
    }

    @Override
    public ControlFormatting getControlFormatting() {
        return ControlFormatting.NESTED;
    }
}

