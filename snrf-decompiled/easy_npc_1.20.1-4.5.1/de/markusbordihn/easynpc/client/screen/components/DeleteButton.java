/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 */
package de.markusbordihn.easynpc.client.screen.components;

import de.markusbordihn.easynpc.Constants;
import de.markusbordihn.easynpc.client.screen.components.SpriteButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class DeleteButton
extends SpriteButton {
    public static final int DEFAULT_WIDTH = 100;
    public static final int DEFAULT_HEIGHT = 18;
    public static final ResourceLocation SPRITE = Constants.TEXTURE_CONFIGURATION;
    public static final int SPRITE_X = 3;
    public static final int SPRITE_Y = 4;
    public static final int SPRITE_OFFSET_X = 65;
    public static final int SPRITE_OFFSET_Y = 155;
    public static final int SPRITE_WIDTH = 12;
    public static final int SPRITE_HEIGHT = 12;

    public DeleteButton(int left, int top, Button.OnPress onPress) {
        super(left, top, 18, 18, SPRITE, 3, 4, 65, 155, 12, 12, onPress);
    }

    public DeleteButton(int left, int top, String label, Button.OnPress onPress) {
        super(left, top, 100, 18, label, SPRITE, 3, 4, 65, 155, 12, 12, onPress);
    }

    public DeleteButton(int left, int top, int width, Button.OnPress onPress) {
        super(left, top, width, 18, "delete", SPRITE, 3, 4, 65, 155, 12, 12, onPress);
    }

    public DeleteButton(int left, int top, int width, String label, Button.OnPress onPress) {
        super(left, top, width, 18, label, SPRITE, 3, 4, 65, 155, 12, 12, onPress);
    }

    public DeleteButton(int left, int top, int width, Component component, Button.OnPress onPress) {
        super(left, top, width, 18, component, SPRITE, 3, 4, 65, 155, 12, 12, onPress);
    }

    public DeleteButton(int left, int top, int width, int height, String label, Button.OnPress onPress) {
        super(left, top, width, height, label, SPRITE, 3, 4, 65, 155, 12, 12, onPress);
    }
}

