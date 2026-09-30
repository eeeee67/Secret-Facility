/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package de.markusbordihn.easynpc.client.screen.configuration.attribute;

import de.markusbordihn.easynpc.client.screen.components.TextButton;
import de.markusbordihn.easynpc.client.screen.configuration.ConfigurationScreen;
import de.markusbordihn.easynpc.data.configuration.ConfigurationType;
import de.markusbordihn.easynpc.menu.configuration.attribute.AttributeConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class AttributeConfigurationScreen<T extends AttributeConfigurationMenu>
extends ConfigurationScreen<T> {
    protected Button abilitiesAttributeButton = null;
    protected Button baseAttributeButton = null;
    protected Button displayAttributeButton = null;

    public AttributeConfigurationScreen(T menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.abilitiesAttributeButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos, this.buttonTopPos, 76, "abilities", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.ABILITIES_ATTRIBUTE)));
        this.baseAttributeButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.abilitiesAttributeButton.m_252754_() + this.abilitiesAttributeButton.m_5711_(), this.buttonTopPos, 60, "base", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.BASE_ATTRIBUTE)));
        this.displayAttributeButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.baseAttributeButton.m_252754_() + this.baseAttributeButton.m_5711_(), this.buttonTopPos, 70, "display", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.DISPLAY_ATTRIBUTE)));
        this.abilitiesAttributeButton.f_93623_ = this.hasPermissions((Boolean)AttributeConfigurationScreen.COMMON.abilitiesAttributeConfigurationEnabled.get(), (Boolean)AttributeConfigurationScreen.COMMON.abilitiesAttributeConfigurationAllowInCreative.get(), (Integer)AttributeConfigurationScreen.COMMON.abilitiesAttributeConfigurationPermissionLevel.get());
        this.baseAttributeButton.f_93623_ = this.hasPermissions((Boolean)AttributeConfigurationScreen.COMMON.baseAttributeConfigurationEnabled.get(), (Boolean)AttributeConfigurationScreen.COMMON.baseAttributeConfigurationAllowInCreative.get(), (Integer)AttributeConfigurationScreen.COMMON.baseAttributeConfigurationPermissionLevel.get());
        this.displayAttributeButton.f_93623_ = this.hasPermissions((Boolean)AttributeConfigurationScreen.COMMON.displayAttributeConfigurationEnabled.get(), (Boolean)AttributeConfigurationScreen.COMMON.displayAttributeConfigurationAllowInCreative.get(), (Integer)AttributeConfigurationScreen.COMMON.displayAttributeConfigurationPermissionLevel.get());
    }
}

