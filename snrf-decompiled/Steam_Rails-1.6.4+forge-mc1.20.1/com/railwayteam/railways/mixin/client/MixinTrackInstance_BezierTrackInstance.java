/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.api.InstanceData
 *  com.jozufozu.flywheel.api.Material
 *  com.jozufozu.flywheel.core.Materials
 *  com.jozufozu.flywheel.core.materials.model.ModelData
 *  com.jozufozu.flywheel.util.transform.TransformStack
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.PoseStack$Pose
 *  com.simibubi.create.content.trains.track.BezierConnection
 *  com.simibubi.create.content.trains.track.BezierConnection$SegmentAngles
 *  com.simibubi.create.content.trains.track.TrackInstance
 *  com.simibubi.create.foundation.utility.Iterate
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin.client;

import com.jozufozu.flywheel.api.InstanceData;
import com.jozufozu.flywheel.api.Material;
import com.jozufozu.flywheel.core.Materials;
import com.jozufozu.flywheel.core.materials.model.ModelData;
import com.jozufozu.flywheel.util.transform.TransformStack;
import com.mojang.blaze3d.vertex.PoseStack;
import com.railwayteam.railways.mixin.client.AccessorInstance;
import com.railwayteam.railways.mixin_interfaces.IMonorailBezier;
import com.railwayteam.railways.registry.CRBlockPartials;
import com.railwayteam.railways.registry.CRTrackMaterials;
import com.simibubi.create.content.trains.track.BezierConnection;
import com.simibubi.create.content.trains.track.TrackInstance;
import com.simibubi.create.foundation.utility.Iterate;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@OnlyIn(value=Dist.CLIENT)
@Mixin(targets={"com.simibubi.create.content.trains.track.TrackInstance$BezierTrackInstance"}, remap=false)
public abstract class MixinTrackInstance_BezierTrackInstance {
    @Final
    @Shadow(remap=false)
    TrackInstance this$0;
    @Mutable
    @Shadow(remap=false)
    @Final
    private ModelData[] ties;
    @Shadow(remap=false)
    @Final
    @Mutable
    private ModelData[] right;
    @Shadow(remap=false)
    @Final
    @Mutable
    private ModelData[] left;
    @Shadow(remap=false)
    @Final
    @Mutable
    private BlockPos[] tiesLightPos;
    @Shadow(remap=false)
    @Final
    @Mutable
    private BlockPos[] leftLightPos;
    @Shadow(remap=false)
    @Final
    @Mutable
    private BlockPos[] rightLightPos;

    @Shadow(remap=false)
    abstract void updateLight();

    @Redirect(method={"<init>"}, at=@At(value="INVOKE", target="Lcom/simibubi/create/content/trains/track/BezierConnection;getSegmentCount()I"))
    private int messWithCtor(BezierConnection instance) {
        return instance.getMaterial().trackType == CRTrackMaterials.CRTrackType.MONORAIL ? 0 : instance.getSegmentCount();
    }

    @Redirect(method={"<init>"}, at=@At(value="INVOKE", target="Lcom/simibubi/create/content/trains/track/BezierConnection;getBakedSegments()[Lcom/simibubi/create/content/trains/track/BezierConnection$SegmentAngles;"))
    private BezierConnection.SegmentAngles[] messWithCtor2(BezierConnection instance) {
        return instance.getMaterial().trackType == CRTrackMaterials.CRTrackType.MONORAIL ? new BezierConnection.SegmentAngles[]{} : instance.getBakedSegments();
    }

    @Inject(method={"<init>"}, at={@At(value="RETURN")})
    private void addActualMonorail(TrackInstance trackInstance, BezierConnection bc, CallbackInfo ci) {
        if (bc.getMaterial().trackType == CRTrackMaterials.CRTrackType.MONORAIL) {
            BlockPos tePosition = (BlockPos)bc.tePositions.getFirst();
            PoseStack pose = new PoseStack();
            ((TransformStack)TransformStack.cast((PoseStack)pose).translate((Vec3i)this.this$0.getInstancePosition())).nudge((int)((BlockPos)bc.tePositions.getFirst()).m_121878_());
            BlockState air = Blocks.f_50016_.m_49966_();
            IMonorailBezier.MonorailAngles[] monorails = ((IMonorailBezier)bc).getBakedMonorails();
            Material mat = ((AccessorInstance)this.this$0).getMaterialManager().cutout(RenderType.m_110457_()).material(Materials.TRANSFORMED);
            this.right = new ModelData[monorails.length - 1];
            this.ties = new ModelData[monorails.length - 1];
            this.left = new ModelData[monorails.length - 1];
            this.tiesLightPos = new BlockPos[monorails.length - 1];
            this.leftLightPos = new BlockPos[monorails.length - 1];
            this.rightLightPos = new BlockPos[monorails.length - 1];
            ModelData[] top = this.right;
            ModelData[] middle = this.ties;
            ModelData[] bottom = this.left;
            BlockPos[] topLight = this.rightLightPos;
            BlockPos[] middleLight = this.tiesLightPos;
            BlockPos[] bottomLight = this.leftLightPos;
            mat.getModel(CRBlockPartials.MONORAIL_SEGMENT_TOP).createInstances((InstanceData[])top);
            mat.getModel(CRBlockPartials.MONORAIL_SEGMENT_MIDDLE).createInstances((InstanceData[])middle);
            mat.getModel(CRBlockPartials.MONORAIL_SEGMENT_BOTTOM).createInstances((InstanceData[])bottom);
            for (int i = 1; i < monorails.length; ++i) {
                IMonorailBezier.MonorailAngles segment = monorails[i];
                int modelIndex = i - 1;
                PoseStack.Pose beamTransform = segment.beam;
                middle[modelIndex].setTransform(pose).mulPose(beamTransform.m_252922_()).mulNormal(beamTransform.m_252943_());
                middleLight[modelIndex] = segment.lightPosition.m_121955_((Vec3i)tePosition);
                for (boolean isTop : Iterate.trueAndFalse) {
                    PoseStack.Pose beamCapTransform = (PoseStack.Pose)segment.beamCaps.get(isTop);
                    (isTop ? top : bottom)[modelIndex].setTransform(pose).mulPose(beamCapTransform.m_252922_()).mulNormal(beamCapTransform.m_252943_());
                    (isTop ? topLight : bottomLight)[modelIndex] = segment.lightPosition.m_121955_((Vec3i)tePosition);
                }
            }
            this.updateLight();
        }
    }
}

