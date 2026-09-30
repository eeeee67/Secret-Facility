/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 */
package software.bernie.example.client.renderer.entity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.example.client.model.entity.RaceCarModel;
import software.bernie.example.entity.RaceCarEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class RaceCarRenderer
extends GeoEntityRenderer<RaceCarEntity> {
    public RaceCarRenderer(EntityRendererProvider.Context context) {
        super(context, new RaceCarModel());
    }
}

