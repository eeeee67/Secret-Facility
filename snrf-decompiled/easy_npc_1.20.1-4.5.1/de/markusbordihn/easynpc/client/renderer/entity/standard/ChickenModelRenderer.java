/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  net.minecraft.Util
 *  net.minecraft.client.model.geom.ModelLayers
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.ItemInHandLayer
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Pose
 */
package de.markusbordihn.easynpc.client.renderer.entity.standard;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import de.markusbordihn.easynpc.client.model.standard.StandardChickenModel;
import de.markusbordihn.easynpc.client.renderer.entity.base.BaseMobModelRenderer;
import de.markusbordihn.easynpc.entity.easynpc.npc.Chicken;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.Util;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;

public class ChickenModelRenderer
extends BaseMobModelRenderer<Chicken, Chicken.Variant, StandardChickenModel<Chicken>> {
    protected static final Map<Chicken.Variant, ResourceLocation> TEXTURE_BY_VARIANT = (Map)Util.m_137469_(new EnumMap(Chicken.Variant.class), map -> map.put(Chicken.Variant.WHITE, new ResourceLocation("textures/entity/chicken.png")));
    protected static final ResourceLocation DEFAULT_TEXTURE = TEXTURE_BY_VARIANT.get((Object)Chicken.Variant.WHITE);

    public ChickenModelRenderer(EntityRendererProvider.Context context) {
        super(context, new StandardChickenModel(context.m_174023_(ModelLayers.f_171277_)), 0.3f, DEFAULT_TEXTURE, TEXTURE_BY_VARIANT);
        this.m_115326_((RenderLayer)new ItemInHandLayer((RenderLayerParent)this, context.m_234598_()));
    }

    @Override
    public void renderDefaultPose(Chicken entity, StandardChickenModel<Chicken> model, Pose pose, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int light) {
        switch (entity.m_20089_()) {
            case DYING: {
                poseStack.m_85837_(-0.5, 0.0, 0.0);
                poseStack.m_252781_(Axis.f_252436_.m_252977_(180.0f));
                poseStack.m_252781_(Axis.f_252403_.m_252977_(90.0f));
                poseStack.m_252781_(Axis.f_252436_.m_252977_(180.0f));
                break;
            }
            case SLEEPING: {
                poseStack.m_85837_(-0.5, 0.5, 0.0);
                poseStack.m_252781_(Axis.f_252403_.m_252977_(90.0f));
                break;
            }
        }
    }

    protected float getBob(Chicken entity, float delay) {
        float f = Mth.m_14179_((float)delay, (float)entity.getOFlap(), (float)entity.getFlap());
        float f1 = Mth.m_14179_((float)delay, (float)entity.getOFlapSpeed(), (float)entity.getFlapSpeed());
        return (Mth.m_14031_((float)f) + 1.0f) * f1;
    }
}

