/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin.conductor_possession;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.railwayteam.railways.config.CRConfigs;
import com.railwayteam.railways.content.conductor.ClientHandler;
import com.railwayteam.railways.content.conductor.ConductorEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={GameRenderer.class})
public abstract class MixinGameRenderer {
    @Shadow
    @Final
    private Minecraft f_109059_;

    @Shadow
    protected abstract void m_109128_(ResourceLocation var1);

    @Inject(method={"bobView"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$bobView(PoseStack matrixStack, float partialTicks, CallbackInfo ci) {
        Entity entity = this.f_109059_.m_91288_();
        if (!(entity instanceof ConductorEntity)) {
            return;
        }
        ConductorEntity conductor = (ConductorEntity)entity;
        float f = conductor.f_19787_ - conductor.f_19867_;
        float g = -(conductor.f_19787_ + f * partialTicks);
        float h = Mth.m_14179_((float)partialTicks, (float)conductor.oBob, (float)conductor.bob);
        matrixStack.m_85837_((double)(Mth.m_14031_((float)(g * (float)Math.PI)) * h * 0.5f), (double)(-Math.abs(Mth.m_14089_((float)(g * (float)Math.PI)) * h)), 0.0);
        matrixStack.m_252781_(Axis.f_252403_.m_252977_(Mth.m_14031_((float)(g * (float)Math.PI)) * h * 3.0f));
        matrixStack.m_252781_(Axis.f_252529_.m_252977_(Math.abs(Mth.m_14089_((float)(g * (float)Math.PI - 0.2f)) * h) * 5.0f));
        ci.cancel();
    }

    @Inject(method={"checkEntityPostEffect"}, at={@At(value="RETURN")})
    private void railways$checkEntityPostEffect(Entity entity, CallbackInfo ci) {
        if (entity instanceof ConductorEntity && ((Boolean)CRConfigs.client().useConductorSpyShader.get()).booleanValue()) {
            this.m_109128_(new ResourceLocation("shaders/post/scan_pincushion.json"));
        }
    }

    @Inject(method={"shouldRenderBlockOutline"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$shouldRenderBlockOutline(CallbackInfoReturnable<Boolean> cir) {
        if (ClientHandler.isPlayerMountedOnCamera()) {
            boolean flag = !this.f_109059_.f_91066_.f_92062_;
            HitResult hitresult = this.f_109059_.f_91077_;
            if (hitresult != null && hitresult.m_6662_() == HitResult.Type.BLOCK && this.f_109059_.f_91073_ != null && hitresult instanceof BlockHitResult) {
                BlockHitResult blockHitResult = (BlockHitResult)hitresult;
                flag &= ConductorEntity.canSpyInteract(this.f_109059_.f_91073_.m_8055_(blockHitResult.m_82425_()));
            } else {
                flag = false;
            }
            cir.setReturnValue((Object)flag);
        }
    }
}

