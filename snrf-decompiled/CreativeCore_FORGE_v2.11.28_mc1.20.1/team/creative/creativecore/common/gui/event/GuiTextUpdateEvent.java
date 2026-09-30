/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.gui.event;

import team.creative.creativecore.common.gui.controls.simple.GuiTextfield;
import team.creative.creativecore.common.gui.event.GuiControlChangedEvent;

public class GuiTextUpdateEvent
extends GuiControlChangedEvent<GuiTextfield> {
    public GuiTextUpdateEvent(GuiTextfield control) {
        super(control);
    }
}

