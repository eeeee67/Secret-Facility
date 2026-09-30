/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Holder$Reference
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 */
package team.creative.creativecore.common.gui.controls.simple;

import java.util.function.Consumer;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import team.creative.creativecore.common.gui.controls.simple.GuiLabel;
import team.creative.creativecore.common.gui.style.ControlFormatting;
import team.creative.creativecore.common.util.math.geo.Rect;

public class GuiButton
extends GuiLabel {
    protected Consumer<Integer> pressed;

    public GuiButton(String name, Consumer<Integer> pressed) {
        super(name);
        this.pressed = pressed;
    }

    @Override
    public boolean mouseClicked(Rect rect, double x, double y, int button) {
        GuiButton.playSound((Holder.Reference<SoundEvent>)SoundEvents.f_12490_);
        if (this.pressed != null) {
            this.pressed.accept(button);
        }
        return true;
    }

    @Override
    public ControlFormatting getControlFormatting() {
        return ControlFormatting.CLICKABLE;
    }
}

