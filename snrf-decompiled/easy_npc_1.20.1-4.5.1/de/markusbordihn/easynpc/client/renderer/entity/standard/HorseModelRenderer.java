/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Util
 *  net.minecraft.client.model.geom.ModelLayers
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.resources.ResourceLocation
 */
package de.markusbordihn.easynpc.client.renderer.entity.standard;

import de.markusbordihn.easynpc.client.model.standard.StandardHorseModel;
import de.markusbordihn.easynpc.client.renderer.entity.base.BaseMobModelRenderer;
import de.markusbordihn.easynpc.entity.easynpc.npc.Horse;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.Util;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class HorseModelRenderer
extends BaseMobModelRenderer<Horse, Horse.Variant, StandardHorseModel<Horse>> {
    protected static final Map<Horse.Variant, ResourceLocation> TEXTURE_BY_VARIANT = (Map)Util.m_137469_(new EnumMap(Horse.Variant.class), map -> {
        map.put(Horse.Variant.WHITE, new ResourceLocation("textures/entity/horse/horse_white.png"));
        map.put(Horse.Variant.WHITE_SADDLED, new ResourceLocation("textures/entity/horse/horse_white.png"));
        map.put(Horse.Variant.CREAMY, new ResourceLocation("textures/entity/horse/horse_creamy.png"));
        map.put(Horse.Variant.CREAMY_SADDLED, new ResourceLocation("textures/entity/horse/horse_creamy.png"));
        map.put(Horse.Variant.CHESTNUT, new ResourceLocation("textures/entity/horse/horse_chestnut.png"));
        map.put(Horse.Variant.CHESTNUT_SADDLED, new ResourceLocation("textures/entity/horse/horse_chestnut.png"));
        map.put(Horse.Variant.BROWN, new ResourceLocation("textures/entity/horse/horse_brown.png"));
        map.put(Horse.Variant.BROWN_SADDLED, new ResourceLocation("textures/entity/horse/horse_brown.png"));
        map.put(Horse.Variant.BLACK, new ResourceLocation("textures/entity/horse/horse_black.png"));
        map.put(Horse.Variant.BLACK_SADDLED, new ResourceLocation("textures/entity/horse/horse_black.png"));
        map.put(Horse.Variant.GRAY, new ResourceLocation("textures/entity/horse/horse_gray.png"));
        map.put(Horse.Variant.GRAY_SADDLED, new ResourceLocation("textures/entity/horse/horse_gray.png"));
        map.put(Horse.Variant.DARKBROWN, new ResourceLocation("textures/entity/horse/horse_darkbrown.png"));
        map.put(Horse.Variant.DARKBROWN_SADDLED, new ResourceLocation("textures/entity/horse/horse_darkbrown.png"));
        map.put(Horse.Variant.ZOMBIE, new ResourceLocation("textures/entity/horse/horse_zombie.png"));
        map.put(Horse.Variant.ZOMBIE_SADDLED, new ResourceLocation("textures/entity/horse/horse_zombie.png"));
        map.put(Horse.Variant.SKELETON, new ResourceLocation("textures/entity/horse/horse_skeleton.png"));
        map.put(Horse.Variant.SKELETON_SADDLED, new ResourceLocation("textures/entity/horse/horse_skeleton.png"));
        map.put(Horse.Variant.DONKEY, new ResourceLocation("textures/entity/horse/donkey.png"));
        map.put(Horse.Variant.DONKEY_SADDLED, new ResourceLocation("textures/entity/horse/donkey.png"));
        map.put(Horse.Variant.MULE, new ResourceLocation("textures/entity/horse/mule.png"));
        map.put(Horse.Variant.MULE_SADDLED, new ResourceLocation("textures/entity/horse/mule.png"));
    });
    protected static final ResourceLocation DEFAULT_TEXTURE = TEXTURE_BY_VARIANT.get((Object)Horse.Variant.WHITE);

    public HorseModelRenderer(EntityRendererProvider.Context context) {
        super(context, new StandardHorseModel(context.m_174023_(ModelLayers.f_171186_)), 1.1f, DEFAULT_TEXTURE, TEXTURE_BY_VARIANT);
    }
}

