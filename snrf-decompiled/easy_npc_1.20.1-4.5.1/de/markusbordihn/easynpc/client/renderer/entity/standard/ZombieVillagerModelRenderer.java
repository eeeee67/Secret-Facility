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
 *  net.minecraft.client.renderer.entity.layers.CustomHeadLayer
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Pose
 */
package de.markusbordihn.easynpc.client.renderer.entity.standard;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import de.markusbordihn.easynpc.Constants;
import de.markusbordihn.easynpc.client.model.standard.StandardZombieVillagerModel;
import de.markusbordihn.easynpc.client.renderer.EasyNPCModelRenderer;
import de.markusbordihn.easynpc.client.renderer.entity.base.BaseHumanoidMobModelRenderer;
import de.markusbordihn.easynpc.client.renderer.entity.layers.ProfessionLayer;
import de.markusbordihn.easynpc.client.renderer.entity.layers.VariantLayer;
import de.markusbordihn.easynpc.data.profession.Profession;
import de.markusbordihn.easynpc.entity.easynpc.npc.ZombieVillager;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.Util;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;

public class ZombieVillagerModelRenderer
extends BaseHumanoidMobModelRenderer<ZombieVillager, ZombieVillager.Variant, StandardZombieVillagerModel<ZombieVillager>> {
    public static final ResourceLocation BASE_TEXTURE = new ResourceLocation("textures/entity/zombie_villager/zombie_villager.png");
    protected static final Map<Profession, ResourceLocation> TEXTURE_BY_PROFESSION = (Map)Util.m_137469_(new EnumMap(Profession.class), map -> {
        map.put(Profession.NONE, Constants.BLANK_ENTITY_TEXTURE);
        map.put(Profession.ARMORER, new ResourceLocation("textures/entity/zombie_villager/profession/armorer.png"));
        map.put(Profession.BUTCHER, new ResourceLocation("textures/entity/zombie_villager/profession/butcher.png"));
        map.put(Profession.CARTOGRAPHER, new ResourceLocation("textures/entity/zombie_villager/profession/cartographer.png"));
        map.put(Profession.CLERIC, new ResourceLocation("textures/entity/zombie_villager/profession/cleric.png"));
        map.put(Profession.FARMER, new ResourceLocation("textures/entity/zombie_villager/profession/farmer.png"));
        map.put(Profession.FISHERMAN, new ResourceLocation("textures/entity/zombie_villager/profession/fisherman.png"));
        map.put(Profession.FLETCHER, new ResourceLocation("textures/entity/zombie_villager/profession/fletcher.png"));
        map.put(Profession.LEATHERWORKER, new ResourceLocation("textures/entity/zombie_villager/profession/leatherworker.png"));
        map.put(Profession.LIBRARIAN, new ResourceLocation("textures/entity/zombie_villager/profession/librarian.png"));
        map.put(Profession.MASON, new ResourceLocation("textures/entity/zombie_villager/profession/mason.png"));
        map.put(Profession.NITWIT, new ResourceLocation("textures/entity/zombie_villager/profession/nitwit.png"));
        map.put(Profession.SHEPHERD, new ResourceLocation("textures/entity/zombie_villager/profession/shepherd.png"));
        map.put(Profession.TOOLSMITH, new ResourceLocation("textures/entity/zombie_villager/profession/toolsmith.png"));
        map.put(Profession.WEAPONSMITH, new ResourceLocation("textures/entity/zombie_villager/profession/weaponsmith.png"));
    });
    protected static final Map<ZombieVillager.Variant, ResourceLocation> TEXTURE_BY_VARIANT = (Map)Util.m_137469_(new EnumMap(ZombieVillager.Variant.class), map -> {
        map.put(ZombieVillager.Variant.DEFAULT, Constants.BLANK_ENTITY_TEXTURE);
        map.put(ZombieVillager.Variant.DESERT, new ResourceLocation("textures/entity/zombie_villager/type/desert.png"));
        map.put(ZombieVillager.Variant.JUNGLE, new ResourceLocation("textures/entity/zombie_villager/type/jungle.png"));
        map.put(ZombieVillager.Variant.PLAINS, new ResourceLocation("textures/entity/zombie_villager/type/plains.png"));
        map.put(ZombieVillager.Variant.SAVANNA, new ResourceLocation("textures/entity/zombie_villager/type/savanna.png"));
        map.put(ZombieVillager.Variant.SNOW, new ResourceLocation("textures/entity/zombie_villager/type/snow.png"));
        map.put(ZombieVillager.Variant.SWAMP, new ResourceLocation("textures/entity/zombie_villager/type/swamp.png"));
        map.put(ZombieVillager.Variant.TAIGA, new ResourceLocation("textures/entity/zombie_villager/type/taiga.png"));
    });

    public <L extends RenderLayer<ZombieVillager, StandardZombieVillagerModel<ZombieVillager>>> ZombieVillagerModelRenderer(EntityRendererProvider.Context context, Class<L> humanoidArmorLayerClass) {
        super(context, new StandardZombieVillagerModel(context.m_174023_(ModelLayers.f_171228_)), 0.5f, BASE_TEXTURE);
        this.m_115326_((RenderLayer)EasyNPCModelRenderer.getHumanoidArmorLayer(this, context, ModelLayers.f_171229_, ModelLayers.f_171230_, humanoidArmorLayerClass));
        this.m_115326_(new VariantLayer(this, context.m_174027_(), TEXTURE_BY_VARIANT));
        this.m_115326_((RenderLayer)new CustomHeadLayer((RenderLayerParent)this, context.m_174027_(), context.m_234598_()));
        this.m_115326_(new ProfessionLayer(this, context.m_174027_(), TEXTURE_BY_PROFESSION));
    }

    @Override
    public ResourceLocation getTextureByVariant(Enum<?> variant) {
        return BASE_TEXTURE;
    }

    @Override
    public void renderDefaultPose(ZombieVillager entity, StandardZombieVillagerModel<ZombieVillager> model, Pose pose, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int light) {
        switch (pose) {
            case DYING: {
                poseStack.m_85837_(-1.0, 0.0, 0.0);
                poseStack.m_252781_(Axis.f_252436_.m_252977_(180.0f));
                poseStack.m_252781_(Axis.f_252403_.m_252977_(this.m_6441_((LivingEntity)entity)));
                poseStack.m_252781_(Axis.f_252436_.m_252977_(270.0f));
                model.m_5585_().f_104203_ = -0.7853982f;
                model.m_5585_().f_104204_ = -0.7853982f;
                model.m_5585_().f_104205_ = -0.7853982f;
                break;
            }
            case SLEEPING: {
                poseStack.m_85837_(1.0, 0.0, 0.0);
                break;
            }
            default: {
                model.m_5585_().f_104203_ = 0.0f;
                model.m_5585_().f_104204_ = 0.0f;
                model.m_5585_().f_104205_ = 0.0f;
            }
        }
    }
}

