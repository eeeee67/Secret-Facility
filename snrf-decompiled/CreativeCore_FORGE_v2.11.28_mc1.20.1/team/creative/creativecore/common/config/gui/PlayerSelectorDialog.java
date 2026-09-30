/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 */
package team.creative.creativecore.common.config.gui;

import net.minecraft.network.chat.Component;
import team.creative.creativecore.common.config.gui.GuiPlayerSelectorButton;
import team.creative.creativecore.common.config.gui.GuiPlayerSelectorHandler;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.GuiLayer;
import team.creative.creativecore.common.gui.controls.collection.GuiComboBoxMapped;
import team.creative.creativecore.common.gui.controls.simple.GuiButton;
import team.creative.creativecore.common.gui.event.GuiControlChangedEvent;
import team.creative.creativecore.common.util.player.PlayerSelector;
import team.creative.creativecore.common.util.text.TextMapBuilder;

public class PlayerSelectorDialog
extends GuiLayer {
    public GuiPlayerSelectorButton button;
    public GuiPlayerSelectorHandler handler;

    public PlayerSelectorDialog() {
        super("playerselector", 150, 150);
        this.registerEventChanged(event -> {
            if (event.control.is("type")) {
                this.reinit();
            } else {
                this.handler.onChanged(this, (GuiControlChangedEvent)event);
            }
        });
    }

    @Override
    public void create() {
        PlayerSelector selector = this.button.get();
        this.handler = GuiPlayerSelectorHandler.get(selector);
        GuiComboBoxMapped<String> box = (GuiComboBoxMapped<String>)this.get("type");
        if (box != null) {
            this.handler = GuiPlayerSelectorHandler.REGISTRY.get((String)box.getSelected());
        }
        this.clear();
        box = new GuiComboBoxMapped<String>("type", new TextMapBuilder<String>().addComponent(GuiPlayerSelectorHandler.REGISTRY.keys(), Component::m_237113_));
        box.select(this.handler.getName());
        this.add((GuiControl)box);
        this.handler.createControls(this, selector);
        this.add((GuiControl)new GuiButton("Cancel", x -> this.closeTopLayer()));
        this.add((GuiControl)new GuiButton("Save", x -> {
            Object parsed = this.handler.parseSelector(this);
            if (parsed != null) {
                this.button.set((PlayerSelector)parsed);
                this.closeTopLayer();
            }
        }));
    }
}

