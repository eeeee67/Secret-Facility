/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.resources.ResourceLocation
 */
package software.bernie.example.client.model.block;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.example.block.entity.FertilizerBlockEntity;
import software.bernie.geckolib.model.DefaultedBlockGeoModel;

public class FertilizerModel
extends DefaultedBlockGeoModel<FertilizerBlockEntity> {
    private final ResourceLocation BOTARIUM_MODEL = this.buildFormattedModelPath(new ResourceLocation("geckolib", "botarium"));
    private final ResourceLocation BOTARIUM_TEXTURE = this.buildFormattedTexturePath(new ResourceLocation("geckolib", "botarium"));
    private final ResourceLocation BOTARIUM_ANIMATIONS = this.buildFormattedAnimationPath(new ResourceLocation("geckolib", "botarium"));

    public FertilizerModel() {
        super(new ResourceLocation("geckolib", "fertilizer"));
    }

    @Override
    public ResourceLocation getAnimationResource(FertilizerBlockEntity animatable) {
        if (animatable.m_58904_().m_46471_()) {
            return super.getAnimationResource(animatable);
        }
        return this.BOTARIUM_ANIMATIONS;
    }

    @Override
    public ResourceLocation getModelResource(FertilizerBlockEntity animatable) {
        if (animatable.m_58904_().m_46471_()) {
            return super.getModelResource(animatable);
        }
        return this.BOTARIUM_MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(FertilizerBlockEntity animatable) {
        if (animatable.m_58904_().m_46471_()) {
            return super.getTextureResource(animatable);
        }
        return this.BOTARIUM_TEXTURE;
    }

    @Override
    public RenderType getRenderType(FertilizerBlockEntity animatable, ResourceLocation texture) {
        return RenderType.m_110473_((ResourceLocation)this.getTextureResource(animatable));
    }
}

