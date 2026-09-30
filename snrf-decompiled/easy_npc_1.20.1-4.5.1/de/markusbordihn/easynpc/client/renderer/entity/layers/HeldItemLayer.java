/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  net.minecraft.client.model.EntityModel
 *  net.minecraft.client.model.HeadedModel
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.client.renderer.ItemInHandRenderer
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemDisplayContext
 *  net.minecraft.world.item.ItemStack
 */
package de.markusbordihn.easynpc.client.renderer.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class HeldItemLayer<E extends LivingEntity, M extends EntityModel<E>>
extends RenderLayer<E, M> {
    private final ItemInHandRenderer itemInHandRenderer;
    private double offsetX = 0.06;
    private double offsetY = 0.15;
    private double offsetZ = -0.52;

    public HeldItemLayer(RenderLayerParent<E, M> renderer, ItemInHandRenderer itemInHandRenderer, double offsetX, double offsetY, double offsetZ) {
        this(renderer, itemInHandRenderer);
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.offsetZ = offsetZ;
    }

    public HeldItemLayer(RenderLayerParent<E, M> renderer, ItemInHandRenderer itemInHandRenderer) {
        super(renderer);
        this.itemInHandRenderer = itemInHandRenderer;
    }

    public void render(PoseStack poseStack, MultiBufferSource $$1, int $$2, E entity, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        ModelPart head = ((HeadedModel)this.m_117386_()).m_5585_();
        poseStack.m_85836_();
        poseStack.m_252880_(head.f_104200_ / 16.0f, head.f_104201_ / 16.0f, head.f_104202_ / 16.0f);
        poseStack.m_252781_(Axis.f_252403_.m_252961_(0.0f));
        poseStack.m_252781_(Axis.f_252436_.m_252977_($$8));
        poseStack.m_252781_(Axis.f_252529_.m_252977_($$9));
        poseStack.m_85837_(this.offsetX, this.offsetY, this.offsetZ);
        poseStack.m_252781_(Axis.f_252529_.m_252977_(90.0f));
        ItemStack itemStack = entity.m_6844_(EquipmentSlot.MAINHAND);
        this.itemInHandRenderer.m_269530_(entity, itemStack, ItemDisplayContext.GROUND, false, poseStack, $$1, $$2);
        poseStack.m_85849_();
    }
}

