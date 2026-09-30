/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  net.minecraft.client.model.AgeableListModel
 *  net.minecraft.client.model.PlayerModel
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.client.model.geom.PartPose
 *  net.minecraft.client.model.geom.builders.CubeListBuilder
 *  net.minecraft.client.model.geom.builders.LayerDefinition
 *  net.minecraft.client.model.geom.builders.MeshDefinition
 *  net.minecraft.client.model.geom.builders.PartDefinition
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package snownee.kiwi.contributor.impl.client.model;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.AgeableListModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class SantaHatModel<T extends LivingEntity>
extends AgeableListModel<T> {
    private PlayerModel<AbstractClientPlayer> playerModel;
    private ModelPart main;

    public SantaHatModel(PlayerModel<AbstractClientPlayer> playerModel, LayerDefinition definition) {
        this.playerModel = playerModel;
        ModelPart root = definition.m_171564_();
        this.main = root.m_171324_("main");
    }

    public static LayerDefinition create() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.m_171576_();
        CubeListBuilder builder = CubeListBuilder.m_171558_();
        builder.m_171514_(0, 8).m_171481_(-0.5f, -10.0f, -3.0f, 5.0f, 2.0f, 5.0f);
        builder.m_171514_(0, 0).m_171481_(0.0f, -12.0f, -2.5f, 4.0f, 3.0f, 4.0f);
        builder.m_171514_(16, 4).m_171481_(4.0f, -12.5f, -1.5f, 2.0f, 4.0f, 2.0f);
        builder.m_171514_(12, 0).m_171481_(5.0f, -9.0f, -1.0f, 2.0f, 2.0f, 2.0f);
        root.m_171599_("main", builder, PartPose.f_171404_);
        return LayerDefinition.m_171565_((MeshDefinition)meshdefinition, (int)32, (int)32);
    }

    protected Iterable<ModelPart> m_5607_() {
        return ImmutableList.of((Object)this.main);
    }

    protected Iterable<ModelPart> m_5608_() {
        return ImmutableList.of();
    }

    public void setupAnim(T entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.main.m_104315_(this.playerModel.f_102808_);
    }
}

