/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.MountedFluidStorage
 *  com.simibubi.create.foundation.fluid.CombinedTankWrapper
 *  net.minecraft.core.BlockPos
 */
package com.railwayteam.railways.mixin_interfaces;

import com.simibubi.create.content.contraptions.MountedFluidStorage;
import com.simibubi.create.foundation.fluid.CombinedTankWrapper;
import java.util.Map;
import net.minecraft.core.BlockPos;

public interface IFuelInventory {
    public void railways$setFuelFluids(CombinedTankWrapper var1);

    public CombinedTankWrapper railways$getFuelFluids();

    public void railways$setFluidFuelStorage(Map<BlockPos, MountedFluidStorage> var1);

    public Map<BlockPos, MountedFluidStorage> railways$getFluidFuelStorage();
}

