/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Util
 *  net.minecraft.client.model.geom.ModelLayers
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.ItemInHandLayer
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  net.minecraft.resources.ResourceLocation
 */
package de.markusbordihn.easynpc.client.renderer.entity.standard;

import de.markusbordihn.easynpc.client.model.standard.StandardIronGolemModel;
import de.markusbordihn.easynpc.client.renderer.entity.base.BaseMobModelRenderer;
import de.markusbordihn.easynpc.client.renderer.entity.layers.VariantOverLayer;
import de.markusbordihn.easynpc.entity.easynpc.npc.IronGolem;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.Util;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;

public class IronGolemModelRenderer
extends BaseMobModelRenderer<IronGolem, IronGolem.Variant, StandardIronGolemModel<IronGolem>> {
    protected static final Map<IronGolem.Variant, ResourceLocation> TEXTURE_BY_VARIANT = (Map)Util.m_137469_(new EnumMap(IronGolem.Variant.class), map -> {
        ResourceLocation resourceLocation = new ResourceLocation("textures/entity/iron_golem/iron_golem.png");
        map.put(IronGolem.Variant.IRON_GOLEM, resourceLocation);
        map.put(IronGolem.Variant.IRON_GOLEM_CRACKINESS_HIGH, resourceLocation);
        map.put(IronGolem.Variant.IRON_GOLEM_CRACKINESS_MEDIUM, resourceLocation);
        map.put(IronGolem.Variant.IRON_GOLEM_CRACKINESS_LOW, resourceLocation);
    });
    protected static final Map<IronGolem.Variant, ResourceLocation> TEXTURE_OVERLAY_BY_VARIANT = (Map)Util.m_137469_(new EnumMap(IronGolem.Variant.class), map -> {
        map.put(IronGolem.Variant.IRON_GOLEM_CRACKINESS_HIGH, new ResourceLocation("textures/entity/iron_golem/iron_golem_crackiness_high.png"));
        map.put(IronGolem.Variant.IRON_GOLEM_CRACKINESS_MEDIUM, new ResourceLocation("textures/entity/iron_golem/iron_golem_crackiness_medium.png"));
        map.put(IronGolem.Variant.IRON_GOLEM_CRACKINESS_LOW, new ResourceLocation("textures/entity/iron_golem/iron_golem_crackiness_low.png"));
    });
    protected static final ResourceLocation DEFAULT_TEXTURE = TEXTURE_BY_VARIANT.get((Object)IronGolem.Variant.IRON_GOLEM);

    public IronGolemModelRenderer(EntityRendererProvider.Context context) {
        super(context, new StandardIronGolemModel(context.m_174023_(ModelLayers.f_171192_)), 0.7f, DEFAULT_TEXTURE, TEXTURE_BY_VARIANT, TEXTURE_OVERLAY_BY_VARIANT);
        this.m_115326_(new VariantOverLayer(this, context.m_174027_()));
        this.m_115326_((RenderLayer)new ItemInHandLayer((RenderLayerParent)this, context.m_234598_()));
    }
}

