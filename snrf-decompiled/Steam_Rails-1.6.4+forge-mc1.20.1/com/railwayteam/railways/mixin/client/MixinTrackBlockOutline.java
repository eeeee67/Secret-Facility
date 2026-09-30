/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.content.trains.track.BezierConnection
 *  com.simibubi.create.content.trains.track.TrackBlock
 *  com.simibubi.create.content.trains.track.TrackBlockOutline
 *  com.simibubi.create.content.trains.track.TrackMaterial
 *  com.simibubi.create.foundation.utility.VoxelShaper
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package com.railwayteam.railways.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.railwayteam.railways.content.custom_tracks.generic_crossing.GenericCrossingBlock;
import com.railwayteam.railways.content.custom_tracks.monorail.CustomTrackBlockOutline;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.trains.track.BezierConnection;
import com.simibubi.create.content.trains.track.TrackBlock;
import com.simibubi.create.content.trains.track.TrackBlockOutline;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.foundation.utility.VoxelShaper;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={TrackBlockOutline.class}, remap=false)
public abstract class MixinTrackBlockOutline {
    @Unique
    private static TrackMaterial railways$resultMaterial;
    private static TrackMaterial railways$walkingMaterial;

    @Redirect(method={"pickCurves"}, at=@At(value="INVOKE", target="Lcom/simibubi/create/foundation/utility/VoxelShaper;get(Lnet/minecraft/core/Direction;)Lnet/minecraft/world/phys/shapes/VoxelShape;", remap=true))
    private static VoxelShape pickWithCorrectShape(VoxelShaper instance, Direction direction, @Local BezierConnection bc) {
        return CustomTrackBlockOutline.convert(instance.get(direction), bc.getMaterial());
    }

    @ModifyVariable(method={"pickCurves"}, at=@At(value="INVOKE", target="Lcom/simibubi/create/content/trains/track/BezierTrackPointLocation;<init>(Lnet/minecraft/core/BlockPos;I)V", remap=true))
    private static BezierConnection railways$grabResultMonorailState(BezierConnection bc) {
        railways$resultMaterial = bc.getMaterial();
        return bc;
    }

    @ModifyArg(method={"drawCurveSelection"}, at=@At(value="INVOKE", target="Lcom/simibubi/create/content/trains/track/TrackBlockOutline;renderShape(Lnet/minecraft/world/phys/shapes/VoxelShape;Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Ljava/lang/Boolean;)V", remap=true))
    private static VoxelShape railways$renderCurvedMonorailShape(VoxelShape shape) {
        return CustomTrackBlockOutline.convert(shape, railways$resultMaterial);
    }

    @ModifyVariable(method={"drawCustomBlockSelection"}, at=@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", remap=true))
    private static BlockState railways$grabMonorailState(BlockState state) {
        TrackMaterial trackMaterial;
        Block block = state.m_60734_();
        if (block instanceof TrackBlock) {
            TrackBlock trackBlock = (TrackBlock)block;
            trackMaterial = trackBlock.getMaterial();
        } else {
            trackMaterial = TrackMaterial.ANDESITE;
        }
        railways$walkingMaterial = trackMaterial;
        return state;
    }

    @ModifyArg(method={"walkShapes"}, at=@At(value="INVOKE", target="Ljava/util/function/Consumer;accept(Ljava/lang/Object;)V"))
    private static Object railways$renderMonorailBlockShape(Object o) {
        return CustomTrackBlockOutline.convert(o, railways$walkingMaterial);
    }

    @WrapOperation(method={"drawCustomBlockSelection"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/block/state/BlockState;getBlock()Lnet/minecraft/world/level/block/Block;", remap=true)})
    private static Block genericCrossingsAreCustom(BlockState instance, Operation<Block> originalOperation) {
        Block original = (Block)originalOperation.call(new Object[]{instance});
        if (original instanceof GenericCrossingBlock) {
            return (Block)AllBlocks.TRACK.get();
        }
        return original;
    }
}

