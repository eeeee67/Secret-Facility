/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.resources.ResourceLocation
 */
package software.bernie.example.client.model.entity;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.example.entity.BikeEntity;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class BikeModel
extends DefaultedEntityGeoModel<BikeEntity> {
    public BikeModel() {
        super(new ResourceLocation("geckolib", "bike"));
    }

    @Override
    public RenderType getRenderType(BikeEntity animatable, ResourceLocation texture) {
        return RenderType.m_110473_((ResourceLocation)this.getTextureResource(animatable));
    }
}

