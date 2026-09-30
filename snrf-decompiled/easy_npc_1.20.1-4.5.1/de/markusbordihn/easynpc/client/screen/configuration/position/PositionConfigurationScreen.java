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
package de.markusbordihn.easynpc.client.screen.configuration.position;

import de.markusbordihn.easynpc.client.screen.components.TextButton;
import de.markusbordihn.easynpc.client.screen.configuration.ConfigurationScreen;
import de.markusbordihn.easynpc.data.configuration.ConfigurationType;
import de.markusbordihn.easynpc.menu.configuration.ConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class PositionConfigurationScreen<T extends ConfigurationMenu>
extends ConfigurationScreen<T> {
    protected Button defaultPositionButton;

    public PositionConfigurationScreen(T menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        int positionButtonWidth = 80;
        this.defaultPositionButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos, this.buttonTopPos, positionButtonWidth, "default", button -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.DEFAULT_POSITION)));
        this.defaultPositionButton.f_93623_ = this.hasPermissions((Boolean)PositionConfigurationScreen.COMMON.defaultPositionConfigurationEnabled.get(), (Boolean)PositionConfigurationScreen.COMMON.defaultPositionConfigurationAllowInCreative.get(), (Integer)PositionConfigurationScreen.COMMON.defaultPositionConfigurationPermissionLevel.get());
    }
}

