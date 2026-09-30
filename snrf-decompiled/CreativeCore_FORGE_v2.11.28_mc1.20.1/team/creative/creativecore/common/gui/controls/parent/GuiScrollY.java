/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.core.Holder$Reference
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package team.creative.creativecore.common.gui.controls.parent;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import team.creative.creativecore.common.gui.GuiChildControl;
import team.creative.creativecore.common.gui.GuiParent;
import team.creative.creativecore.common.gui.flow.GuiFlow;
import team.creative.creativecore.common.gui.flow.GuiSizeRule;
import team.creative.creativecore.common.gui.style.ControlFormatting;
import team.creative.creativecore.common.gui.style.GuiStyle;
import team.creative.creativecore.common.gui.style.display.StyleDisplay;
import team.creative.creativecore.common.util.math.geo.Rect;
import team.creative.creativecore.common.util.math.vec.SmoothValue;

public class GuiScrollY
extends GuiParent {
    public int maxScroll = 0;
    public SmoothValue scrolled = new SmoothValue(200L);
    public boolean dragged;
    public int scrollbarWidth = 3;
    public boolean hoveredScroll;
    protected int cachedHeight;

    public GuiScrollY() {
        this("");
    }

    public GuiScrollY(String name) {
        super(name, GuiFlow.STACK_Y);
    }

    public GuiScrollY setHovered() {
        this.hoveredScroll = true;
        return this;
    }

    public GuiScrollY setHover(boolean hover) {
        this.hoveredScroll = hover;
        return this;
    }

    @Override
    public GuiScrollY setDim(int width, int height) {
        return (GuiScrollY)super.setDim(width, height);
    }

    @Override
    public GuiScrollY setDim(GuiSizeRule dim) {
        return (GuiScrollY)super.setDim(dim);
    }

    @Override
    public GuiScrollY setExpandable() {
        return (GuiScrollY)super.setExpandable();
    }

    @Override
    public double getOffsetY() {
        return -this.scrolled.current();
    }

    @Override
    public ControlFormatting getControlFormatting() {
        return ControlFormatting.NESTED;
    }

    public void onScrolled() {
        if (this.scrolled.aimed() < 0.0) {
            this.scrolled.set(0.0);
        }
        if (this.scrolled.aimed() > (double)this.maxScroll) {
            this.scrolled.set(this.maxScroll);
        }
    }

    @Override
    public boolean mouseScrolled(Rect rect, double x, double y, double scrolled) {
        if (super.mouseScrolled(rect, x, y, scrolled)) {
            return true;
        }
        this.scroll(scrolled);
        return true;
    }

    public void scroll(double scrolled) {
        this.scrolled.set(this.scrolled.aimed() - scrolled * 10.0);
        this.onScrolled();
    }

    @Override
    public boolean mouseClicked(Rect rect, double x, double y, int button) {
        if (button == 0 && rect.getWidth() - x <= (double)this.scrollbarWidth && this.needsScrollbar(rect)) {
            GuiScrollY.playSound((Holder.Reference<SoundEvent>)SoundEvents.f_12490_);
            this.dragged = true;
            return true;
        }
        return super.mouseClicked(rect, x, y, button);
    }

    @Override
    public void mouseMoved(Rect rect, double x, double y) {
        if (this.dragged) {
            GuiStyle style = this.getStyle();
            ControlFormatting formatting = this.getControlFormatting();
            int completeHeight = (int)(rect.getHeight() - (double)(style.getBorder(formatting.border) * 2));
            int scrollThingHeight = Math.max(10, Math.min(completeHeight, (int)((float)completeHeight / (float)this.cachedHeight * (float)completeHeight)));
            if (this.cachedHeight < completeHeight) {
                scrollThingHeight = completeHeight;
            }
            double percent = y / (double)(completeHeight - scrollThingHeight);
            this.scrolled.set((int)(percent * (double)this.maxScroll));
            this.onScrolled();
        }
        super.mouseMoved(rect, x, y);
    }

    @Override
    public void mouseReleased(Rect rect, double x, double y, int button) {
        super.mouseReleased(rect, x, y, button);
        this.dragged = false;
    }

    public boolean needsScrollbar(Rect rect) {
        return (double)this.cachedHeight > rect.getHeight() - (double)(this.getContentOffset() * 2);
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    protected void renderContent(GuiGraphics graphics, GuiChildControl control, ControlFormatting formatting, int borderWidth, Rect controlRect, Rect realRect, double scale, int mouseX, int mouseY) {
        PoseStack pose = graphics.m_280168_();
        pose.m_85836_();
        super.renderContent(graphics, control, formatting, borderWidth, controlRect, realRect, scale, mouseX, mouseY);
        pose.m_85849_();
        if (!this.needsScrollbar(controlRect) && this.hoveredScroll) {
            return;
        }
        if (this.hoveredScroll) {
            RenderSystem.disableDepthTest();
        }
        float controlInvScale = (float)this.scaleFactorInv();
        pose.m_85841_(controlInvScale, controlInvScale, controlInvScale);
        realRect.scissor();
        GuiStyle style = this.getStyle();
        this.scrolled.tick();
        int completeHeight = control.getHeight() - borderWidth * 2;
        int scrollThingHeight = Math.max(10, Math.min(completeHeight, (int)((float)completeHeight / (float)this.cachedHeight * (float)completeHeight)));
        if (this.cachedHeight < completeHeight) {
            scrollThingHeight = completeHeight;
        }
        double percent = this.scrolled.current() / (double)this.maxScroll;
        StyleDisplay display = this.hoveredScroll ? style.disabled : style.get(ControlFormatting.ControlStyleFace.CLICKABLE, false);
        display.render(pose, control.getWidth() - this.scrollbarWidth - borderWidth, (int)(percent * (double)(completeHeight - scrollThingHeight)) + borderWidth, this.scrollbarWidth, scrollThingHeight);
        this.maxScroll = Math.max(0, this.cachedHeight - completeHeight + formatting.padding * 2 + 1);
        float controlScale = (float)this.scaleFactor();
        pose.m_85841_(controlScale, controlScale, controlScale);
        if (this.hoveredScroll) {
            RenderSystem.enableDepthTest();
        }
    }

    @Override
    protected int minWidth(int availableWidth) {
        return 10;
    }

    @Override
    protected int minHeight(int width, int availableHeight) {
        return 10;
    }

    @Override
    public void flowX(int width, int preferred) {
        if (!this.hoveredScroll) {
            width -= this.scrollbarWidth;
        }
        super.flowX(width, preferred);
    }

    @Override
    public void flowY(int width, int height, int preferred) {
        super.flowY(width, height, preferred);
        this.cachedHeight = preferred;
    }

    @Override
    protected boolean endlessY() {
        return true;
    }
}

