/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.core.PartialModel
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.simibubi.create.AllPartialModels
 *  com.simibubi.create.foundation.render.CachedBufferer
 *  com.simibubi.create.foundation.render.SuperByteBuffer
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.jetbrains.annotations.NotNull
 */
package com.railwayteam.railways.content.conductor;

import com.jozufozu.flywheel.core.PartialModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.content.conductor.ConductorEntityModel;
import com.railwayteam.railways.registry.CRBlockPartials;
import com.simibubi.create.AllPartialModels;
import com.simibubi.create.foundation.render.CachedBufferer;
import com.simibubi.create.foundation.render.SuperByteBuffer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(value=Dist.CLIENT)
public class ConductorRemoteLayer<T extends ConductorEntity, M extends ConductorEntityModel<T>>
extends RenderLayer<T, M> {
    public ConductorRemoteLayer(RenderLayerParent<T, M> pRenderer) {
        super(pRenderer);
    }

    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T conductorEntity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (((ConductorEntity)((Object)conductorEntity)).getJob() == ConductorEntity.Job.REMOTE_CONTROL) {
            poseStack.m_85836_();
            ((ConductorEntityModel)this.m_117386_()).m_5585_().m_104299_(poseStack);
            ((SuperByteBuffer)((SuperByteBuffer)CachedBufferer.partial((PartialModel)CRBlockPartials.CONDUCTOR_ANTENNA, (BlockState)Blocks.f_50016_.m_49966_()).rotateX(180.0)).translate(0.1875, 0.21875, 0.0).rotateZ(-30.0)).light(packedLight).renderInto(poseStack, buffer.m_6299_(RenderType.m_110457_()));
            poseStack.m_85849_();
        } else if (((ConductorEntity)((Object)conductorEntity)).getJob() == ConductorEntity.Job.SPY) {
            poseStack.m_85836_();
            ((ConductorEntityModel)this.m_117386_()).m_5585_().m_104299_(poseStack);
            ((SuperByteBuffer)CachedBufferer.partial((PartialModel)AllPartialModels.BLAZE_GOGGLES, (BlockState)Blocks.f_50016_.m_49966_()).rotateZ(180.0)).translate(-0.5, 0.125, -0.5).light(packedLight).renderInto(poseStack, buffer.m_6299_(RenderType.m_110457_()));
            poseStack.m_85849_();
        }
    }
}

