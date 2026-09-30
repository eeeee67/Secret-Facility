/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 */
package team.creative.creativecore.common.config.gui;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import team.creative.creativecore.common.config.gui.PlayerSelectorDialog;
import team.creative.creativecore.common.gui.controls.simple.GuiButton;
import team.creative.creativecore.common.gui.event.GuiControlChangedEvent;
import team.creative.creativecore.common.gui.sync.GuiSyncGlobalLayer;
import team.creative.creativecore.common.gui.sync.GuiSyncHolder;
import team.creative.creativecore.common.util.player.PlayerSelector;

public class GuiPlayerSelectorButton
extends GuiButton {
    public static final GuiSyncGlobalLayer<PlayerSelectorDialog> PLAYER_SELECTOR = GuiSyncHolder.GLOBAL.layer("player_selector", nbt -> new PlayerSelectorDialog());
    private PlayerSelector info;

    public GuiPlayerSelectorButton(String name, PlayerSelector info) {
        super(name, null);
        this.pressed = x -> {
            PlayerSelectorDialog layer = PLAYER_SELECTOR.open(this.getIntegratedParent(), new CompoundTag());
            layer.button = this;
            layer.init();
        };
        this.setTitle((Component)Component.m_237113_((String)GuiPlayerSelectorButton.getLabelText(info)));
        this.info = info;
    }

    public void set(PlayerSelector info) {
        this.info = info;
        this.setTitle((Component)Component.m_237113_((String)GuiPlayerSelectorButton.getLabelText(info)));
        this.raiseEvent(new GuiControlChangedEvent<GuiPlayerSelectorButton>(this));
    }

    public static String getLabelText(PlayerSelector value) {
        Object info = value.info();
        if (((String)info).length() > 25) {
            info = ((String)info).substring(22) + "...";
        }
        return info;
    }

    public PlayerSelector get() {
        return this.info;
    }
}

