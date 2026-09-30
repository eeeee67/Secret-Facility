/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.model.EntityModel
 *  net.minecraft.client.model.geom.EntityModelSet
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.LivingEntity
 */
package de.markusbordihn.easynpc.client.renderer.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import java.util.Map;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class OuterLayer<T extends LivingEntity, M extends EntityModel<T>>
extends RenderLayer<T, M> {
    private final Map<?, ResourceLocation> textures;
    private final M model;

    public OuterLayer(RenderLayerParent<T, M> renderer, EntityModelSet entityModelSet, Map<?, ResourceLocation> textures) {
        super(renderer);
        this.textures = textures;
        this.model = renderer.m_7200_();
    }

    public void render(PoseStack poseStack, MultiBufferSource buffer, int lightLevel, T livingEntity, float limbSwing, float limbSwingAmount, float ageInTicks, float ageInTicks2, float netHeadYaw, float headPitch) {
        if (livingEntity.m_20145_() || this.textures == null || !(livingEntity instanceof EasyNPC)) {
            return;
        }
        EasyNPC easyNPC = (EasyNPC)livingEntity;
        ResourceLocation resourceLocation = this.textures.get(easyNPC.getEasyNPCVariantData().getVariant());
        if (resourceLocation != null) {
            OuterLayer.m_117359_((EntityModel)this.m_117386_(), this.model, (ResourceLocation)resourceLocation, (PoseStack)poseStack, (MultiBufferSource)buffer, (int)lightLevel, livingEntity, (float)limbSwing, (float)limbSwingAmount, (float)ageInTicks2, (float)netHeadYaw, (float)headPitch, (float)ageInTicks, (float)1.0f, (float)1.0f, (float)1.0f);
        }
    }
}

