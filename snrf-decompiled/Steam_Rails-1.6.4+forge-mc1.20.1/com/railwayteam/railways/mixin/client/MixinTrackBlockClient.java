/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.core.PartialModel
 *  com.jozufozu.flywheel.util.transform.TransformStack
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.simibubi.create.content.trains.track.BezierConnection
 *  com.simibubi.create.content.trains.track.BezierTrackPointLocation
 *  com.simibubi.create.content.trains.track.TrackBlock
 *  com.simibubi.create.content.trains.track.TrackBlockEntity
 *  com.simibubi.create.content.trains.track.TrackMaterial$TrackType
 *  com.simibubi.create.content.trains.track.TrackShape
 *  com.simibubi.create.content.trains.track.TrackTargetingBehaviour$RenderedTrackOverlayType
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction$AxisDirection
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package com.railwayteam.railways.mixin.client;

import com.jozufozu.flywheel.core.PartialModel;
import com.jozufozu.flywheel.util.transform.TransformStack;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.railwayteam.railways.content.custom_tracks.phantom.PhantomSpriteManager;
import com.railwayteam.railways.mixin_interfaces.IHasTrackCasing;
import com.railwayteam.railways.registry.CRBlockPartials;
import com.railwayteam.railways.registry.CRTrackMaterials;
import com.simibubi.create.content.trains.track.BezierConnection;
import com.simibubi.create.content.trains.track.BezierTrackPointLocation;
import com.simibubi.create.content.trains.track.TrackBlock;
import com.simibubi.create.content.trains.track.TrackBlockEntity;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.content.trains.track.TrackShape;
import com.simibubi.create.content.trains.track.TrackTargetingBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={TrackBlock.class})
public class MixinTrackBlockClient {
    @Inject(method={"prepareTrackOverlay"}, at={@At(value="INVOKE_ASSIGN", target="Lcom/jozufozu/flywheel/util/transform/TransformStack;translate(DDD)Ljava/lang/Object;", ordinal=0)}, locals=LocalCapture.CAPTURE_FAILSOFT, remap=false)
    private void bezierShiftTrackOverlay(BlockGetter world, BlockPos pos, BlockState state, BezierTrackPointLocation bezierPoint, Direction.AxisDirection direction, PoseStack ms, TrackTargetingBehaviour.RenderedTrackOverlayType type, CallbackInfoReturnable<PartialModel> cir, TransformStack msr, Vec3 axis, Vec3 diff, Vec3 normal, Vec3 offset, TrackBlockEntity trackTE, BezierConnection bc) {
        IHasTrackCasing casingBc = (IHasTrackCasing)bc;
        if (bc.getMaterial().trackType == CRTrackMaterials.CRTrackType.MONORAIL) {
            msr.translate(0.0, 0.875, 0.0);
            return;
        }
        if (casingBc.getTrackCasing() != null) {
            if (((BlockPos)bc.tePositions.getFirst()).m_123342_() == ((BlockPos)bc.tePositions.getSecond()).m_123342_()) {
                msr.translate(0.0, 0.0625, 0.0);
            } else if (!casingBc.isAlternate()) {
                msr.translate(0.0, 0.25, 0.0);
            }
        }
    }

    @Inject(method={"prepareTrackOverlay"}, at={@At(value="INVOKE", target="Lcom/simibubi/create/content/trains/track/TrackRenderer;getModelAngles(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;", remap=true)}, locals=LocalCapture.CAPTURE_FAILSOFT, remap=false)
    private void blockShiftTrackOverlay(BlockGetter world, BlockPos pos, BlockState state, BezierTrackPointLocation bezierPoint, Direction.AxisDirection direction, PoseStack ms, TrackTargetingBehaviour.RenderedTrackOverlayType type, CallbackInfoReturnable<PartialModel> cir, TransformStack msr) {
        BlockEntity blockEntity;
        Block block;
        if (bezierPoint == null && (block = state.m_60734_()) instanceof TrackBlock) {
            TrackBlock trackBlock = (TrackBlock)block;
            if (trackBlock.getMaterial().trackType == CRTrackMaterials.CRTrackType.MONORAIL) {
                msr.translate(0.0, 0.875, 0.0);
                return;
            }
        }
        if (bezierPoint == null && (blockEntity = world.m_7702_(pos)) instanceof TrackBlockEntity) {
            TrackBlockEntity trackTE = (TrackBlockEntity)blockEntity;
            blockEntity = state.m_60734_();
            if (blockEntity instanceof TrackBlock) {
                TrackBlock trackBlock = (TrackBlock)blockEntity;
                IHasTrackCasing casingTE = (IHasTrackCasing)trackTE;
                TrackShape shape = (TrackShape)state.m_61143_((Property)TrackBlock.SHAPE);
                if (casingTE.getTrackCasing() != null) {
                    CRBlockPartials.TrackCasingSpec spec = CRBlockPartials.TRACK_CASINGS.get(shape);
                    TrackMaterial.TrackType trackType = trackBlock.getMaterial().trackType;
                    if (spec != null) {
                        msr.translate(spec.getXShift(trackType), (double)((float)(spec.getTopSurfacePixelHeight(trackType, casingTE.isAlternate()) - 2) / 16.0f), spec.getZShift(trackType));
                    }
                }
            }
        }
    }

    @Inject(method={"prepareTrackOverlay"}, at={@At(value="INVOKE", target="Lnet/minecraft/util/Mth;floor(D)I")}, cancellable=true)
    private void skipInvisiblePhantoms(BlockGetter world, BlockPos pos, BlockState state, BezierTrackPointLocation bezierPoint, Direction.AxisDirection direction, PoseStack ms, TrackTargetingBehaviour.RenderedTrackOverlayType type, CallbackInfoReturnable<PartialModel> cir, @Local BezierConnection bc) {
        if (bc.getMaterial() == CRTrackMaterials.PHANTOM && !PhantomSpriteManager.isVisible()) {
            cir.setReturnValue(null);
        }
    }
}

