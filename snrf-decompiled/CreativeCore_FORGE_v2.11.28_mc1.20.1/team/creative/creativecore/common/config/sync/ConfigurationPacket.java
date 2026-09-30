/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.player.Player
 */
package team.creative.creativecore.common.config.sync;

import com.google.gson.JsonObject;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import team.creative.creativecore.Side;
import team.creative.creativecore.common.config.gui.ClientSyncGuiLayer;
import team.creative.creativecore.common.config.gui.ConfigGuiLayer;
import team.creative.creativecore.common.config.holder.CreativeConfigRegistry;
import team.creative.creativecore.common.config.holder.ICreativeConfigHolder;
import team.creative.creativecore.common.gui.GuiLayer;
import team.creative.creativecore.common.gui.integration.IGuiIntegratedParent;
import team.creative.creativecore.common.network.CreativePacket;

public class ConfigurationPacket
extends CreativePacket {
    public String[] path;
    public JsonObject json;
    public boolean ignoreRestart;

    public ConfigurationPacket(ICreativeConfigHolder holder, boolean ignoreRestart) {
        this.path = holder.path();
        this.json = holder.save(false, ignoreRestart, Side.SERVER);
        this.ignoreRestart = ignoreRestart;
    }

    public ConfigurationPacket() {
    }

    @Override
    public void executeClient(Player player) {
        ICreativeConfigHolder holder = CreativeConfigRegistry.ROOT.followPath(this.path);
        if (holder != null) {
            holder.load(true, this.ignoreRestart, this.json, Side.SERVER);
        }
        ConfigurationPacket.updateGui(player);
    }

    @Override
    public void executeServer(ServerPlayer player) {
    }

    public static void updateGui(Player player) {
        if (player != null && player.f_36096_ instanceof IGuiIntegratedParent && (((IGuiIntegratedParent)player.f_36096_).isOpen(ConfigGuiLayer.class) || ((IGuiIntegratedParent)player.f_36096_).isOpen(ClientSyncGuiLayer.class))) {
            for (GuiLayer layer : ((IGuiIntegratedParent)player.f_36096_).getLayers()) {
                if (layer instanceof ConfigGuiLayer) {
                    ((ConfigGuiLayer)layer).ROOT = new JsonObject();
                    ((ConfigGuiLayer)layer).loadHolder(((ConfigGuiLayer)layer).holder);
                    continue;
                }
                if (!(layer instanceof ClientSyncGuiLayer)) continue;
                ((ClientSyncGuiLayer)layer).tree.reload();
                ((ClientSyncGuiLayer)layer).load(((ClientSyncGuiLayer)layer).currentView);
            }
        }
    }
}

