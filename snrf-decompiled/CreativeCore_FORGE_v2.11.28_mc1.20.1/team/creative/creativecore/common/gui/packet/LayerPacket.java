/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.player.Player
 */
package team.creative.creativecore.common.gui.packet;

import net.minecraft.client.Minecraft;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import team.creative.creativecore.common.gui.integration.IGuiIntegratedParent;
import team.creative.creativecore.common.network.CreativePacket;

public abstract class LayerPacket
extends CreativePacket {
    @Override
    public void executeClient(Player player) {
        if (player != null && player.f_36096_ instanceof IGuiIntegratedParent) {
            this.execute(player, (IGuiIntegratedParent)player.f_36096_);
        } else if (Minecraft.m_91087_().f_91080_ instanceof IGuiIntegratedParent) {
            this.execute(player, (IGuiIntegratedParent)Minecraft.m_91087_().f_91080_);
        }
    }

    @Override
    public void executeServer(ServerPlayer player) {
        if (player.f_36096_ instanceof IGuiIntegratedParent) {
            this.execute((Player)player, (IGuiIntegratedParent)player.f_36096_);
        }
    }

    public abstract void execute(Player var1, IGuiIntegratedParent var2);
}

