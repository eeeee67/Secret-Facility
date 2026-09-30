/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.AgeableListModel
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.client.model.geom.PartPose
 *  net.minecraft.client.model.geom.builders.CubeListBuilder
 *  net.minecraft.client.model.geom.builders.LayerDefinition
 *  net.minecraft.client.model.geom.builders.MeshDefinition
 *  net.minecraft.client.model.geom.builders.PartDefinition
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package snownee.kiwi.contributor.impl.client.model;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.AgeableListModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class SunnyMilkModel<T extends LivingEntity>
extends AgeableListModel<T> {
    private float ticks;
    private ModelPart wingRight;
    private ModelPart wingLeft;

    public SunnyMilkModel(LayerDefinition definition) {
        ModelPart root = definition.m_171564_();
        this.wingLeft = root.m_171324_("wingLeft");
        this.wingRight = root.m_171324_("wingRight");
    }

    public static LayerDefinition create() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.m_171576_();
        CubeListBuilder wingLeft = CubeListBuilder.m_171558_();
        wingLeft.m_171514_(0, 12).m_171481_(0.5f, -5.5f, 0.0f, 0.0f, 12.0f, 20.0f);
        wingLeft.m_171514_(0, 28).m_171481_(0.5f, 6.5f, 0.0f, 0.0f, 10.0f, 16.0f);
        CubeListBuilder wingRight = CubeListBuilder.m_171558_();
        wingRight.m_171514_(0, 12).m_171481_(-0.5f, -5.5f, 0.0f, 0.0f, 12.0f, 20.0f);
        wingRight.m_171514_(0, 28).m_171481_(-0.5f, 6.5f, 0.0f, 0.0f, 10.0f, 16.0f);
        root.m_171599_("wingLeft", wingLeft, PartPose.m_171419_((float)-1.9641f, (float)-2.0f, (float)2.0f));
        root.m_171599_("wingRight", wingRight, PartPose.m_171419_((float)1.9641f, (float)-2.0f, (float)2.0f));
        return LayerDefinition.m_171565_((MeshDefinition)meshdefinition, (int)64, (int)64);
    }

    protected Iterable<ModelPart> m_5607_() {
        return ImmutableList.of();
    }

    protected Iterable<ModelPart> m_5608_() {
        return ImmutableList.of((Object)this.wingLeft, (Object)this.wingRight);
    }

    public void setupAnim(T entityIn, float limbSwing, float limbSwingAmount, float partialTicks, float netHeadYaw, float headPitch) {
        float f = (float)entityIn.m_20184_().m_82553_() * 10.0f;
        this.ticks += Minecraft.m_91087_().m_91297_() * (1.0f + Math.min(9.0f, f * f * f)) * 0.1f;
        this.wingLeft.f_104204_ = -1.0472f + Mth.m_14031_((float)this.ticks) * 0.25f;
        this.wingRight.f_104204_ = -this.wingLeft.f_104204_;
    }
}

