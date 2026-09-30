/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.graph.DimensionPalette
 *  com.simibubi.create.content.trains.graph.EdgePointType
 *  com.simibubi.create.content.trains.signal.TrackEdgePoint
 *  com.simibubi.create.content.trains.track.TrackTargetingBehaviour
 *  com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.LevelAccessor
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.content.coupling.coupler.SecondaryTrackTargetingBehaviour;
import com.railwayteam.railways.registry.CREdgePointTypes;
import com.simibubi.create.content.trains.graph.DimensionPalette;
import com.simibubi.create.content.trains.graph.EdgePointType;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import com.simibubi.create.content.trains.track.TrackTargetingBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={TrackEdgePoint.class}, remap=false)
public abstract class MixinTrackEdgePoint {
    @Shadow
    public abstract void write(CompoundTag var1, DimensionPalette var2);

    @Shadow
    public abstract EdgePointType<?> getType();

    @Inject(method={"invalidateAt"}, at={@At(value="RETURN")})
    private void invalidateSecondaryEdgePoint(LevelAccessor level, BlockPos tilePos, CallbackInfo ci) {
        TrackTargetingBehaviour behaviour = (TrackTargetingBehaviour)BlockEntityBehaviour.get((BlockGetter)level, (BlockPos)tilePos, SecondaryTrackTargetingBehaviour.TYPE);
        if (behaviour == null) {
            return;
        }
        CompoundTag migrationData = new CompoundTag();
        DimensionPalette dimensions = new DimensionPalette();
        this.write(migrationData, dimensions);
        dimensions.write(migrationData);
        behaviour.invalidateEdgePoint(migrationData);
    }

    @Inject(method={"canCoexistWith"}, at={@At(value="RETURN")}, cancellable=true)
    private void couplerCoExistWithEverything(EdgePointType<?> otherType, boolean front, CallbackInfoReturnable<Boolean> cir) {
        if (this.getType() == CREdgePointTypes.COUPLER || otherType == CREdgePointTypes.COUPLER || this.getType() == CREdgePointTypes.SWITCH || otherType == CREdgePointTypes.SWITCH) {
            cir.setReturnValue((Object)true);
        }
    }
}

