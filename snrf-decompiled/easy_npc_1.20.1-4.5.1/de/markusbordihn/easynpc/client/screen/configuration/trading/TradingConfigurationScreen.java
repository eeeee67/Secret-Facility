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
package de.markusbordihn.easynpc.client.screen.configuration.trading;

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
public class TradingConfigurationScreen<T extends ConfigurationMenu>
extends ConfigurationScreen<T> {
    protected Button noneTradesButton = null;
    protected Button basicTradesButton = null;
    protected Button advancedTradesButton = null;
    protected Button customTradesButton = null;

    public TradingConfigurationScreen(T menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.noneTradesButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos, this.buttonTopPos, 64, "disable_trading", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.NONE_TRADING)));
        this.basicTradesButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos + this.noneTradesButton.m_5711_(), this.buttonTopPos, 64, "basic", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.BASIC_TRADING)));
        this.advancedTradesButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos + this.noneTradesButton.m_5711_() + this.basicTradesButton.m_5711_(), this.buttonTopPos, 70, "advanced", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.ADVANCED_TRADING)));
        this.customTradesButton = (Button)this.m_142416_((GuiEventListener)new TextButton(this.buttonLeftPos + this.noneTradesButton.m_5711_() + this.basicTradesButton.m_5711_() + this.advancedTradesButton.m_5711_(), this.buttonTopPos, 100, "custom", onPress -> ServerNetworkMessageHandler.openConfiguration(this.uuid, ConfigurationType.CUSTOM_TRADING)));
        this.noneTradesButton.f_93623_ = this.hasPermissions((Boolean)TradingConfigurationScreen.COMMON.noneTradingConfigurationEnabled.get(), (Boolean)TradingConfigurationScreen.COMMON.noneTradingConfigurationAllowInCreative.get(), (Integer)TradingConfigurationScreen.COMMON.noneTradingConfigurationPermissionLevel.get());
        this.basicTradesButton.f_93623_ = this.hasPermissions((Boolean)TradingConfigurationScreen.COMMON.basicTradingConfigurationEnabled.get(), (Boolean)TradingConfigurationScreen.COMMON.basicTradingConfigurationAllowInCreative.get(), (Integer)TradingConfigurationScreen.COMMON.basicTradingConfigurationPermissionLevel.get());
        this.advancedTradesButton.f_93623_ = this.hasPermissions((Boolean)TradingConfigurationScreen.COMMON.advancedTradingConfigurationEnabled.get(), (Boolean)TradingConfigurationScreen.COMMON.advancedTradingConfigurationAllowInCreative.get(), (Integer)TradingConfigurationScreen.COMMON.advancedTradingConfigurationPermissionLevel.get());
        this.customTradesButton.f_93623_ = this.hasPermissions((Boolean)TradingConfigurationScreen.COMMON.customTradingConfigurationEnabled.get(), (Boolean)TradingConfigurationScreen.COMMON.customTradingConfigurationAllowInCreative.get(), (Integer)TradingConfigurationScreen.COMMON.customTradingConfigurationPermissionLevel.get());
    }
}

