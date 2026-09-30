/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Util
 *  net.minecraft.client.model.geom.ModelLayers
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  net.minecraft.client.renderer.entity.layers.SaddleLayer
 *  net.minecraft.resources.ResourceLocation
 */
package de.markusbordihn.easynpc.client.renderer.entity.standard;

import de.markusbordihn.easynpc.client.model.standard.StandardPigModel;
import de.markusbordihn.easynpc.client.renderer.entity.base.BaseMobModelRenderer;
import de.markusbordihn.easynpc.client.renderer.entity.layers.HeldItemLayer;
import de.markusbordihn.easynpc.entity.easynpc.npc.Pig;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.Util;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.layers.SaddleLayer;
import net.minecraft.resources.ResourceLocation;

public class PigModelRenderer
extends BaseMobModelRenderer<Pig, Pig.Variant, StandardPigModel<Pig>> {
    protected static final Map<Pig.Variant, ResourceLocation> TEXTURE_BY_VARIANT = (Map)Util.m_137469_(new EnumMap(Pig.Variant.class), map -> {
        map.put(Pig.Variant.DEFAULT, new ResourceLocation("textures/entity/pig/pig.png"));
        map.put(Pig.Variant.SPOTTED, new ResourceLocation("easy_npc", "textures/entity/pig/pig_spotted.png"));
    });
    protected static final ResourceLocation DEFAULT_TEXTURE = TEXTURE_BY_VARIANT.get((Object)Pig.Variant.DEFAULT);

    public PigModelRenderer(EntityRendererProvider.Context context) {
        super(context, new StandardPigModel(context.m_174023_(ModelLayers.f_171205_)), 0.7f, DEFAULT_TEXTURE, TEXTURE_BY_VARIANT);
        this.m_115326_((RenderLayer)new SaddleLayer((RenderLayerParent)this, new StandardPigModel(context.m_174023_(ModelLayers.f_171160_)), new ResourceLocation("textures/entity/pig/pig_saddle.png")));
        this.m_115326_(new HeldItemLayer(this, context.m_234598_(), -0.1, 0.22, -0.75));
    }
}

