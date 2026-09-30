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
package de.markusbordihn.easynpc.client.screen.configuration.dialog;

import de.markusbordihn.easynpc.client.screen.components.TextButton;
import de.markusbordihn.easynpc.client.screen.configuration.ConfigurationScreen;
import de.markusbordihn.easynpc.data.configuration.ConfigurationType;
import de.markusbordihn.easynpc.data.dialog.DialogDataSet;
import de.markusbordihn.easynpc.menu.configuration.dialog.DialogConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class DialogConfigurationScreen<T extends DialogConfigurationMenu>
extends ConfigurationScreen<T> {
    protected final DialogDataSet dialogDataSet;
    protected Button noneDialogButton = null;
    protected Button basicDialogButton = null;
    protected Button yesNoDialogButton = null;
    protected Button advancedDialogButton = null;

    public DialogConfigurationScreen(T menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
        this.dialogDataSet = ((DialogConfigurationMenu)((Object)menu)).getDialogDataSet();
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.noneDialogButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos, this.buttonTopPos, 60, "disable_dialog", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.NONE_DIALOG)));
        this.basicDialogButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos + this.noneDialogButton.m_5711_(), this.buttonTopPos, 70, "basic", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.BASIC_DIALOG)));
        this.yesNoDialogButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos + this.noneDialogButton.m_5711_() + this.basicDialogButton.m_5711_(), this.buttonTopPos, 70, "yes_no_dialog", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.YES_NO_DIALOG)));
        this.advancedDialogButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos + this.noneDialogButton.m_5711_() + this.basicDialogButton.m_5711_() + this.yesNoDialogButton.m_5711_(), this.buttonTopPos, 70, "advanced", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.ADVANCED_DIALOG)));
        this.noneDialogButton.f_93623_ = this.hasPermissions((Boolean)DialogConfigurationScreen.COMMON.noneDialogConfigurationEnabled.get(), (Boolean)DialogConfigurationScreen.COMMON.noneDialogConfigurationAllowInCreative.get(), (Integer)DialogConfigurationScreen.COMMON.noneDialogConfigurationPermissionLevel.get());
        this.basicDialogButton.f_93623_ = this.hasPermissions((Boolean)DialogConfigurationScreen.COMMON.basicDialogConfigurationEnabled.get(), (Boolean)DialogConfigurationScreen.COMMON.basicDialogConfigurationAllowInCreative.get(), (Integer)DialogConfigurationScreen.COMMON.basicDialogConfigurationPermissionLevel.get());
        this.yesNoDialogButton.f_93623_ = this.hasPermissions((Boolean)DialogConfigurationScreen.COMMON.yesNoDialogConfigurationEnabled.get(), (Boolean)DialogConfigurationScreen.COMMON.yesNoDialogConfigurationAllowInCreative.get(), (Integer)DialogConfigurationScreen.COMMON.yesNoDialogConfigurationPermissionLevel.get());
        this.advancedDialogButton.f_93623_ = this.hasPermissions((Boolean)DialogConfigurationScreen.COMMON.advancedDialogConfigurationEnabled.get(), (Boolean)DialogConfigurationScreen.COMMON.advancedDialogConfigurationAllowInCreative.get(), (Integer)DialogConfigurationScreen.COMMON.advancedDialogConfigurationPermissionLevel.get());
    }
}

