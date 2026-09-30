/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.Container
 *  net.minecraft.world.MenuProvider
 *  net.minecraft.world.SimpleContainer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.trading.MerchantOffer
 *  net.minecraft.world.item.trading.MerchantOffers
 */
package de.markusbordihn.easynpc.menu.configuration.trading;

import de.markusbordihn.easynpc.menu.ModMenuTypes;
import de.markusbordihn.easynpc.menu.configuration.trading.ItemASlot;
import de.markusbordihn.easynpc.menu.configuration.trading.ItemBSlot;
import de.markusbordihn.easynpc.menu.configuration.trading.ItemResultSlot;
import de.markusbordihn.easynpc.menu.configuration.trading.TradingConfigurationMenu;
import java.util.UUID;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;

public class AdvancedTradingConfigurationMenu
extends TradingConfigurationMenu {
    public static final int TRADING_OFFERS_PER_PAGE = 5;
    public static final int TRADING_START_POSITION_Y = 60;
    public static final int TRADING_START_POSITION_X = 30;
    public static final int TRADING_SLOT_SIZE = 18;
    public static final int SLOT_SIZE = 18;
    protected static final int TRADING_CONTAINER_SIZE = 75;
    protected final Container tradingContainer;

    public AdvancedTradingConfigurationMenu(int windowId, Inventory playerInventory, UUID uuid, int pageIndex) {
        this((MenuType)ModMenuTypes.ADVANCED_TRADING_CONFIGURATION_MENU.get(), windowId, playerInventory, uuid, pageIndex);
    }

    public AdvancedTradingConfigurationMenu(int windowId, Inventory playerInventory, FriendlyByteBuf data) {
        this(windowId, playerInventory, data.m_130259_(), data.readInt());
    }

    public AdvancedTradingConfigurationMenu(MenuType<?> menuType, int windowId, Inventory inventory, UUID uuid, int pageIndex) {
        this(menuType, windowId, inventory, (Container)new SimpleContainer(75), uuid, pageIndex);
    }

    public AdvancedTradingConfigurationMenu(MenuType<?> menuType, int windowId, Inventory playerInventory, Container tradingContainer, UUID uuid, int pageIndex) {
        super(menuType, windowId, playerInventory, uuid, pageIndex);
        MerchantOffers merchantOffers;
        AdvancedTradingConfigurationMenu.m_38869_((Container)tradingContainer, (int)75);
        this.tradingContainer = tradingContainer;
        if (!this.level.f_46443_ && (merchantOffers = this.getEasyNPC().getEasyNPCTradingData().getTradingOffers()) != null) {
            for (int tradingOffer = 0; tradingOffer < 25 && tradingOffer < merchantOffers.size(); ++tradingOffer) {
                MerchantOffer merchantOffer = (MerchantOffer)merchantOffers.get(tradingOffer);
                this.tradingContainer.m_6836_(tradingOffer * 3, merchantOffer.m_45352_());
                this.tradingContainer.m_6836_(tradingOffer * 3 + 1, merchantOffer.m_45364_());
                this.tradingContainer.m_6836_(tradingOffer * 3 + 2, merchantOffer.m_45368_());
            }
        }
        int tradingPage = this.getPageIndex();
        int slotPositionX = 30;
        int slotPositionY = 60;
        for (int tradingOffer = tradingPage * 5; tradingOffer < (tradingPage + 1) * 5 && tradingOffer < 25; ++tradingOffer) {
            this.m_38897_(new ItemASlot(this, tradingContainer, tradingOffer * 3, slotPositionX, slotPositionY));
            this.m_38897_(new ItemBSlot(this, tradingContainer, tradingOffer * 3 + 1, slotPositionX + 18 + 18, slotPositionY));
            this.m_38897_(new ItemResultSlot(this, tradingContainer, tradingOffer * 3 + 2, slotPositionX + 82, slotPositionY));
            slotPositionY += 19;
        }
        int playerInventoryStartPositionY = 159;
        int playerInventoryStartPositionX = 80;
        for (int inventoryRow = 0; inventoryRow < 3; ++inventoryRow) {
            for (int inventoryColumn = 0; inventoryColumn < 9; ++inventoryColumn) {
                this.m_38897_(new Slot((Container)playerInventory, inventoryColumn + inventoryRow * 9 + 9, playerInventoryStartPositionX + inventoryColumn * 18, playerInventoryStartPositionY + inventoryRow * 18));
            }
        }
        int hotbarStartPositionY = 215;
        int hotbarStartPositionX = 80;
        for (int playerInventorySlot = 0; playerInventorySlot < 9; ++playerInventorySlot) {
            this.m_38897_(new Slot((Container)playerInventory, playerInventorySlot, hotbarStartPositionX + playerInventorySlot * 18, hotbarStartPositionY));
        }
    }

    public static MenuProvider getMenuProvider(final UUID uuid, final Entity entity, final int pageIndex) {
        return new MenuProvider(){

            public Component m_5446_() {
                return Component.m_237113_((String)("Advanced trades for " + entity.m_7755_().getString()));
            }

            public AbstractContainerMenu m_7208_(int windowId, Inventory inventory, Player serverPlayer) {
                return new AdvancedTradingConfigurationMenu(windowId, inventory, uuid, pageIndex);
            }
        };
    }

    @Override
    public void setTradingChanged() {
        if (this.level.f_46443_) {
            return;
        }
        this.getEasyNPC().getEasyNPCTradingData().setAdvancedTradingOffers(this.tradingContainer);
    }

    public int getMaxPages() {
        return 5;
    }
}

