/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 */
package team.creative.creativecore.common.gui.controls.simple;

import org.apache.commons.lang3.ArrayUtils;
import team.creative.creativecore.common.gui.controls.simple.GuiSteppedSlider;

public class GuiArraySlider
extends GuiSteppedSlider {
    public String[] values;

    public GuiArraySlider(String name, String value, String ... values) {
        super(name, ArrayUtils.indexOf((Object[])values, (Object)value), 0, values.length - 1);
        this.values = values;
    }

    public GuiArraySlider(String name) {
        this(name, "", "");
    }

    @Override
    public String getTextByValue() {
        if (this.getIntValue() > this.values.length) {
            return "";
        }
        return this.values[this.getIntValue()];
    }

    public void select(String value) {
        this.setValue(ArrayUtils.indexOf((Object[])this.values, (Object)value));
    }

    public void setValues(String[] values) {
        this.setMinValue(0.0);
        this.setMaxValue(values.length - 1);
        this.values = values;
        this.setValue(0.0);
    }

    public String get() {
        return this.values[this.getIntValue()];
    }
}

