/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 */
package de.markusbordihn.easynpc.client.screen.configuration.attribute;

import de.markusbordihn.easynpc.client.screen.components.SaveButton;
import de.markusbordihn.easynpc.client.screen.components.Text;
import de.markusbordihn.easynpc.client.screen.components.TextField;
import de.markusbordihn.easynpc.client.screen.configuration.attribute.AttributeConfigurationScreen;
import de.markusbordihn.easynpc.data.attribute.EntityAttribute;
import de.markusbordihn.easynpc.entity.easynpc.data.AttributeData;
import de.markusbordihn.easynpc.menu.configuration.attribute.DisplayAttributeConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class DisplayAttributeConfigurationScreen
extends AttributeConfigurationScreen<DisplayAttributeConfigurationMenu> {
    private EditBox lightLevelBox;
    private Button lightLevelSaveButton;

    public DisplayAttributeConfigurationScreen(DisplayAttributeConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.displayAttributeButton.f_93623_ = false;
        int firstButtonRow = this.f_97735_ + 10;
        AttributeData attributeData = this.easyNPC.getEasyNPCAttributeData();
        this.lightLevelBox = (EditBox)this.m_142416_((GuiEventListener)new TextField(this.f_96547_, firstButtonRow + 100, this.buttonTopPos + 25, 20, attributeData.getAttributeLightLevel(), 2));
        this.lightLevelBox.m_94151_(value -> {
            if (this.lightLevelSaveButton != null) {
                this.lightLevelSaveButton.f_93623_ = value != null && !value.isEmpty();
            }
        });
        this.lightLevelSaveButton = (Button)this.m_142416_((GuiEventListener)new SaveButton(this.lightLevelBox.m_252754_() + this.lightLevelBox.m_5711_() + 2, this.lightLevelBox.m_252907_() - 1, onPress -> {
            int lightLevel = Integer.parseInt(this.lightLevelBox.m_94155_());
            if (lightLevel >= 0 && lightLevel <= 15) {
                ServerNetworkMessageHandler.entityAttributeChange(this.uuid, EntityAttribute.LIGHT_LEVEL, lightLevel);
            }
        }));
    }

    @Override
    public void m_88315_(GuiGraphics guiGraphics, int x, int y, float partialTicks) {
        super.m_88315_(guiGraphics, x, y, partialTicks);
        if (this.lightLevelBox != null) {
            Text.drawConfigString(guiGraphics, this.f_96547_, "light_level", this.lightLevelBox.m_252754_() - 100, this.lightLevelBox.m_252907_() + 4);
        }
    }
}

