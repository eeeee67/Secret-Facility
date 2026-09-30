/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.network.chat.Component
 */
package de.markusbordihn.easynpc.client.screen.components;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public class TextField
extends EditBox {
    private static final Component EMPTY_TEXT_COMPONENT = Component.m_237113_((String)"");
    private static final int DEFAULT_HEIGHT = 16;
    private static final int DEFAULT_MAX_LENGTH = 64;

    public TextField(Font font, int x, int y, int width) {
        this(font, x, y, width, 16, EMPTY_TEXT_COMPONENT);
    }

    public TextField(Font font, int x, int y, int width, String value) {
        this(font, x, y, width, value, 64);
    }

    public TextField(Font font, int x, int y, int width, int value, int maxLength) {
        this(font, x, y, width, String.valueOf(value), maxLength);
    }

    public TextField(Font font, int x, int y, int width, String value, int maxLength) {
        this(font, x, y, width, 16, EMPTY_TEXT_COMPONENT);
        this.m_94199_(maxLength);
        this.m_94144_(value);
    }

    public TextField(Font font, int x, int y, int width, int height) {
        this(font, x, y, width, height, EMPTY_TEXT_COMPONENT);
    }

    private TextField(Font font, int x, int y, int width, int height, Component component) {
        super(font, x, y, width, height, component);
    }
}

