/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  net.minecraft.Util
 *  net.minecraft.client.model.geom.ModelLayerLocation
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.ItemInHandLayer
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Pose
 */
package de.markusbordihn.easynpc.client.renderer.entity.standard;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import de.markusbordihn.easynpc.client.model.standard.StandardAllayModel;
import de.markusbordihn.easynpc.client.renderer.entity.base.BaseMobModelRenderer;
import de.markusbordihn.easynpc.entity.easynpc.npc.Allay;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.Util;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;

public class AllayModelRenderer
extends BaseMobModelRenderer<Allay, Allay.Variant, StandardAllayModel<Allay>> {
    protected static final Map<Allay.Variant, ResourceLocation> TEXTURE_BY_VARIANT = (Map)Util.m_137469_(new EnumMap(Allay.Variant.class), map -> {
        map.put(Allay.Variant.DEFAULT, new ResourceLocation("textures/entity/allay/allay.png"));
        map.put(Allay.Variant.LAVA, new ResourceLocation("easy_npc", "textures/entity/allay/allay_lava.png"));
        map.put(Allay.Variant.GRASSLAND, new ResourceLocation("easy_npc", "textures/entity/allay/allay_grassland.png"));
        map.put(Allay.Variant.WATER, new ResourceLocation("easy_npc", "textures/entity/allay/allay_water.png"));
    });
    protected static final ResourceLocation DEFAULT_TEXTURE = TEXTURE_BY_VARIANT.get((Object)Allay.Variant.DEFAULT);

    public AllayModelRenderer(EntityRendererProvider.Context context, ModelLayerLocation modelLayerLocation) {
        super(context, new StandardAllayModel(context.m_174023_(modelLayerLocation)), 0.4f, DEFAULT_TEXTURE, TEXTURE_BY_VARIANT);
        this.m_115326_((RenderLayer)new ItemInHandLayer((RenderLayerParent)this, context.m_234598_()));
    }

    @Override
    public void renderDefaultPose(Allay entity, StandardAllayModel<Allay> model, Pose pose, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int light) {
        switch (pose) {
            case DYING: {
                poseStack.m_85837_(-0.25, 0.0, 0.0);
                poseStack.m_252781_(Axis.f_252436_.m_252977_(180.0f));
                poseStack.m_252781_(Axis.f_252403_.m_252977_(this.m_6441_((LivingEntity)entity)));
                poseStack.m_252781_(Axis.f_252436_.m_252977_(270.0f));
                model.getHead().f_104203_ = -0.7853982f;
                model.getHead().f_104204_ = -0.7853982f;
                model.getHead().f_104205_ = -0.7853982f;
                break;
            }
            case SLEEPING: {
                poseStack.m_85837_(0.25, 0.0, 0.0);
                break;
            }
            case SPIN_ATTACK: {
                poseStack.m_252781_(Axis.f_252436_.m_252977_(-35.0f));
                break;
            }
            default: {
                model.getHead().f_104203_ = 0.0f;
                model.getHead().f_104204_ = 0.0f;
                model.getHead().f_104205_ = 0.0f;
            }
        }
    }
}

