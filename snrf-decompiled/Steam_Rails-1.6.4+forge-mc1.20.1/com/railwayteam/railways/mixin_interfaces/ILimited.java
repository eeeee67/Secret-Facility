/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.station.StationEditPacket
 *  net.minecraft.core.BlockPos
 */
package com.railwayteam.railways.mixin_interfaces;

import com.simibubi.create.content.trains.station.StationEditPacket;
import net.minecraft.core.BlockPos;

public interface ILimited {
    public void setLimitEnabled(boolean var1);

    public boolean isLimitEnabled();

    public static StationEditPacket makeLimitEnabledPacket(BlockPos pos, boolean limitEnabled) {
        StationEditPacket packet = new StationEditPacket(pos);
        ((ILimited)packet).setLimitEnabled(limitEnabled);
        return packet;
    }
}

