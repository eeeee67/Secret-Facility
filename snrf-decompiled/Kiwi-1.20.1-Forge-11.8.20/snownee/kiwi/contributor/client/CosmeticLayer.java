/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.Cache
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.collect.Lists
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.model.PlayerModel
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package snownee.kiwi.contributor.client;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.collect.Lists;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Collection;
import java.util.Locale;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import snownee.kiwi.contributor.Contributors;
import snownee.kiwi.contributor.ITierProvider;

@OnlyIn(value=Dist.CLIENT)
public class CosmeticLayer
extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    public static final Collection<CosmeticLayer> ALL_LAYERS = Lists.newLinkedList();
    private final Cache<String, RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>>> player2renderer;
    public final RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> f_117344_;

    public CosmeticLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> entityRendererIn) {
        super(entityRendererIn);
        this.f_117344_ = entityRendererIn;
        this.player2renderer = ((Object)((Object)this)).getClass() == CosmeticLayer.class ? CacheBuilder.newBuilder().build() : null;
    }

    public void render(PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn, AbstractClientPlayer entitylivingbaseIn, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        String name;
        ResourceLocation id;
        if (this.player2renderer == null) {
            return;
        }
        RenderLayer renderer = (RenderLayer)this.player2renderer.getIfPresent((Object)entitylivingbaseIn.m_36316_().getName());
        if (renderer == null && (id = Contributors.PLAYER_COSMETICS.get(name = entitylivingbaseIn.m_36316_().getName())) != null) {
            ITierProvider provider = Contributors.REWARD_PROVIDERS.get(id.m_135827_().toLowerCase(Locale.ENGLISH));
            if (provider == null) {
                Contributors.PLAYER_COSMETICS.remove(name);
            } else {
                renderer = provider.createRenderer(this.f_117344_, id.m_135815_());
                if (renderer != null) {
                    this.player2renderer.put((Object)name, (Object)renderer);
                }
            }
        }
        if (renderer != null) {
            renderer.m_6494_(matrixStackIn, bufferIn, packedLightIn, (Entity)entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch);
        }
    }

    public Cache<String, RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>>> getCache() {
        return this.player2renderer;
    }
}

