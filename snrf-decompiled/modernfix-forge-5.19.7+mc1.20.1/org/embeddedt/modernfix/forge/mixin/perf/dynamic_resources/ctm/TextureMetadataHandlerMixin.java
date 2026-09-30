/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  com.google.common.collect.Sets
 *  javax.annotation.Nonnull
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.client.resources.model.BlockModelRotation
 *  net.minecraft.client.resources.model.Material
 *  net.minecraft.client.resources.model.ModelBaker
 *  net.minecraft.client.resources.model.ModelBakery
 *  net.minecraft.client.resources.model.ModelBakery$ModelBakerImpl
 *  net.minecraft.client.resources.model.ModelResourceLocation
 *  net.minecraft.client.resources.model.ModelState
 *  net.minecraft.client.resources.model.UnbakedModel
 *  net.minecraft.resources.ResourceLocation
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  team.chisel.ctm.CTM
 *  team.chisel.ctm.api.model.IModelCTM
 *  team.chisel.ctm.client.model.AbstractCTMBakedModel
 *  team.chisel.ctm.client.model.ModelCTM
 *  team.chisel.ctm.client.texture.IMetadataSectionCTM
 *  team.chisel.ctm.client.util.ResourceUtil
 *  team.chisel.ctm.client.util.TextureMetadataHandler
 */
package org.embeddedt.modernfix.forge.mixin.perf.dynamic_resources.ctm;

import com.google.common.collect.Multimap;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.BlockModelRotation;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.resources.ResourceLocation;
import org.embeddedt.modernfix.ModernFixClient;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.embeddedt.modernfix.annotation.RequiresMod;
import org.embeddedt.modernfix.api.entrypoint.ModernFixClientIntegration;
import org.embeddedt.modernfix.forge.dynresources.IModelBakerImpl;
import org.embeddedt.modernfix.forge.mixin.perf.dynamic_resources.ctm.CTMModelBakeryAccessor;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import team.chisel.ctm.CTM;
import team.chisel.ctm.api.model.IModelCTM;
import team.chisel.ctm.client.model.AbstractCTMBakedModel;
import team.chisel.ctm.client.model.ModelCTM;
import team.chisel.ctm.client.texture.IMetadataSectionCTM;
import team.chisel.ctm.client.util.ResourceUtil;
import team.chisel.ctm.client.util.TextureMetadataHandler;

@Mixin(value={TextureMetadataHandler.class})
@RequiresMod(value="ctm")
@ClientOnlyMixin
public abstract class TextureMetadataHandlerMixin
implements ModernFixClientIntegration {
    @Shadow(remap=false)
    @Final
    private Multimap<ResourceLocation, Material> scrapedTextures;

    @Shadow(remap=false)
    @Nonnull
    protected abstract BakedModel wrap(UnbakedModel var1, BakedModel var2) throws IOException;

    @Inject(method={"<init>"}, at={@At(value="RETURN")})
    private void subscribeDynamic(CallbackInfo ci) {
        ModernFixClient.CLIENT_INTEGRATIONS.add(this);
    }

    @Inject(method={"onModelBake(Lnet/minecraftforge/client/event/ModelEvent$ModifyBakingResult;)V", "onModelBake(Lnet/minecraftforge/client/event/ModelEvent$BakingCompleted;)V"}, at={@At(value="HEAD")}, cancellable=true, remap=false)
    private void noIteration(CallbackInfo ci) {
        ci.cancel();
    }

    @Override
    public BakedModel onBakedModelLoad(ResourceLocation rl, UnbakedModel rootModel, BakedModel baked, ModelState state, ModelBakery bakery) {
        if (rl instanceof ModelResourceLocation && !(baked instanceof AbstractCTMBakedModel) && !baked.m_7521_()) {
            ArrayDeque<ResourceLocation> dependencies = new ArrayDeque<ResourceLocation>();
            HashSet<ResourceLocation> seenModels = new HashSet<ResourceLocation>();
            dependencies.push(rl);
            seenModels.add(rl);
            boolean shouldWrap = false;
            HashSet errors = new HashSet();
            while (!shouldWrap && !dependencies.isEmpty()) {
                UnbakedModel model;
                ResourceLocation dep = (ResourceLocation)dependencies.pop();
                try {
                    model = dep == rl ? rootModel : bakery.m_119341_(dep);
                }
                catch (Exception e) {
                    continue;
                }
                HashSet textures = Sets.newHashSet((Iterable)this.scrapedTextures.get((Object)dep));
                Collection newDependencies = model.m_7970_();
                for (Material tex : textures) {
                    IMetadataSectionCTM meta = null;
                    try {
                        meta = ResourceUtil.getMetadata((ResourceLocation)ResourceUtil.spriteToAbsolute((ResourceLocation)tex.m_119203_())).orElse(null);
                    }
                    catch (IOException iOException) {
                        // empty catch block
                    }
                    if (meta == null) continue;
                    shouldWrap = true;
                }
                for (ResourceLocation newDep : newDependencies) {
                    if (!seenModels.add(newDep)) continue;
                    dependencies.push(newDep);
                }
            }
            if (shouldWrap) {
                try {
                    baked = this.wrap(rootModel, baked);
                    this.handleInit(rl, baked, bakery);
                    dependencies.clear();
                }
                catch (IOException e) {
                    CTM.logger.error("Could not wrap model " + String.valueOf(rl) + ". Aborting...", (Throwable)e);
                }
            }
        }
        return baked;
    }

    private void handleInit(ResourceLocation key, BakedModel wrappedModel, ModelBakery bakery) {
        ModelCTM ctmModel;
        AbstractCTMBakedModel baked;
        IModelCTM var10;
        if (wrappedModel instanceof AbstractCTMBakedModel && (var10 = (baked = (AbstractCTMBakedModel)wrappedModel).getModel()) instanceof ModelCTM && !(ctmModel = (ModelCTM)var10).isInitialized()) {
            ((CTMModelBakeryAccessor)bakery).mfix$getBakedCache().clear();
            Function<Material, TextureAtlasSprite> spriteGetter = m -> Minecraft.m_91087_().m_91304_().m_119428_(m.m_119193_()).m_118316_(m.m_119203_());
            ModelBakery modelBakery = bakery;
            Objects.requireNonNull(modelBakery);
            ModelBakery.ModelBakerImpl baker = new ModelBakery.ModelBakerImpl(modelBakery, ($, m) -> (TextureAtlasSprite)spriteGetter.apply((Material)m), key);
            ((IModelBakerImpl)baker).mfix$ignoreCache();
            ctmModel.bake((ModelBaker)baker, spriteGetter, (ModelState)BlockModelRotation.X0_Y0, key);
        }
    }
}

