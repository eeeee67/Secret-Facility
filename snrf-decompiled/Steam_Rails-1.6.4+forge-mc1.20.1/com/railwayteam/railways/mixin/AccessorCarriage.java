/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.entity.Carriage
 *  net.minecraft.nbt.CompoundTag
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.railwayteam.railways.mixin;

import com.simibubi.create.content.trains.entity.Carriage;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={Carriage.class}, remap=false)
public interface AccessorCarriage {
    @Accessor
    public Map<Integer, CompoundTag> getSerialisedPassengers();
}

