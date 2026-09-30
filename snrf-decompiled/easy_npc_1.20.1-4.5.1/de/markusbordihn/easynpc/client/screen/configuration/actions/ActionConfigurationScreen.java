/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package de.markusbordihn.easynpc.client.screen.configuration.actions;

import de.markusbordihn.easynpc.client.screen.components.TextButton;
import de.markusbordihn.easynpc.client.screen.components.TextField;
import de.markusbordihn.easynpc.client.screen.configuration.ConfigurationScreen;
import de.markusbordihn.easynpc.data.action.ActionDataEntry;
import de.markusbordihn.easynpc.data.action.ActionEventSet;
import de.markusbordihn.easynpc.data.configuration.ConfigurationType;
import de.markusbordihn.easynpc.menu.configuration.action.ActionConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class ActionConfigurationScreen<T extends ActionConfigurationMenu>
extends ConfigurationScreen<T> {
    protected final ActionEventSet actionDataSet;
    protected Button basicActionButton = null;
    protected Button dialogActionButton = null;
    protected Button distanceActionButton = null;

    public ActionConfigurationScreen(T menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
        this.actionDataSet = ((ActionConfigurationMenu)((Object)menu)).getActionEventSet();
    }

    public EditBox actionEditBox(int left, int top, ActionDataEntry actionDataEntry) {
        TextField editBox = new TextField(this.f_96547_, left, top, 275, 16);
        editBox.m_94199_(255);
        editBox.m_94144_(actionDataEntry != null ? actionDataEntry.getCommand() : "");
        return editBox;
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.basicActionButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos, this.buttonTopPos, 80, "basic", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.BASIC_ACTION)));
        this.dialogActionButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.basicActionButton.m_252754_() + this.basicActionButton.m_5711_(), this.buttonTopPos, 80, "dialog_actions", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.DIALOG_ACTION)));
        this.distanceActionButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.dialogActionButton.m_252754_() + this.dialogActionButton.m_5711_(), this.buttonTopPos, 80, "distance_actions", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.DISTANCE_ACTION)));
        this.basicActionButton.f_93623_ = this.hasPermissions((Boolean)ActionConfigurationScreen.COMMON.basicActionConfigurationEnabled.get(), (Boolean)ActionConfigurationScreen.COMMON.basicActionConfigurationAllowInCreative.get(), (Integer)ActionConfigurationScreen.COMMON.basicActionConfigurationPermissionLevel.get());
        this.dialogActionButton.f_93623_ = this.hasPermissions((Boolean)ActionConfigurationScreen.COMMON.dialogActionConfigurationEnabled.get(), (Boolean)ActionConfigurationScreen.COMMON.dialogActionConfigurationAllowInCreative.get(), (Integer)ActionConfigurationScreen.COMMON.dialogActionConfigurationPermissionLevel.get());
        this.distanceActionButton.f_93623_ = this.hasPermissions((Boolean)ActionConfigurationScreen.COMMON.distanceActionConfigurationEnabled.get(), (Boolean)ActionConfigurationScreen.COMMON.distanceActionConfigurationAllowInCreative.get(), (Integer)ActionConfigurationScreen.COMMON.distanceActionConfigurationPermissionLevel.get());
    }
}

