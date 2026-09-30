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

public class SkinSelectionButton
extends SpriteButton {
    public static final int DEFAULT_WIDTH = 60;
    public static final int DEFAULT_HEIGHT = 84;
    public static final ResourceLocation SPRITE = Constants.TEXTURE_CONFIGURATION;
    public static final int SPRITE_X = 0;
    public static final int SPRITE_Y = 0;
    public static final int SPRITE_OFFSET_X = 0;
    public static final int SPRITE_OFFSET_Y = 0;
    public static final int SPRITE_WIDTH = 60;
    public static final int SPRITE_HEIGHT = 84;

    public SkinSelectionButton(int left, int top, Button.OnPress onPress) {
        super(left, top, 60, 84, SPRITE, 0, 0, 0, 0, 60, 84, onPress);
        this.setRenderBackground(false);
    }
}

