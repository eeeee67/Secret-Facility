/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.gui.event;

import team.creative.creativecore.common.gui.controls.simple.GuiSlider;
import team.creative.creativecore.common.gui.event.GuiControlChangedEvent;

public class GuiSliderUpdateEvent
extends GuiControlChangedEvent<GuiSlider> {
    public GuiSliderUpdateEvent(GuiSlider control) {
        super(control);
    }
}

