/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.PlayerModel
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.entity.EntityRenderer
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.entity.LivingEntityRenderer
 *  net.minecraft.client.renderer.entity.player.PlayerRenderer
 *  net.minecraft.client.renderer.texture.OverlayTexture
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.animal.AbstractGolem
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.railwayteam.railways.compat.Mods;
import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.content.conductor.ConductorEntityModel;
import com.railwayteam.railways.content.conductor.ConductorRenderer;
import com.railwayteam.railways.mixin.client.AccessorEntity;
import com.railwayteam.railways.mixin.client.AccessorWalkAnimationState;
import com.railwayteam.railways.registry.CREntities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.AbstractGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={PlayerRenderer.class})
public abstract class MixinPlayerRenderer
extends LivingEntityRenderer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private ConductorEntity visualEntity;

    private MixinPlayerRenderer(EntityRendererProvider.Context context, PlayerModel<AbstractClientPlayer> model, float shadowRadius) {
        super(context, model, shadowRadius);
    }

    @Inject(method={"render(Lnet/minecraft/client/player/AbstractClientPlayer;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void renderConductorInstead(AbstractClientPlayer entity, float entityYaw, float partialTicks, PoseStack matrixStack, MultiBufferSource buffer, int packedLight, CallbackInfo ci) {
        if (!ConductorEntity.isPlayerDisguised((Player)entity)) {
            this.f_114477_ = 0.5f;
            return;
        }
        this.f_114477_ = 0.2f;
        Minecraft mc = Minecraft.m_91087_();
        if (entity.m_7578_() && mc.f_91066_.m_92176_().m_90612_() && Mods.FIGURA.isLoaded) {
            return;
        }
        ci.cancel();
        if (this.visualEntity == null) {
            this.visualEntity = new ConductorEntity((EntityType<? extends AbstractGolem>)((EntityType)CREntities.CONDUCTOR.get()), entity.f_19853_);
        }
        MixinPlayerRenderer.railways$transformVisualConductor(entity, this.visualEntity);
        this.visualEntity.visualBaseModel = (PlayerModel)this.m_7200_();
        this.visualEntity.visualBaseModel.f_102817_ = entity.m_6047_();
        this.visualEntity.visualBaseModel.f_102818_ = entity.m_20998_(partialTicks);
        this.visualEntity.visualBaseEntity = entity;
        Minecraft.m_91087_().m_91290_().m_114384_((Entity)this.visualEntity, 0.0, 0.0, 0.0, 0.0f, partialTicks, matrixStack, buffer, packedLight);
    }

    private static void railways$transformVisualConductor(AbstractClientPlayer player, ConductorEntity conductor) {
        conductor.f_19854_ = player.f_19854_;
        conductor.f_19855_ = player.f_19855_;
        conductor.f_19856_ = player.f_19856_;
        conductor.f_19790_ = player.f_19790_;
        conductor.f_19791_ = player.f_19791_;
        conductor.f_19792_ = player.f_19792_;
        conductor.f_19860_ = player.f_19860_;
        conductor.f_19859_ = player.f_19859_;
        ((AccessorEntity)((Object)conductor)).setXRot(player.m_146909_());
        ((AccessorEntity)((Object)conductor)).setYRot(player.m_146908_());
        conductor.f_20885_ = player.f_20885_;
        conductor.f_20883_ = player.f_20883_;
        conductor.f_20884_ = player.f_20884_;
        conductor.f_20886_ = player.f_20886_;
        ((AccessorWalkAnimationState)conductor.f_267362_).setPosition(player.f_267362_.m_267756_());
        conductor.f_267362_.m_267771_(player.f_267362_.m_267731_());
        ((AccessorWalkAnimationState)conductor.f_267362_).setSpeedOld(((AccessorWalkAnimationState)player.f_267362_).getSpeedOld());
        conductor.f_19797_ = player.f_19797_;
        conductor.m_6853_(player.m_20096_());
        conductor.m_8061_(EquipmentSlot.HEAD, player.m_6844_(EquipmentSlot.HEAD));
        ItemStack chest = player.m_6844_(EquipmentSlot.CHEST);
        if (chest.m_41720_() == Items.f_42741_) {
            conductor.m_8061_(EquipmentSlot.CHEST, chest);
        } else {
            conductor.m_8061_(EquipmentSlot.CHEST, ItemStack.f_41583_);
        }
        conductor.m_20115_(7, player.m_21255_());
    }

    @Inject(method={"renderRightHand"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$renderRightHand(PoseStack matrixStack, MultiBufferSource buffer, int combinedLight, AbstractClientPlayer player, CallbackInfo ci) {
        if (!ConductorEntity.isPlayerDisguised((Player)player)) {
            return;
        }
        ci.cancel();
        if (this.visualEntity == null) {
            this.visualEntity = new ConductorEntity((EntityType<? extends AbstractGolem>)((EntityType)CREntities.CONDUCTOR.get()), player.f_19853_);
        }
        MixinPlayerRenderer.railways$transformVisualConductor(player, this.visualEntity);
        this.visualEntity.visualBaseModel = (PlayerModel)this.m_7200_();
        this.visualEntity.visualBaseModel.f_102817_ = player.m_6047_();
        this.visualEntity.visualBaseModel.f_102818_ = player.m_20998_(0.0f);
        this.visualEntity.visualBaseEntity = player;
        EntityRenderer entityRenderer = Minecraft.m_91087_().m_91290_().m_114382_((Entity)this.visualEntity);
        if (entityRenderer instanceof ConductorRenderer) {
            ConductorRenderer conductorRenderer = (ConductorRenderer)entityRenderer;
            this.railways$renderHand(matrixStack, buffer, combinedLight, this.visualEntity, ((ConductorEntityModel)conductorRenderer.m_7200_()).f_102811_, this.visualEntity.visualBaseModel, (ConductorEntityModel)conductorRenderer.m_7200_(), conductorRenderer);
        }
    }

    @Inject(method={"renderLeftHand"}, at={@At(value="HEAD")}, cancellable=true)
    private void railways$renderLeftHand(PoseStack matrixStack, MultiBufferSource buffer, int combinedLight, AbstractClientPlayer player, CallbackInfo ci) {
        if (!ConductorEntity.isPlayerDisguised((Player)player)) {
            return;
        }
        ci.cancel();
        if (this.visualEntity == null) {
            this.visualEntity = new ConductorEntity((EntityType<? extends AbstractGolem>)((EntityType)CREntities.CONDUCTOR.get()), player.f_19853_);
        }
        MixinPlayerRenderer.railways$transformVisualConductor(player, this.visualEntity);
        this.visualEntity.visualBaseModel = (PlayerModel)this.m_7200_();
        this.visualEntity.visualBaseModel.f_102817_ = player.m_6047_();
        this.visualEntity.visualBaseModel.f_102818_ = player.m_20998_(0.0f);
        this.visualEntity.visualBaseEntity = player;
        EntityRenderer entityRenderer = Minecraft.m_91087_().m_91290_().m_114382_((Entity)this.visualEntity);
        if (entityRenderer instanceof ConductorRenderer) {
            ConductorRenderer conductorRenderer = (ConductorRenderer)entityRenderer;
            this.railways$renderHand(matrixStack, buffer, combinedLight, this.visualEntity, ((ConductorEntityModel)conductorRenderer.m_7200_()).f_102812_, this.visualEntity.visualBaseModel, (ConductorEntityModel)conductorRenderer.m_7200_(), conductorRenderer);
        }
    }

    private void railways$renderHand(PoseStack matrixStack, MultiBufferSource buffer, int combinedLight, ConductorEntity conductor, ModelPart rendererArm, PlayerModel<?> playermodel, ConductorEntityModel<ConductorEntity> conductorModel, ConductorRenderer conductorRenderer) {
        playermodel.f_102608_ = 0.0f;
        playermodel.f_102817_ = false;
        playermodel.f_102818_ = 0.0f;
        conductorModel.setupAnim(conductor, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        rendererArm.f_104203_ = 0.0f;
        matrixStack.m_85836_();
        matrixStack.m_85837_(0.0, -0.3, 0.0);
        rendererArm.m_104301_(matrixStack, buffer.m_6299_(RenderType.m_110446_((ResourceLocation)conductorRenderer.getTextureLocation(conductor))), combinedLight, OverlayTexture.f_118083_);
        matrixStack.m_85849_();
    }
}

