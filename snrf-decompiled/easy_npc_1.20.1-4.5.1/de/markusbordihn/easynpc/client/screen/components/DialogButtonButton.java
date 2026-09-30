/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button$OnPress
 */
package de.markusbordihn.easynpc.client.screen.components;

import de.markusbordihn.easynpc.client.screen.components.SpriteButton;
import net.minecraft.client.gui.components.Button;

public class DialogButtonButton
extends SpriteButton {
    public static final int DEFAULT_WIDTH = 100;
    public static final int DEFAULT_HEIGHT = 18;
    public static final int SPRITE_X = 4;
    public static final int SPRITE_Y = 3;
    public static final int SPRITE_OFFSET_X = 80;
    public static final int SPRITE_OFFSET_Y = 54;
    public static final int SPRITE_WIDTH = 12;
    public static final int SPRITE_HEIGHT = 12;

    public DialogButtonButton(int left, int top, Button.OnPress onPress) {
        super(left, top, 20, 18, 4, 3, 64, 4, 13, 13, onPress);
    }

    public DialogButtonButton(int left, int top, int width, String label, Button.OnPress onPress) {
        super(left, top, width, 18, label, 4, 3, 80, 54, 12, 12, onPress);
    }
}

