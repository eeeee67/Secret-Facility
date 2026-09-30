/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button$OnPress
 */
package de.markusbordihn.easynpc.client.screen.components;

import de.markusbordihn.easynpc.client.screen.components.SpriteButton;
import net.minecraft.client.gui.components.Button;

public class TextEditButton
extends SpriteButton {
    public static final int DEFAULT_HEIGHT = 18;
    public static final int SPRITE_X = 3;
    public static final int SPRITE_Y = 3;
    public static final int SPRITE_OFFSET_X = 80;
    public static final int SPRITE_OFFSET_Y = 104;
    public static final int SPRITE_WIDTH = 12;
    public static final int SPRITE_HEIGHT = 12;

    public TextEditButton(int left, int top, Button.OnPress onPress) {
        this(left, top, 16, 16, "", onPress);
    }

    public TextEditButton(int left, int top, int width, String label, Button.OnPress onPress) {
        this(left, top, width, 18, label, onPress);
    }

    public TextEditButton(int left, int top, int width, int height, String label, Button.OnPress onPress) {
        super(left, top, width, height, label, 3, 3, 80, 104, 12, 12, onPress);
    }
}

