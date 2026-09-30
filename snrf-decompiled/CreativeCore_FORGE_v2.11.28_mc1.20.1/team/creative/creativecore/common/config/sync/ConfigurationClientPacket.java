/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.player.Player
 */
package team.creative.creativecore.common.config.sync;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import team.creative.creativecore.CreativeCore;
import team.creative.creativecore.Side;
import team.creative.creativecore.common.config.event.ConfigEventHandler;
import team.creative.creativecore.common.config.holder.ConfigKey;
import team.creative.creativecore.common.config.holder.CreativeConfigRegistry;
import team.creative.creativecore.common.config.holder.ICreativeConfigHolder;
import team.creative.creativecore.common.config.sync.ConfigurationPacket;
import team.creative.creativecore.common.network.CreativePacket;
import team.creative.creativecore.common.util.type.tree.CheckTree;

public class ConfigurationClientPacket
extends CreativePacket {
    public String[] path;
    public List<String> enabled;

    public ConfigurationClientPacket(ICreativeConfigHolder holder, CheckTree<ConfigKey> tree) {
        this.path = holder.path();
        this.enabled = this.buildClientFieldList(tree.root, new ArrayList<String>());
    }

    public ConfigurationClientPacket(ICreativeConfigHolder holder) {
        this.path = holder.path();
        this.enabled = ConfigEventHandler.loadClientFieldList(holder);
    }

    public List<String> buildClientFieldList(CheckTree.CheckTreeEntry entry, List<String> list) {
        if (entry.isEnabled() && entry.content != null) {
            Object path = entry.parent != null && entry.parent.content != null ? String.join((CharSequence)".", ((ICreativeConfigHolder)((ConfigKey)entry.parent.content).get()).path()) + "." : "";
            list.add((String)path + ((ConfigKey)entry.content).name);
            return list;
        }
        if (entry.children != null) {
            for (CheckTree.CheckTreeEntry child : entry.children) {
                this.buildClientFieldList(child, list);
            }
        }
        return list;
    }

    public ConfigurationClientPacket() {
    }

    public ICreativeConfigHolder run() {
        ICreativeConfigHolder holder = CreativeConfigRegistry.ROOT.followPath(this.path);
        if (holder != null) {
            ConfigEventHandler.saveClientFieldList(holder, this.enabled);
        }
        return holder;
    }

    @Override
    public void executeClient(Player player) {
        this.run();
        ConfigurationPacket.updateGui(player);
    }

    @Override
    public void executeServer(ServerPlayer player) {
        CreativeCore.NETWORK.sendToClientAll(player.m_20194_(), new ConfigurationClientPacket(this.run()));
        CreativeCore.CONFIG_HANDLER.saveClientFields();
        CreativeCore.CONFIG_HANDLER.save(Side.SERVER);
    }
}

