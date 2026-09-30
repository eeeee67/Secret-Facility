/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.MultiLineLabel
 *  net.minecraft.client.gui.screens.multiplayer.WarningScreen
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.railwayteam.railways.mixin.client;

import net.minecraft.client.gui.components.MultiLineLabel;
import net.minecraft.client.gui.screens.multiplayer.WarningScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={WarningScreen.class})
public interface AccessorWarningScreen {
    @Accessor(value="message")
    public MultiLineLabel getMessageText();

    @Accessor(value="message")
    public void setMessageText(MultiLineLabel var1);
}

