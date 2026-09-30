/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.graph.EdgePointType
 *  com.simibubi.create.content.trains.graph.TrackGraphLocation
 *  com.simibubi.create.content.trains.track.BezierTrackPointLocation
 *  com.simibubi.create.content.trains.track.TrackBlock
 *  com.simibubi.create.content.trains.track.TrackShape
 *  com.simibubi.create.content.trains.track.TrackTargetingBlockItem
 *  com.simibubi.create.content.trains.track.TrackTargetingBlockItem$OverlapResult
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.gen.Invoker
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.config.CRConfigs;
import com.railwayteam.railways.registry.CREdgePointTypes;
import com.simibubi.create.content.trains.graph.EdgePointType;
import com.simibubi.create.content.trains.graph.TrackGraphLocation;
import com.simibubi.create.content.trains.track.BezierTrackPointLocation;
import com.simibubi.create.content.trains.track.TrackBlock;
import com.simibubi.create.content.trains.track.TrackShape;
import com.simibubi.create.content.trains.track.TrackTargetingBlockItem;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.properties.Property;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={TrackTargetingBlockItem.class}, remap=false)
public class MixinTrackTargetingBlockItem {
    @Shadow
    private EdgePointType<?> type;
    private static final List<TrackShape> acceptableShapes = List.of(TrackShape.XO, TrackShape.ZO, TrackShape.PD, TrackShape.ND, TrackShape.AN, TrackShape.AS, TrackShape.AE, TrackShape.AW);

    @Redirect(method={"useOn"}, at=@At(value="INVOKE", target="Lnet/minecraft/core/BlockPos;closerThan(Lnet/minecraft/core/Vec3i;D)Z", remap=true), remap=true)
    private boolean changeCloserThan(BlockPos instance, Vec3i vec3i, double v) {
        if (this.type == CREdgePointTypes.SWITCH) {
            return instance.m_123314_(vec3i, (double)((Integer)CRConfigs.server().switchPlacementRange.get()).intValue());
        }
        return instance.m_123314_(vec3i, v);
    }

    @Inject(method={"withGraphLocation"}, at={@At(value="INVOKE", target="Lcom/simibubi/create/content/trains/track/ITrackBlock;getTrackAxes(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Ljava/util/List;", remap=true)}, cancellable=true)
    private static void checkGraphLocation(Level level, BlockPos pos, boolean front, BezierTrackPointLocation targetBezier, EdgePointType<?> type, BiConsumer<TrackTargetingBlockItem.OverlapResult, TrackGraphLocation> callback, CallbackInfo ci) {
        TrackShape shape;
        if (type != CREdgePointTypes.COUPLER && type != CREdgePointTypes.SWITCH) {
            return;
        }
        TrackTargetingBlockItem.OverlapResult NOT_STRAIGHT = TrackTargetingBlockItem.OverlapResult.valueOf((String)"NOT_STRAIGHT");
        if (targetBezier != null) {
            callback.accept(NOT_STRAIGHT, null);
            ci.cancel();
        }
        if (!acceptableShapes.contains(shape = (TrackShape)level.m_8055_(pos).m_61143_((Property)TrackBlock.SHAPE)) || type == CREdgePointTypes.SWITCH && shape.getAxes().stream().anyMatch(v -> v.f_82480_ > 0.0)) {
            callback.accept(NOT_STRAIGHT, null);
            ci.cancel();
        }
    }

    @Mixin(value={TrackTargetingBlockItem.OverlapResult.class}, remap=false)
    public static class MixinOverlapResult {
        @Shadow
        @Final
        @Mutable
        private static TrackTargetingBlockItem.OverlapResult[] $VALUES;

        @Invoker(value="<init>")
        public static TrackTargetingBlockItem.OverlapResult railways$createType(String internalName, int ordinal, String feedback) {
            throw new AssertionError();
        }

        @Inject(method={"<clinit>"}, at={@At(value="TAIL")})
        private static void railways$addTypes(CallbackInfo ci) {
            ArrayList<TrackTargetingBlockItem.OverlapResult> types = new ArrayList<TrackTargetingBlockItem.OverlapResult>(List.of($VALUES));
            types.add(MixinOverlapResult.railways$createType("NOT_STRAIGHT", $VALUES.length, "track_target.not_straight"));
            $VALUES = (TrackTargetingBlockItem.OverlapResult[])types.toArray(TrackTargetingBlockItem.OverlapResult[]::new);
        }
    }
}

