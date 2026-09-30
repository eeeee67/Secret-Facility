/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.util.Mth
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package team.creative.creativecore.common.gui.controls.timeline;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import team.creative.creativecore.client.render.GuiRenderHelper;
import team.creative.creativecore.common.gui.Align;
import team.creative.creativecore.common.gui.GuiChildControl;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.GuiParent;
import team.creative.creativecore.common.gui.VAlign;
import team.creative.creativecore.common.gui.controls.parent.GuiColumn;
import team.creative.creativecore.common.gui.controls.parent.GuiRow;
import team.creative.creativecore.common.gui.controls.parent.GuiScrollY;
import team.creative.creativecore.common.gui.controls.simple.GuiLabel;
import team.creative.creativecore.common.gui.controls.timeline.GuiAnimationHandler;
import team.creative.creativecore.common.gui.controls.timeline.GuiTimelineChannel;
import team.creative.creativecore.common.gui.controls.timeline.GuiTimelineKey;
import team.creative.creativecore.common.gui.event.GuiControlChangedEvent;
import team.creative.creativecore.common.gui.event.GuiControlEvent;
import team.creative.creativecore.common.gui.flow.GuiFlow;
import team.creative.creativecore.common.gui.flow.GuiSizeRule;
import team.creative.creativecore.common.gui.style.ControlFormatting;
import team.creative.creativecore.common.gui.style.GuiStyle;
import team.creative.creativecore.common.gui.style.display.DisplayColor;
import team.creative.creativecore.common.gui.style.display.StyleDisplay;
import team.creative.creativecore.common.util.math.geo.Rect;
import team.creative.creativecore.common.util.math.vec.SmoothValue;

public class GuiTimeline
extends GuiParent {
    protected static final double MAXIMUM_ZOOM = 10.0;
    @OnlyIn(value=Dist.CLIENT)
    public StyleDisplay cursorHighlight;
    public final GuiAnimationHandler handler;
    private final GuiRow header;
    private final List<GuiTimelineChannel> channels = new ArrayList<GuiTimelineChannel>();
    private final GuiParent sidebar;
    private final GuiParent channelbar;
    private final GuiScrollY channelParent;
    protected int duration = 100;
    protected double basePixelWidth;
    protected int headerHeight = 15;
    protected int channelHeight = 9;
    protected int sidebarWidth = 50;
    protected int timelineOffset = 8;
    protected SmoothValue zoom = new SmoothValue(100L);
    protected SmoothValue scrollX = new SmoothValue(100L);
    private GuiTimelineKey selected;
    private int cachedTimelineWidth;
    private double lastZoom = 0.0;
    protected double maxScrollX;

    public GuiTimeline(GuiAnimationHandler handler) {
        this.handler = handler;
        this.align = Align.STRETCH;
        this.valign = VAlign.STRETCH;
        this.flow = GuiFlow.STACK_Y;
        this.spacing = -1;
        this.header = new GuiRow((GuiColumn.GuiColumnHeader)new GuiColumn.GuiColumnHeader().setDim(new GuiSizeRule.GuiFixedDimension(this.sidebarWidth)), new GuiTimelineHeader());
        this.header.setDim(new GuiSizeRule.GuiSizeRules().prefHeight(this.headerHeight).minHeight(this.headerHeight));
        this.header.spacing = -1;
        this.add((GuiControl)this.header);
        this.channelParent = new GuiScrollY(){

            @Override
            public ControlFormatting getControlFormatting() {
                return ControlFormatting.TRANSPARENT;
            }

            @Override
            public void scroll(double scrolled) {
                if (Screen.m_96637_()) {
                    super.scroll(scrolled);
                }
            }
        }.setHovered();
        this.channelParent.spacing = -1;
        this.channelParent.align = Align.STRETCH;
        this.channelParent.flow = GuiFlow.STACK_X;
        this.add((GuiControl)this.channelParent);
        this.sidebar = new GuiParent(GuiFlow.STACK_Y).setAlign(Align.STRETCH);
        this.sidebar.spacing = -1;
        this.channelParent.add((GuiControl)this.sidebar);
        this.channelbar = new GuiParent(GuiFlow.STACK_Y).setAlign(Align.STRETCH);
        this.channelbar.spacing = -1;
        this.channelParent.add(this.channelbar.setExpandableX());
    }

    public int getDuration() {
        return this.duration;
    }

    public GuiTimeline setDuration(int duration) {
        this.duration = duration;
        if (this.cachedTimelineWidth != 0) {
            this.updateTickWidth();
        }
        this.adjustKeysPositionX();
        this.scrollX.setStart(0.0);
        this.zoom.setStart(0.0);
        this.raiseEvent(new GuiControlChangedEvent<GuiTimeline>(this));
        return this;
    }

    private void updateTickWidth() {
        this.basePixelWidth = (double)(this.cachedTimelineWidth - this.timelineOffset * 2) / (double)this.duration;
    }

    public void selectKey(GuiTimelineKey key) {
        if (this.selected != null) {
            this.selected.setSelected(false);
        }
        this.selected = key;
        this.selected.setSelected(true);
        this.raiseEvent(new KeySelectedEvent(key));
    }

    public void deselect() {
        if (this.selected != null) {
            this.selected.setSelected(false);
            this.selected = null;
            this.raiseEvent(new NoKeySelectedEvent(this));
        }
    }

    @Override
    public boolean mouseClicked(Rect rect, double x, double y, int button) {
        boolean result = super.mouseClicked(rect, x, y, button);
        if (!result && button == 0) {
            this.deselect();
            return false;
        }
        return result;
    }

    public double scrolledX() {
        return this.scrollX.current();
    }

    public void adjustKeyPositionX(GuiTimelineKey key) {
        GuiChildControl child = key.channel.find(key);
        child.setX(this.timelineOffset + (int)((double)((GuiTimelineKey)child.control).tick * this.getTickWidth()) - child.getWidth() / 2);
    }

    public void adjustKeysPositionX() {
        double tickWidth = this.getTickWidth();
        for (GuiTimelineChannel channel : this.channels) {
            for (GuiChildControl key : channel) {
                key.setX(this.timelineOffset + (int)((double)((GuiTimelineKey)key.control).tick * tickWidth) - key.getWidth() / 2);
            }
        }
    }

    public void setSidebarWidth(int sidebarWidth) {
        this.sidebarWidth = sidebarWidth;
        this.sidebar.setDim(sidebarWidth, -1);
    }

    public GuiTimelineChannel addGuiTimelineChannel(MutableComponent title, GuiTimelineChannel channel) {
        GuiColumn.GuiColumnHeader left = new GuiColumn.GuiColumnHeader();
        left.add((GuiControl)new GuiLabel("title").setDropShadow(false).setDefaultColor(-16777216).setTitle((Component)title.m_130940_(ChatFormatting.BOLD)));
        this.sidebar.add(left.setVAlign(VAlign.CENTER).setDim(this.sidebarWidth, this.channelHeight));
        channel.sidebarTitle = left;
        this.channels.add(channel);
        this.channelbar.add(channel.setDim(-1, this.channelHeight));
        return channel;
    }

    public void removeChannel(GuiTimelineChannel channel) {
        this.sidebar.remove(channel.sidebarTitle);
        this.channelbar.remove(channel);
        this.channels.remove(channel);
        this.raiseEvent(new GuiControlChangedEvent<GuiTimeline>(this));
    }

    @Override
    public boolean isExpandableX() {
        return this.expandableX;
    }

    protected double getTickWidth() {
        return this.basePixelWidth + this.zoom.current();
    }

    protected double getTickWidthAimed() {
        return this.basePixelWidth + this.zoom.aimed();
    }

    public int getTimeAt(double x) {
        double tickWidth = this.getTickWidth();
        return Mth.m_14045_((int)((int)((x - (double)this.timelineOffset + tickWidth / 2.0 + this.scrollX.current()) / tickWidth)), (int)0, (int)this.duration);
    }

    public int getTimeAtAimed(double x) {
        double tickWidth = this.getTickWidthAimed();
        return Mth.m_14045_((int)((int)((x - (double)this.timelineOffset + tickWidth / 2.0 + this.scrollX.aimed()) / tickWidth)), (int)0, (int)this.duration);
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    public void render(GuiGraphics graphics, GuiChildControl control, Rect controlRect, Rect realRect, double scale, int mouseX, int mouseY) {
        this.zoom.tick();
        this.scrollX.tick();
        super.render(graphics, control, controlRect, realRect, scale, mouseX, mouseY);
    }

    @Override
    public boolean mouseScrolled(Rect rect, double x, double y, double delta) {
        if (Screen.m_96638_()) {
            this.scrollX.set(Mth.m_14008_((double)(this.scrollX.aimed() - delta * 10.0), (double)0.0, (double)this.maxScrollX));
            return true;
        }
        if (Screen.m_96637_()) {
            this.channelParent.scroll(delta);
            return true;
        }
        return super.mouseScrolled(rect, x, y, delta);
    }

    public void scrolled(int width, double x, double delta) {
        int focusedTick = Math.max(0, this.getTimeAtAimed(x += (double)this.timelineOffset));
        this.zoom.set(Mth.m_14008_((double)(this.zoom.aimed() + delta * this.basePixelWidth * 2.0 * Math.max(this.basePixelWidth * 2.0, this.zoom.aimed()) / 10.0), (double)0.0, (double)10.0));
        int currentTick = Math.max(0, this.getTimeAtAimed(x));
        double aimedTickWidth = this.getTickWidthAimed();
        double sizeX = (double)(this.timelineOffset * 2) + aimedTickWidth * (double)this.duration;
        this.maxScrollX = Math.max(0.0, sizeX - (double)width);
        this.scrollX.set(Mth.m_14008_((double)(this.scrollX.aimed() + (double)(focusedTick - currentTick) * aimedTickWidth), (double)0.0, (double)this.maxScrollX));
    }

    public class GuiTimelineHeader
    extends GuiColumn.GuiColumnHeader {
        public boolean dragged = false;

        public GuiTimelineHeader() {
            this.setExpandableX();
        }

        @Override
        public boolean mouseClicked(Rect rect, double x, double y, int button) {
            this.dragged = true;
            GuiTimeline.this.handler.set(GuiTimeline.this.getTimeAt(x));
            GuiTimelineHeader.playSound(SoundEvents.f_144158_);
            return true;
        }

        @Override
        public void mouseMoved(Rect rect, double x, double y) {
            int tick;
            if (this.dragged && (tick = GuiTimeline.this.getTimeAt(x)) != GuiTimeline.this.handler.get()) {
                GuiTimeline.this.handler.set(tick);
                GuiTimelineHeader.playSound(SoundEvents.f_144158_, 0.02f, 1.0f);
            }
        }

        @Override
        public void mouseReleased(Rect rect, double x, double y, int button) {
            this.dragged = false;
        }

        @Override
        public boolean mouseScrolled(Rect rect, double x, double y, double delta) {
            GuiTimeline.this.scrolled((int)rect.getWidth(), x, delta);
            return true;
        }

        @Override
        @OnlyIn(value=Dist.CLIENT)
        protected void renderContent(GuiGraphics graphics, GuiChildControl control, Rect rect, int mouseX, int mouseY) {
            if (GuiTimeline.this.lastZoom != GuiTimeline.this.zoom.current()) {
                GuiTimeline.this.lastZoom = GuiTimeline.this.zoom.current();
                GuiTimeline.this.adjustKeysPositionX();
            }
            PoseStack pose = graphics.m_280168_();
            double tickWidth = GuiTimeline.this.getTickWidth();
            if (GuiTimeline.this.cursorHighlight == null) {
                GuiTimeline.this.cursorHighlight = new DisplayColor(0.78f, 0.78f, 0.0f, 0.59f);
            }
            int width = (int)rect.getWidth();
            int height = control.getHeight();
            int contentOffset = this.getContentOffset() - 1;
            pose.m_252880_((float)(GuiTimeline.this.timelineOffset - 1), (float)(-contentOffset), 0.0f);
            int ticks = (int)((double)width / tickWidth);
            int area = 5;
            int halfArea = 5;
            int smallestStep = 0;
            while (Math.pow(area, smallestStep) * tickWidth < 3.0) {
                ++smallestStep;
            }
            smallestStep = (int)Math.pow(area, smallestStep);
            double stepWidth = tickWidth * (double)smallestStep;
            int stepOffset = (int)(GuiTimeline.this.scrollX.current() / stepWidth);
            int stamps = ticks / smallestStep;
            int begin = Math.max(0, stepOffset);
            int end = stepOffset + stamps + 1;
            int pointerWidth = Math.max((int)tickWidth, 1);
            GuiTimeline.this.cursorHighlight.render(pose, tickWidth * (double)GuiTimeline.this.handler.get() - (double)pointerWidth / 2.0 - GuiTimeline.this.scrollX.current(), 0.0, pointerWidth, height);
            GuiStyle style = this.getStyle();
            StyleDisplay border = style.get(ControlFormatting.ControlStyleBorder.SMALL);
            Font font = GuiRenderHelper.getFont();
            pose.m_85836_();
            pose.m_85837_(-GuiTimeline.this.scrollX.current() + (double)begin * stepWidth, 0.0, 0.0);
            for (int i = begin; i < end; ++i) {
                if (i % halfArea == 0) {
                    border.render(pose, 1.0, 4.0);
                    String text = "" + i * smallestStep;
                    graphics.m_280056_(Minecraft.m_91087_().f_91062_, text, 0 - font.m_92895_(text) / 2, 5, -16777216, false);
                } else {
                    border.render(pose, 1.0, 2.0);
                }
                pose.m_85837_(stepWidth, 0.0, 0.0);
            }
            pose.m_85849_();
        }

        @Override
        public void flowX(int width, int preferred) {
            super.flowX(width, preferred);
            GuiTimeline.this.cachedTimelineWidth = width;
            GuiTimeline.this.updateTickWidth();
        }
    }

    public static class KeySelectedEvent
    extends GuiControlEvent<GuiTimelineKey> {
        public KeySelectedEvent(GuiTimelineKey source) {
            super(source);
        }

        @Override
        public boolean cancelable() {
            return false;
        }
    }

    public static class NoKeySelectedEvent
    extends GuiControlEvent<GuiTimeline> {
        public NoKeySelectedEvent(GuiTimeline timeline) {
            super(timeline);
        }

        @Override
        public boolean cancelable() {
            return false;
        }
    }
}

