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
package de.markusbordihn.easynpc.client.screen.configuration.objective;

import de.markusbordihn.easynpc.client.screen.components.TextButton;
import de.markusbordihn.easynpc.client.screen.configuration.ConfigurationScreen;
import de.markusbordihn.easynpc.data.configuration.ConfigurationType;
import de.markusbordihn.easynpc.data.objective.ObjectiveDataSet;
import de.markusbordihn.easynpc.menu.configuration.objective.ObjectiveConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class ObjectiveConfigurationScreen<T extends ObjectiveConfigurationMenu>
extends ConfigurationScreen<T> {
    protected static final int SPACE_BETWEEN_ENTRIES = 20;
    protected final ObjectiveDataSet objectiveDataSet;
    protected Button basicObjectiveButton;
    protected Button followObjectiveButton;
    protected Button attackObjectiveButton;
    protected Button lookObjectiveButton;

    public ObjectiveConfigurationScreen(T menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
        this.objectiveDataSet = ((ObjectiveConfigurationMenu)((Object)menu)).getObjectiveDataSet();
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.basicObjectiveButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos, this.buttonTopPos, 60, "basic", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.BASIC_OBJECTIVE)));
        this.followObjectiveButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.basicObjectiveButton.m_252754_() + this.basicObjectiveButton.m_5711_(), this.buttonTopPos, 60, "follow", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.FOLLOW_OBJECTIVE)));
        this.attackObjectiveButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.followObjectiveButton.m_252754_() + this.followObjectiveButton.m_5711_(), this.buttonTopPos, 60, "attack", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.ATTACK_OBJECTIVE)));
        this.lookObjectiveButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.attackObjectiveButton.m_252754_() + this.attackObjectiveButton.m_5711_(), this.buttonTopPos, 65, "look", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.LOOK_OBJECTIVE)));
        this.basicObjectiveButton.f_93623_ = this.hasPermissions((Boolean)ObjectiveConfigurationScreen.COMMON.basicObjectiveConfigurationEnabled.get(), (Boolean)ObjectiveConfigurationScreen.COMMON.basicObjectiveConfigurationAllowInCreative.get(), (Integer)ObjectiveConfigurationScreen.COMMON.basicObjectiveConfigurationPermissionLevel.get());
        this.attackObjectiveButton.f_93623_ = this.hasPermissions((Boolean)ObjectiveConfigurationScreen.COMMON.attackObjectiveConfigurationEnabled.get(), (Boolean)ObjectiveConfigurationScreen.COMMON.attackObjectiveConfigurationAllowInCreative.get(), (Integer)ObjectiveConfigurationScreen.COMMON.attackObjectiveConfigurationPermissionLevel.get());
        this.followObjectiveButton.f_93623_ = this.hasPermissions((Boolean)ObjectiveConfigurationScreen.COMMON.followObjectiveConfigurationEnabled.get(), (Boolean)ObjectiveConfigurationScreen.COMMON.followObjectiveConfigurationAllowInCreative.get(), (Integer)ObjectiveConfigurationScreen.COMMON.followObjectiveConfigurationPermissionLevel.get());
        this.lookObjectiveButton.f_93623_ = this.hasPermissions((Boolean)ObjectiveConfigurationScreen.COMMON.lookObjectiveConfigurationEnabled.get(), (Boolean)ObjectiveConfigurationScreen.COMMON.lookObjectiveConfigurationAllowInCreative.get(), (Integer)ObjectiveConfigurationScreen.COMMON.lookObjectiveConfigurationPermissionLevel.get());
    }
}

