/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.entity.Train
 *  com.simibubi.create.content.trains.entity.Train$Penalties
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.railwayteam.railways.mixin;

import com.simibubi.create.content.trains.entity.Train;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={Train.class})
public interface AccessorTrain {
    @Accessor(value="stress", remap=false)
    public double[] railways$getStress();

    @Accessor(value="stress", remap=false)
    public void railways$setStress(double[] var1);

    @Mixin(value={Train.Penalties.class}, remap=false)
    public static interface AccessorPenalties {
        @Accessor(value="RED_SIGNAL")
        public static int railways$getRedSignal() {
            throw new AssertionError();
        }

        @Accessor(value="REDSTONE_RED_SIGNAL")
        public static int railways$getRedstoneRedSignal() {
            throw new AssertionError();
        }

        @Accessor(value="STATION_WITH_TRAIN")
        public static int railways$getStationWithTrain() {
            throw new AssertionError();
        }

        @Accessor(value="STATION")
        public static int railways$getStation() {
            throw new AssertionError();
        }
    }
}

