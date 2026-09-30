/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.player.Player
 */
package team.creative.creativecore.common.network;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import team.creative.creativecore.common.network.InvalidSideException;

public abstract class CreativePacket {
    public void execute(Player player) {
        if (player.m_9236_().f_46443_) {
            this.executeClient(player);
        } else {
            this.executeServer((ServerPlayer)player);
        }
    }

    public abstract void executeClient(Player var1);

    public abstract void executeServer(ServerPlayer var1);

    public void requiresClient(Player player) {
        if (!player.m_9236_().f_46443_) {
            throw new InvalidSideException(player);
        }
    }

    public void requiresServer(Player player) {
        if (player.m_9236_().f_46443_) {
            throw new InvalidSideException(player);
        }
    }
}

