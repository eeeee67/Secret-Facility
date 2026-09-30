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
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Pose
 */
package de.markusbordihn.easynpc.client.renderer.entity.standard;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import de.markusbordihn.easynpc.client.model.standard.StandardCatModel;
import de.markusbordihn.easynpc.client.renderer.entity.base.BaseMobModelRenderer;
import de.markusbordihn.easynpc.client.renderer.entity.layers.CatCollarLayer;
import de.markusbordihn.easynpc.client.renderer.entity.layers.HeldItemLayer;
import de.markusbordihn.easynpc.entity.easynpc.npc.Cat;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.Util;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Pose;

public class CatModelRenderer
extends BaseMobModelRenderer<Cat, Cat.Variant, StandardCatModel<Cat>> {
    protected static final Map<Cat.Variant, ResourceLocation> TEXTURE_BY_VARIANT = (Map)Util.m_137469_(new EnumMap(Cat.Variant.class), map -> {
        map.put(Cat.Variant.ALL_BLACK, new ResourceLocation("textures/entity/cat/all_black.png"));
        map.put(Cat.Variant.BLACK, new ResourceLocation("textures/entity/cat/black.png"));
        map.put(Cat.Variant.BRITISH_SHORTHAIR, new ResourceLocation("textures/entity/cat/british_shorthair.png"));
        map.put(Cat.Variant.CALICO, new ResourceLocation("textures/entity/cat/calico.png"));
        map.put(Cat.Variant.JELLIE, new ResourceLocation("textures/entity/cat/jellie.png"));
        map.put(Cat.Variant.OCELOT, new ResourceLocation("textures/entity/cat/ocelot.png"));
        map.put(Cat.Variant.PERSIAN, new ResourceLocation("textures/entity/cat/persian.png"));
        map.put(Cat.Variant.RAGDOLL, new ResourceLocation("textures/entity/cat/ragdoll.png"));
        map.put(Cat.Variant.RED, new ResourceLocation("textures/entity/cat/red.png"));
        map.put(Cat.Variant.SIAMESE, new ResourceLocation("textures/entity/cat/siamese.png"));
        map.put(Cat.Variant.TABBY, new ResourceLocation("textures/entity/cat/tabby.png"));
        map.put(Cat.Variant.WHITE, new ResourceLocation("textures/entity/cat/white.png"));
    });
    protected static final ResourceLocation DEFAULT_TEXTURE = TEXTURE_BY_VARIANT.get((Object)Cat.Variant.BLACK);

    public CatModelRenderer(EntityRendererProvider.Context context) {
        super(context, new StandardCatModel(context.m_174023_(ModelLayers.f_171272_)), 0.4f, DEFAULT_TEXTURE, TEXTURE_BY_VARIANT);
        this.m_115326_(new CatCollarLayer(this, context.m_174027_()));
        this.m_115326_(new HeldItemLayer(this, context.m_234598_(), -0.05, 0.1, -0.5));
    }

    @Override
    public void renderDefaultPose(Cat entity, StandardCatModel<Cat> model, Pose pose, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int light) {
        switch (pose) {
            case DYING: {
                poseStack.m_85837_(-0.5, 0.0, 0.0);
                poseStack.m_252781_(Axis.f_252436_.m_252977_(180.0f));
                poseStack.m_252781_(Axis.f_252403_.m_252977_(90.0f));
                poseStack.m_252781_(Axis.f_252436_.m_252977_(180.0f));
                ((StandardCatModel)this.m_7200_()).m_5585_().f_104203_ = -0.7853982f;
                ((StandardCatModel)this.m_7200_()).m_5585_().f_104204_ = -0.7853982f;
                ((StandardCatModel)this.m_7200_()).m_5585_().f_104205_ = -0.7853982f;
                break;
            }
            case SLEEPING: {
                poseStack.m_85837_(-0.5, 0.5, 0.0);
                poseStack.m_252781_(Axis.f_252403_.m_252977_(90.0f));
                break;
            }
            default: {
                ((StandardCatModel)this.m_7200_()).m_5585_().f_104203_ = 0.0f;
                ((StandardCatModel)this.m_7200_()).m_5585_().f_104204_ = 0.0f;
                ((StandardCatModel)this.m_7200_()).m_5585_().f_104205_ = 0.0f;
            }
        }
    }
}

