/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 */
package team.creative.creativecore.common.config.gui;

import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import team.creative.creativecore.common.config.gui.FullItemDialogGuiLayer;
import team.creative.creativecore.common.gui.controls.simple.GuiButton;
import team.creative.creativecore.common.gui.event.GuiControlChangedEvent;
import team.creative.creativecore.common.gui.sync.GuiSyncGlobalLayer;
import team.creative.creativecore.common.gui.sync.GuiSyncHolder;
import team.creative.creativecore.common.util.ingredient.CreativeIngredient;
import team.creative.creativecore.common.util.text.TextBuilder;

public class GuiInfoStackButton
extends GuiButton {
    public static final GuiSyncGlobalLayer<FullItemDialogGuiLayer> ITEM_DIALOG = GuiSyncHolder.GLOBAL.layer("item_dialog", t -> new FullItemDialogGuiLayer());
    private CreativeIngredient info;

    public GuiInfoStackButton(String name, CreativeIngredient info) {
        super(name, null);
        this.pressed = button -> {
            FullItemDialogGuiLayer layer = ITEM_DIALOG.open(this.getIntegratedParent(), new CompoundTag());
            layer.button = this;
            layer.init();
        };
        this.info = info;
        this.setTitle(GuiInfoStackButton.getLabelText(info));
    }

    public void set(CreativeIngredient info) {
        this.info = info;
        this.setTitle(GuiInfoStackButton.getLabelText(info));
        this.raiseEvent(new GuiControlChangedEvent<GuiInfoStackButton>(this));
    }

    public static List<Component> getLabelText(CreativeIngredient value) {
        TextBuilder text = new TextBuilder();
        if (value != null) {
            text.stack(value.getExample());
            text.add(value.descriptionDetail());
        }
        return text.build();
    }

    public CreativeIngredient get() {
        return this.info;
    }
}

