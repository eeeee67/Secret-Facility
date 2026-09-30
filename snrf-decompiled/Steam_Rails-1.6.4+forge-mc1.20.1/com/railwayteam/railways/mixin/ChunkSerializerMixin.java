/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.level.chunk.storage.ChunkSerializer
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.base.datafixerapi.DataFixesInternals;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.chunk.storage.ChunkSerializer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value={ChunkSerializer.class})
public abstract class ChunkSerializerMixin {
    @ModifyVariable(method={"write"}, at=@At(value="INVOKE", target="Lnet/minecraft/nbt/CompoundTag;putInt(Ljava/lang/String;I)V", ordinal=0))
    private static CompoundTag addModDataVersions(CompoundTag compound) {
        return DataFixesInternals.get().addModDataVersions(compound);
    }
}

