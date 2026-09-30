/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 */
package team.creative.creativecore.common.gui.event;

import java.util.List;
import net.minecraft.network.chat.Component;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.event.GuiControlEvent;

public class GuiTooltipEvent
extends GuiControlEvent {
    public final List<Component> tooltip;

    public GuiTooltipEvent(GuiControl control, List<Component> tooltip) {
        super(control);
        this.tooltip = tooltip;
    }

    @Override
    public boolean cancelable() {
        return true;
    }
}

