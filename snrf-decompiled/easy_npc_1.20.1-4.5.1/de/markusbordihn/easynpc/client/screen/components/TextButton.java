/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.network.chat.Component
 */
package de.markusbordihn.easynpc.client.screen.components;

import de.markusbordihn.easynpc.client.screen.components.CustomButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class TextButton
extends CustomButton {
    public static final int DEFAULT_HEIGHT = 16;

    public TextButton(int left, int top, int width, String label, Object data, Button.OnPress onPress) {
        this(left, top, width, 16, (Component)(label != null && !label.isBlank() && Character.isLowerCase(label.codePointAt(0)) ? Component.m_237110_((String)("text.easy_npc.config." + label), (Object[])new Object[]{data}) : Component.m_237113_((String)(label != null ? label : ""))), onPress);
    }

    public TextButton(int left, int top, int width, String label, Button.OnPress onPress) {
        this(left, top, width, 16, (Component)(label != null && !label.isBlank() && Character.isLowerCase(label.codePointAt(0)) ? Component.m_237115_((String)("text.easy_npc.config." + label)) : Component.m_237113_((String)(label != null ? label : ""))), onPress);
    }

    public TextButton(int left, int top, int width, int height, String label, Button.OnPress onPress) {
        this(left, top, width, height, (Component)(label != null && !label.isBlank() && Character.isLowerCase(label.codePointAt(0)) ? Component.m_237115_((String)("text.easy_npc.config." + label)) : Component.m_237113_((String)(label != null ? label : ""))), onPress);
    }

    public TextButton(int left, int top, int width, Component label, Button.OnPress onPress) {
        this(left, top, width, 16, label, onPress);
    }

    public TextButton(int left, int top, int width, int height, Component label, Button.OnPress onPress) {
        super(left, top, width, height, label, onPress);
    }
}

