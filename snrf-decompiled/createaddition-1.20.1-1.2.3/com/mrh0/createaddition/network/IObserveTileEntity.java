/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 */
package com.mrh0.createaddition.network;

import com.mrh0.createaddition.network.ObservePacket;
import net.minecraft.server.level.ServerPlayer;

public interface IObserveTileEntity {
    public void onObserved(ServerPlayer var1, ObservePacket var2);
}

