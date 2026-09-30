/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.core.Holder$Reference
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package team.creative.creativecore.common.gui.controls.simple;

import java.util.function.Consumer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import team.creative.creativecore.client.render.text.CompiledText;
import team.creative.creativecore.common.gui.GuiChildControl;
import team.creative.creativecore.common.gui.controls.simple.GuiLabel;
import team.creative.creativecore.common.util.math.geo.Rect;
import team.creative.creativecore.common.util.mc.ColorUtils;

public class GuiRowLabel
extends GuiLabel {
    public final int index;
    public final Consumer<Integer> consumer;
    public final boolean selected;

    public GuiRowLabel(String name, int index, boolean selected, Consumer<Integer> consumer) {
        super(name);
        this.index = index;
        this.consumer = consumer;
        this.selected = selected;
        this.setExpandableX();
    }

    public GuiRowLabel set(CompiledText text) {
        this.text = text;
        return this;
    }

    @Override
    @OnlyIn(value=Dist.CLIENT)
    protected void renderContent(GuiGraphics graphics, GuiChildControl control, Rect rect, int mouseX, int mouseY) {
        if (this.selected) {
            this.text.setDefaultColor(rect.inside(mouseX, mouseY) ? ColorUtils.rgba(230, 230, 0, 255) : ColorUtils.rgba(200, 200, 0, 255));
        } else if (rect.inside(mouseX, mouseY)) {
            this.text.setDefaultColor(-256);
        } else {
            this.text.setDefaultColor(-1);
        }
        super.renderContent(graphics, control, rect, mouseX, mouseY);
        this.text.setDefaultColor(-1);
    }

    @Override
    public boolean mouseClicked(Rect rect, double x, double y, int button) {
        this.consumer.accept(button);
        GuiRowLabel.playSound((Holder.Reference<SoundEvent>)SoundEvents.f_12490_);
        return true;
    }
}

