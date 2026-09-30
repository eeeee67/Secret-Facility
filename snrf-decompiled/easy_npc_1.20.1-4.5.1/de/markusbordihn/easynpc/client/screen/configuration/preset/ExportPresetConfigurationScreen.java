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
package de.markusbordihn.easynpc.client.screen.configuration.preset;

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
public class ExportPresetConfigurationScreen<T extends ConfigurationMenu>
extends ConfigurationScreen<T> {
    protected Button customExportPresetButton;
    protected Button worldExportPresetButton;

    public ExportPresetConfigurationScreen(T menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        int buttonWidth = 92;
        this.customExportPresetButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos, this.buttonTopPos, buttonWidth + 16, "custom", button -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.CUSTOM_PRESET_EXPORT)));
        this.customExportPresetButton.f_93623_ = false;
        this.worldExportPresetButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.customExportPresetButton.m_252754_() + this.customExportPresetButton.m_5711_(), this.buttonTopPos, buttonWidth, "world_preset", button -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.WORLD_PRESET_EXPORT)));
        this.worldExportPresetButton.f_93623_ = false;
        this.customExportPresetButton.f_93623_ = this.hasPermissions((Boolean)ExportPresetConfigurationScreen.COMMON.customExportPresetConfigurationEnabled.get(), (Boolean)ExportPresetConfigurationScreen.COMMON.customExportPresetConfigurationAllowInCreative.get(), (Integer)ExportPresetConfigurationScreen.COMMON.customExportPresetConfigurationPermissionLevel.get());
        this.worldExportPresetButton.f_93623_ = this.hasPermissions((Boolean)ExportPresetConfigurationScreen.COMMON.worldExportPresetConfigurationEnabled.get(), (Boolean)ExportPresetConfigurationScreen.COMMON.worldExportPresetConfigurationAllowInCreative.get(), (Integer)ExportPresetConfigurationScreen.COMMON.worldExportPresetConfigurationPermissionLevel.get());
    }
}

