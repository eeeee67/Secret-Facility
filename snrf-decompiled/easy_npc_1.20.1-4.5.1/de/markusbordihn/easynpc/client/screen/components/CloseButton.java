/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.resources.ResourceLocation
 */
package de.markusbordihn.easynpc.client.screen.components;

import de.markusbordihn.easynpc.Constants;
import de.markusbordihn.easynpc.client.screen.components.SpriteButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.resources.ResourceLocation;

public class CloseButton
extends SpriteButton {
    public static final int DEFAULT_WIDTH = 12;
    public static final int DEFAULT_HEIGHT = 12;
    public static final ResourceLocation SPRITE = Constants.TEXTURE_CONFIGURATION;
    public static final int SPRITE_X = 1;
    public static final int SPRITE_Y = 1;
    public static final int SPRITE_OFFSET_X = 64;
    public static final int SPRITE_OFFSET_Y = 38;
    public static final int SPRITE_WIDTH = 10;
    public static final int SPRITE_HEIGHT = 10;

    public CloseButton(int left, int top, Button.OnPress onPress) {
        super(left, top, 12, 12, SPRITE, 1, 1, 64, 38, 10, 10, onPress);
        this.setRenderBackground(false);
    }
}

