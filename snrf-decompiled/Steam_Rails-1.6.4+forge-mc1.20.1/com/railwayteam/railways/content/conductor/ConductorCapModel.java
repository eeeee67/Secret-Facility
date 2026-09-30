/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jozufozu.flywheel.core.PartialModel
 *  com.jozufozu.flywheel.util.Pair
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.math.Axis
 *  com.simibubi.create.foundation.render.CachedBufferer
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.HeadedModel
 *  net.minecraft.client.model.HumanoidModel
 *  net.minecraft.client.model.Model
 *  net.minecraft.client.model.PlayerModel
 *  net.minecraft.client.model.geom.EntityModelSet
 *  net.minecraft.client.model.geom.ModelLayerLocation
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.client.model.geom.PartPose
 *  net.minecraft.client.model.geom.builders.CubeDeformation
 *  net.minecraft.client.model.geom.builders.CubeListBuilder
 *  net.minecraft.client.model.geom.builders.LayerDefinition
 *  net.minecraft.client.model.geom.builders.MeshDefinition
 *  net.minecraft.client.model.geom.builders.PartDefinition
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Vector3f
 */
package com.railwayteam.railways.content.conductor;

import com.jozufozu.flywheel.core.PartialModel;
import com.jozufozu.flywheel.util.Pair;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.railwayteam.railways.content.conductor.ConductorEntity;
import com.railwayteam.railways.registry.CRBlockPartials;
import com.simibubi.create.foundation.render.CachedBufferer;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

public class ConductorCapModel<T extends LivingEntity>
extends Model
implements HeadedModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("railways", "conductor_cap"), "main");
    private final ModelPart cap;
    @Nullable
    private final PartialModel override;
    private final boolean doNotTilt;
    private static ConductorCapModel<?> defaultModel = null;
    private static final Map<Pair<String, Boolean>, ConductorCapModel<?>> customModels = new HashMap();

    public ConductorCapModel(ModelPart root, @Nullable PartialModel override, boolean doNotTilt) {
        super(override == null ? RenderType::m_110431_ : rl -> RenderType.m_110463_());
        this.cap = root.m_171324_("cap");
        this.override = override;
        this.doNotTilt = doNotTilt;
    }

    public static void clearModelCache() {
        defaultModel = null;
        customModels.clear();
    }

    public static ConductorCapModel<?> of(ItemStack stack, HumanoidModel<?> base, LivingEntity entity) {
        String name2;
        if (defaultModel == null) {
            EntityModelSet set = Minecraft.m_91087_().m_167973_();
            ModelPart root = set.m_171103_(LAYER_LOCATION);
            CRBlockPartials.CUSTOM_CONDUCTOR_CAPS.forEach((name, partial) -> {
                ConductorCapModel model = new ConductorCapModel(root, (PartialModel)partial, CRBlockPartials.shouldPreventTiltingCap(name));
                customModels.put((Pair<String, Boolean>)Pair.of((Object)name, (Object)false), model);
                customModels.put((Pair<String, Boolean>)Pair.of((Object)name, (Object)true), model);
            });
            CRBlockPartials.CUSTOM_CONDUCTOR_ONLY_CAPS.forEach((name, partial) -> {
                ConductorCapModel model = new ConductorCapModel(root, (PartialModel)partial, CRBlockPartials.shouldPreventTiltingCap(name));
                Pair key = Pair.of((Object)name, (Object)true);
                customModels.put((Pair<String, Boolean>)key, model);
            });
            defaultModel = new ConductorCapModel(root, null, false);
        }
        if ((name2 = stack.m_41786_().getString()).startsWith("[sus]")) {
            name2 = name2.substring(5);
        }
        ConductorCapModel<?> model = customModels.getOrDefault(Pair.of((Object)name2, (Object)(entity instanceof ConductorEntity)), defaultModel);
        model.setProperties(base);
        return model;
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.m_171576_();
        PartDefinition hat = partdefinition.m_171599_("cap", CubeListBuilder.m_171558_().m_171514_(0, 0).m_171488_(-4.5f, -9.0f, -4.0f, 9.0f, 3.0f, 9.0f, new CubeDeformation(0.0f)), PartPose.m_171419_((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition brim = hat.m_171599_("brim", CubeListBuilder.m_171558_().m_171514_(6, 12).m_171488_(-4.5f, 3.8f, -3.0f, 9.0f, 0.02f, 3.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-10.0f, (float)-4.0f, (float)0.2618f, (float)0.0f, (float)0.0f));
        return LayerDefinition.m_171565_((MeshDefinition)meshdefinition, (int)64, (int)64);
    }

    public void m_7695_(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        if (this.override != null) {
            poseStack.m_85836_();
            this.cap.m_104299_(poseStack);
            poseStack.m_85837_(0.0, -0.25, 0.0);
            poseStack.m_252781_(Axis.f_252436_.m_252977_(180.0f));
            poseStack.m_85841_(0.625f, -0.625f, -0.625f);
            this.override.get().m_7442_().f_111791_.m_111763_(false, poseStack);
            poseStack.m_85837_(-0.5, -0.5, -0.5);
            CachedBufferer.partial((PartialModel)this.override, (BlockState)Blocks.f_50016_.m_49966_()).light(packedLight).overlay(packedOverlay).renderInto(poseStack, Minecraft.m_91087_().m_91269_().m_110104_().m_6299_(RenderType.m_110466_()));
            poseStack.m_85849_();
        } else {
            this.cap.m_104306_(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        }
    }

    public ModelPart m_5585_() {
        return this.cap;
    }

    public void setProperties(HumanoidModel<?> base) {
        this.cap.m_104315_(this.doNotTilt ? base.f_102808_ : base.f_102809_);
        if (base instanceof PlayerModel && this.override == null) {
            float s = 0.0625f;
            this.cap.m_253072_(new Vector3f(s, s, s));
            this.cap.m_252854_(new Vector3f(0.0f, 0.0f, -0.625f));
        }
    }
}

