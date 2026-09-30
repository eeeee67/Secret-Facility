/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.AnimationUtils
 *  net.minecraft.client.model.VillagerHeadModel
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 */
package de.markusbordihn.easynpc.client.model.standard;

import de.markusbordihn.easynpc.client.model.base.BaseHumanoidModel;
import de.markusbordihn.easynpc.entity.easynpc.data.AttackData;
import de.markusbordihn.easynpc.entity.easynpc.data.ModelData;
import net.minecraft.client.model.AnimationUtils;
import net.minecraft.client.model.VillagerHeadModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class StandardZombieVillagerModel<T extends LivingEntity>
extends BaseHumanoidModel<T>
implements VillagerHeadModel {
    private final ModelPart hatRim;

    public StandardZombieVillagerModel(ModelPart modelPart) {
        super(modelPart);
        this.hatRim = this.f_102809_.m_171324_("hat_rim");
    }

    @Override
    public void m_6973_(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.setupAnimation((Entity)entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    @Override
    public void animateAttackModelPose(T entity, AttackData<?> attackData, ModelData<?> modelData, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        AnimationUtils.m_102102_((ModelPart)this.f_102812_, (ModelPart)this.f_102811_, (boolean)attackData.isAggressive(), (float)this.f_102608_, (float)ageInTicks);
    }

    public void m_7491_(boolean visible) {
        this.f_102808_.f_104207_ = visible;
        this.f_102809_.f_104207_ = visible;
        this.hatRim.f_104207_ = visible;
    }
}

