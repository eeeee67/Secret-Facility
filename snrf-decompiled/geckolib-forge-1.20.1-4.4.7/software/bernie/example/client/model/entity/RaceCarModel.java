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
import software.bernie.example.entity.RaceCarEntity;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class RaceCarModel
extends DefaultedEntityGeoModel<RaceCarEntity> {
    public RaceCarModel() {
        super(new ResourceLocation("geckolib", "race_car"));
    }

    @Override
    public RenderType getRenderType(RaceCarEntity animatable, ResourceLocation texture) {
        return RenderType.m_110473_((ResourceLocation)this.getTextureResource(animatable));
    }
}

