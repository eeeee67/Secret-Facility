/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  org.jetbrains.annotations.Nullable
 */
package team.creative.creativecore.common.util.inventory;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import team.creative.creativecore.CreativeCore;
import team.creative.creativecore.common.gui.packet.ImmediateItemStackPacket;
import team.creative.creativecore.common.network.CreativePacket;

public class ContainerSlotView {
    public static final ContainerSlotView EMPTY = new ContainerSlotView(null, null, 0){

        @Override
        public ItemStack get() {
            return ItemStack.f_41583_;
        }

        @Override
        public void set(ItemStack stack) {
        }

        @Override
        public void changed() {
        }
    };
    public final Player player;
    public final Container container;
    public final int index;

    public static ContainerSlotView mainHand(Player player) {
        return new ContainerSlotView(player, (Container)player.m_150109_(), player.m_150109_().f_35977_);
    }

    public static ContainerSlotView offHand(Player player) {
        return new ContainerSlotView(player, (Container)player.m_150109_(), 40);
    }

    public ContainerSlotView(@Nullable Player player, Container container, int index) {
        this.player = player;
        this.container = container;
        this.index = index;
    }

    public ItemStack get() {
        return this.container.m_8020_(this.index);
    }

    public void set(ItemStack stack) {
        this.container.m_6836_(this.index, stack);
        this.changed();
    }

    public void changed() {
        Player player;
        this.container.m_6596_();
        if (this.player != null && (player = this.player) instanceof ServerPlayer) {
            ServerPlayer s = (ServerPlayer)player;
            CreativeCore.NETWORK.sendToClient((CreativePacket)new ImmediateItemStackPacket(this), s);
        }
    }
}

