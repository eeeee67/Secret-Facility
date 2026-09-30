/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.bogey.AbstractBogeyBlock
 *  com.simibubi.create.content.trains.entity.CarriageBogey
 */
package com.railwayteam.railways.mixin_interfaces;

import com.railwayteam.railways.mixin.AccessorCarriageBogey;
import com.simibubi.create.content.trains.bogey.AbstractBogeyBlock;
import com.simibubi.create.content.trains.entity.CarriageBogey;
import java.util.function.Supplier;

public interface CarriageBogeyUtils {
    public static AbstractBogeyBlock<?> getType(CarriageBogey bogey) {
        Supplier<Supplier> supplier = () -> () -> ((AccessorCarriageBogey)bogey).getType();
        return (AbstractBogeyBlock)supplier.get().get();
    }
}

