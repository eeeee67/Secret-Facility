/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.Font
 */
package de.markusbordihn.easynpc.client.screen.components;

import de.markusbordihn.easynpc.client.screen.components.TextField;
import net.minecraft.client.gui.Font;

public class PositiveNumberField
extends TextField {
    public PositiveNumberField(Font font, int x, int y, int width) {
        super(font, x, y, width);
        this.m_94153_(PositiveNumberField::isPositiveNumericValue);
    }

    public PositiveNumberField(Font font, int x, int y, int width, int value, int maxLength) {
        super(font, x, y, width, value, maxLength);
        this.m_94153_(PositiveNumberField::isPositiveNumericValue);
    }

    protected static boolean isPositiveNumericValue(String text) {
        return text != null && (text.isEmpty() || text.matches("^\\d+$") && Integer.parseInt(text) >= 0);
    }
}

