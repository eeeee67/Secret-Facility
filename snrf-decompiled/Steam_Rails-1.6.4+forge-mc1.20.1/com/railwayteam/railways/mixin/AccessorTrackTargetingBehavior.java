/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.signal.TrackEdgePoint
 *  com.simibubi.create.content.trains.track.BezierTrackPointLocation
 *  com.simibubi.create.content.trains.track.TrackTargetingBehaviour
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction$AxisDirection
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.railwayteam.railways.mixin;

import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import com.simibubi.create.content.trains.track.BezierTrackPointLocation;
import com.simibubi.create.content.trains.track.TrackTargetingBehaviour;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={TrackTargetingBehaviour.class}, remap=false)
public interface AccessorTrackTargetingBehavior {
    @Accessor
    public UUID getId();

    @Accessor
    public void setId(UUID var1);

    @Accessor
    public BlockPos getTargetTrack();

    @Accessor
    public void setTargetTrack(BlockPos var1);

    @Accessor
    public boolean isOrthogonal();

    @Accessor
    public void setOrthogonal(boolean var1);

    @Accessor
    public Direction.AxisDirection getTargetDirection();

    @Accessor
    public void setTargetDirection(Direction.AxisDirection var1);

    @Accessor
    public Vec3 getRotatedDirection();

    @Accessor
    public void setRotatedDirection(Vec3 var1);

    @Accessor
    public Vec3 getPrevDirection();

    @Accessor
    public void setPrevDirection(Vec3 var1);

    @Accessor
    public CompoundTag getMigrationData();

    @Accessor
    public void setMigrationData(CompoundTag var1);

    @Accessor
    public BezierTrackPointLocation getTargetBezier();

    @Accessor
    public void setTargetBezier(BezierTrackPointLocation var1);

    @Accessor
    public void setEdgePoint(TrackEdgePoint var1);
}

