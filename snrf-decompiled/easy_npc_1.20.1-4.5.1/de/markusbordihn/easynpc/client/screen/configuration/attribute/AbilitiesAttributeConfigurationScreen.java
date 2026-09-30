/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package de.markusbordihn.easynpc.client.screen.configuration.attribute;

import de.markusbordihn.easynpc.client.screen.components.Checkbox;
import de.markusbordihn.easynpc.client.screen.configuration.attribute.AttributeConfigurationScreen;
import de.markusbordihn.easynpc.data.attribute.EntityAttribute;
import de.markusbordihn.easynpc.entity.easynpc.data.AttributeData;
import de.markusbordihn.easynpc.menu.configuration.attribute.AbilitiesAttributeConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class AbilitiesAttributeConfigurationScreen
extends AttributeConfigurationScreen<AbilitiesAttributeConfigurationMenu> {
    public AbilitiesAttributeConfigurationScreen(AbilitiesAttributeConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.abilitiesAttributeButton.f_93623_ = false;
        int firstButtonRow = this.f_97735_ + 10;
        int secondButtonRow = this.f_97735_ + 100;
        int thirdButtonRow = this.f_97735_ + 200;
        AttributeData attributeData = this.easyNPC.getEasyNPCAttributeData();
        this.m_142416_((GuiEventListener)new Checkbox(firstButtonRow, this.buttonTopPos + 25, EntityAttribute.CAN_FLOAT.getAttributeName(), attributeData.getAttributeCanFloat(), checkbox -> ServerNetworkMessageHandler.entityAttributeChange(this.uuid, EntityAttribute.CAN_FLOAT, checkbox.selected())));
        this.m_142416_((GuiEventListener)new Checkbox(secondButtonRow, this.buttonTopPos + 25, EntityAttribute.CAN_BE_LEASHED.getAttributeName(), attributeData.getAttributeCanBeLeashed(), checkbox -> ServerNetworkMessageHandler.entityAttributeChange(this.uuid, EntityAttribute.CAN_BE_LEASHED, checkbox.selected())));
        this.m_142416_((GuiEventListener)new Checkbox(firstButtonRow, this.buttonTopPos + 45, EntityAttribute.CAN_OPEN_DOOR.getAttributeName(), attributeData.getAttributeCanOpenDoor(), checkbox -> ServerNetworkMessageHandler.entityAttributeChange(this.uuid, EntityAttribute.CAN_OPEN_DOOR, checkbox.selected())));
        this.m_142416_((GuiEventListener)new Checkbox(secondButtonRow, this.buttonTopPos + 45, EntityAttribute.CAN_CLOSE_DOOR.getAttributeName(), attributeData.getAttributeCanCloseDoor(), checkbox -> ServerNetworkMessageHandler.entityAttributeChange(this.uuid, EntityAttribute.CAN_CLOSE_DOOR, checkbox.selected())));
        this.m_142416_((GuiEventListener)new Checkbox(thirdButtonRow, this.buttonTopPos + 45, EntityAttribute.CAN_PASS_DOOR.getAttributeName(), attributeData.getAttributeCanPassDoor(), checkbox -> ServerNetworkMessageHandler.entityAttributeChange(this.uuid, EntityAttribute.CAN_PASS_DOOR, checkbox.selected())));
        this.m_142416_((GuiEventListener)new Checkbox(firstButtonRow, this.buttonTopPos + 65, EntityAttribute.IS_ATTACKABLE.getAttributeName(), attributeData.getAttributeIsAttackable(), checkbox -> ServerNetworkMessageHandler.entityAttributeChange(this.uuid, EntityAttribute.IS_ATTACKABLE, checkbox.selected())));
        this.m_142416_((GuiEventListener)new Checkbox(firstButtonRow, this.buttonTopPos + 85, EntityAttribute.IS_PUSHABLE.getAttributeName(), attributeData.getAttributeIsPushable(), checkbox -> ServerNetworkMessageHandler.entityAttributeChange(this.uuid, EntityAttribute.IS_PUSHABLE, checkbox.selected())));
        this.m_142416_((GuiEventListener)new Checkbox(secondButtonRow, this.buttonTopPos + 85, EntityAttribute.PUSH_ENTITIES.getAttributeName(), attributeData.getAttributePushEntities(), checkbox -> ServerNetworkMessageHandler.entityAttributeChange(this.uuid, EntityAttribute.PUSH_ENTITIES, checkbox.selected())));
        this.m_142416_((GuiEventListener)new Checkbox(firstButtonRow, this.buttonTopPos + 105, EntityAttribute.CAN_USE_NETHER_PORTAL.getAttributeName(), attributeData.getAttributeCanUseNetherPortal(), checkbox -> ServerNetworkMessageHandler.entityAttributeChange(this.uuid, EntityAttribute.CAN_USE_NETHER_PORTAL, checkbox.selected())));
        this.m_142416_((GuiEventListener)new Checkbox(firstButtonRow, this.buttonTopPos + 125, EntityAttribute.SILENT.getAttributeName(), attributeData.getAttributeSilent(), checkbox -> ServerNetworkMessageHandler.entityAttributeChange(this.uuid, EntityAttribute.SILENT, checkbox.selected())));
    }
}

