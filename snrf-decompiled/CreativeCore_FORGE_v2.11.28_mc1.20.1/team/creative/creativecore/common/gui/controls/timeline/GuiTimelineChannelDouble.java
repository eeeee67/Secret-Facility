/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.gui.controls.timeline;

import team.creative.creativecore.common.gui.controls.timeline.GuiTimeline;
import team.creative.creativecore.common.gui.controls.timeline.GuiTimelineChannel;

public class GuiTimelineChannelDouble
extends GuiTimelineChannel<Double> {
    public GuiTimelineChannelDouble(GuiTimeline timeline) {
        super(timeline);
    }

    @Override
    protected Double getValueAt(int time) {
        return 0.0;
    }
}

