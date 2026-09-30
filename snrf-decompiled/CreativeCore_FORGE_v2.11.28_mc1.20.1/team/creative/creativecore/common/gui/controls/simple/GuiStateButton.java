/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package team.creative.creativecore.common.gui.controls.simple;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import team.creative.creativecore.client.render.text.CompiledText;
import team.creative.creativecore.common.gui.GuiChildControl;
import team.creative.creativecore.common.gui.controls.simple.GuiButton;
import team.creative.creativecore.common.gui.event.GuiControlChangedEvent;
import team.creative.creativecore.common.gui.style.ControlFormatting;
import team.creative.creativecore.common.util.math.geo.Rect;
import team.creative.creativecore.common.util.text.ITextCollection;
import team.creative.creativecore.common.util.text.TextListBuilder;

public class GuiStateButton
extends GuiButton {
    private int index = 0;
    public CompiledText[] states;

    public GuiStateButton(String name, ITextCollection states) {
        this(name, 0, states);
    }

    public GuiStateButton(String name, int index, ITextCollection states) {
        super(name, null);
        this.pressed = button -> {
            if (button == 1) {
                this.previousState();
            } else {
                this.nextState();
            }
        };
        this.index = index;
        this.buildStates(states);
    }

    public GuiStateButton(String name, int index, String ... states) {
        this(name, index, new TextListBuilder().add(states));
    }

    protected void buildStates(ITextCollection builder) {
        this.states = builder.build();
        if (this.index >= this.states.length) {
            this.index = 0;
        }
    }

    @Override
    public void flowX(int width, int preferred) {
        for (CompiledText text : this.states) {
            text.setDimension(width, Integer.MAX_VALUE);
        }
    }

    @Override
    public void flowY(int width, int height, int preferred) {
        for (CompiledText text : this.states) {
            text.setMaxHeight(height);
        }
    }

    @Override
    public int preferredWidth(int availableWidth) {
        int width = 0;
        for (CompiledText text : this.states) {
            width = Math.max(width, text.getTotalWidth());
        }
        return width;
    }

    @Override
    public int preferredHeight(int width, int availableHeight) {
        int height = 0;
        for (CompiledText text : this.states) {
            height = Math.max(height, text.getTotalHeight());
        }
        return height;
    }

    public void setState(int index) {
        this.index = index;
    }

    public int getState() {
        return this.index;
    }

    public void previousState() {
        int state = this.getState();
        if (--state < 0) {
            state = this.states.length - 1;
        }
        if (state >= this.states.length) {
            state = 0;
        }
        this.setState(state);
        this.raiseEvent(new GuiControlChangedEvent<GuiStateButton>(this));
    }

    public void nextState() {
        int state = this.getState();
        if (++state < 0) {
            state = this.states.length - 1;
        }
        if (state >= this.states.length) {
            state = 0;
        }
        this.setState(state);
        this.raiseEvent(new GuiControlChangedEvent<GuiStateButton>(this));
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    protected void renderContent(GuiGraphics graphics, GuiChildControl control, Rect rect, int mouseX, int mouseY) {
        CompiledText text = this.states[this.index];
        PoseStack pose = graphics.m_280168_();
        pose.m_85837_(rect.getWidth() / 2.0 - (double)((float)text.getUsedWidth() / 2.0f), rect.getHeight() / 2.0 - (double)((float)text.getUsedHeight() / 2.0f), 0.0);
        text.render(pose);
    }

    @Override
    public void closed() {
    }

    @Override
    public void tick() {
    }

    @Override
    public ControlFormatting getControlFormatting() {
        return ControlFormatting.CLICKABLE;
    }
}

