/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.simibubi.create.content.trains.bogey.BogeyBlockEntityRenderer
 *  com.simibubi.create.content.trains.bogey.StandardBogeyBlockEntity
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.railwayteam.railways.content.coupling.VirtualCouplerRendering;
import com.railwayteam.railways.mixin_interfaces.IStandardBogeyTEVirtualCoupling;
import com.simibubi.create.content.trains.bogey.BogeyBlockEntityRenderer;
import com.simibubi.create.content.trains.bogey.StandardBogeyBlockEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={BogeyBlockEntityRenderer.class}, remap=false)
public class MixinBogeyBlockEntityRenderer {
    @Inject(method={"renderSafe"}, at={@At(value="RETURN")}, remap=false)
    private <T extends BlockEntity> void railways$renderVirtualCoupling(T te, float partialTicks, PoseStack ms, MultiBufferSource buffer, int light, int overlay, CallbackInfo ci) {
        if (te instanceof StandardBogeyBlockEntity) {
            IStandardBogeyTEVirtualCoupling virtualCoupling;
            double couplingDistance;
            StandardBogeyBlockEntity sbte = (StandardBogeyBlockEntity)te;
            if (te instanceof IStandardBogeyTEVirtualCoupling && (couplingDistance = (virtualCoupling = (IStandardBogeyTEVirtualCoupling)te).getCouplingDistance()) > 0.0) {
                VirtualCouplerRendering.renderCoupler(virtualCoupling.getCouplingDirection(), couplingDistance, virtualCoupling.getFront(), partialTicks, ms, buffer, light, overlay, sbte);
            }
        }
    }
}

