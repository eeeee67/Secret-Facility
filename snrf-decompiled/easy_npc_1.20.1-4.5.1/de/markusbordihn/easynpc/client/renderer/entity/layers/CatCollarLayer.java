/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.model.EntityModel
 *  net.minecraft.client.model.geom.EntityModelSet
 *  net.minecraft.client.model.geom.ModelLayers
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.DyeColor
 */
package de.markusbordihn.easynpc.client.renderer.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import de.markusbordihn.easynpc.client.model.standard.StandardCatModel;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.OwnerData;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.DyeColor;

public class CatCollarLayer<T extends LivingEntity, M extends StandardCatModel<T>>
extends RenderLayer<T, M> {
    private static final ResourceLocation CAT_COLLAR_LOCATION = new ResourceLocation("textures/entity/cat/cat_collar.png");
    private final StandardCatModel<T> catModel;

    public CatCollarLayer(RenderLayerParent<T, M> parent, EntityModelSet model) {
        super(parent);
        this.catModel = new StandardCatModel(model.m_171103_(ModelLayers.f_171273_));
    }

    public void render(PoseStack poseStack, MultiBufferSource buffer, int lightLevel, T livingEntity, float limbSwing, float limbSwingAmount, float ageInTicks, float ageInTicks2, float netHeadYaw, float headPitch) {
        if (livingEntity.m_20145_() || !(livingEntity instanceof EasyNPC)) {
            return;
        }
        EasyNPC easyNPC = (EasyNPC)livingEntity;
        OwnerData ownerData = easyNPC.getEasyNPCOwnerData();
        if (ownerData != null && ownerData.hasOwner()) {
            float[] afloat = DyeColor.RED.m_41068_();
            CatCollarLayer.m_117359_((EntityModel)this.m_117386_(), this.catModel, (ResourceLocation)CAT_COLLAR_LOCATION, (PoseStack)poseStack, (MultiBufferSource)buffer, (int)lightLevel, livingEntity, (float)limbSwing, (float)limbSwingAmount, (float)ageInTicks2, (float)netHeadYaw, (float)headPitch, (float)ageInTicks, (float)afloat[0], (float)afloat[1], (float)afloat[2]);
        }
    }
}

