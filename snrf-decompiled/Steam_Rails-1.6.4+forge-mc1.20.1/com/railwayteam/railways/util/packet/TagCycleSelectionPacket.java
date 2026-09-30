/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.item.Item
 */
package com.railwayteam.railways.util.packet;

import com.railwayteam.railways.content.cycle_menu.TagCycleHandlerServer;
import com.railwayteam.railways.multiloader.C2SPacket;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;

public class TagCycleSelectionPacket
implements C2SPacket {
    final Item target;

    public TagCycleSelectionPacket(Item target) {
        this.target = target;
    }

    public TagCycleSelectionPacket(FriendlyByteBuf buf) {
        this.target = (Item)BuiltInRegistries.f_257033_.m_7745_(buf.m_130281_());
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.m_130085_(BuiltInRegistries.f_257033_.m_7981_((Object)this.target));
    }

    @Override
    public void handle(ServerPlayer sender) {
        TagCycleHandlerServer.select(sender, this.target);
    }
}

