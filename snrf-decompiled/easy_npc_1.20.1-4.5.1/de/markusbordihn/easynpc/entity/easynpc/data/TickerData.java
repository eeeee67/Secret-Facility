/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.PathfinderMob
 */
package de.markusbordihn.easynpc.entity.easynpc.data;

import de.markusbordihn.easynpc.data.ticker.TickerType;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import net.minecraft.world.entity.PathfinderMob;

public interface TickerData<T extends PathfinderMob>
extends EasyNPC<T> {
    public int getTicker(TickerType var1);

    public void setTicker(TickerType var1, int var2);

    default public void increaseTicker(TickerType tickerType) {
        this.increaseTicker(tickerType, 1);
    }

    default public boolean checkAndIncreaseTicker(TickerType tickerType, int value) {
        int tickerValue = this.getTicker(tickerType);
        if (tickerValue >= value) {
            return true;
        }
        this.increaseTicker(tickerType, tickerValue + 1);
        return false;
    }

    default public void resetTicker(TickerType tickerType) {
        this.setTicker(tickerType, 0);
    }

    default public void increaseTicker(TickerType tickerType, int value) {
        this.setTicker(tickerType, this.getTicker(tickerType) + value);
    }
}

