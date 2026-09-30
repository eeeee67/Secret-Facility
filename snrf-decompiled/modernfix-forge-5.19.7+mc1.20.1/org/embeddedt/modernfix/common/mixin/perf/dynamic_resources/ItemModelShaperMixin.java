/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  net.minecraft.client.renderer.ItemModelShaper
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.client.resources.model.ModelManager
 *  net.minecraft.client.resources.model.ModelResourceLocation
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.Item
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.embeddedt.modernfix.common.mixin.perf.dynamic_resources;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.embeddedt.modernfix.dynamicresources.DynamicModelCache;
import org.embeddedt.modernfix.dynamicresources.ModelLocationCache;
import org.embeddedt.modernfix.util.DynamicInt2ObjectMap;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ItemModelShaper.class})
@ClientOnlyMixin
public abstract class ItemModelShaperMixin {
    @Shadow
    @Final
    @Mutable
    private Int2ObjectMap<BakedModel> f_109389_;
    private Map<Item, ModelResourceLocation> overrideLocationsVanilla;
    private static final ModelResourceLocation SENTINEL_VANILLA = new ModelResourceLocation(new ResourceLocation("modernfix", "sentinel"), "sentinel");
    private final DynamicModelCache<Item> mfix$itemModelCache = new DynamicModelCache(k -> this.mfix$getModelForItem((Item)k), true);

    @Shadow
    public abstract ModelManager m_109393_();

    @Inject(method={"<init>"}, at={@At(value="RETURN")})
    private void replaceLocationMap(CallbackInfo ci) {
        this.overrideLocationsVanilla = new HashMap<Item, ModelResourceLocation>();
        this.f_109389_ = new DynamicInt2ObjectMap<BakedModel>(index -> this.m_109393_().m_119422_(ModelLocationCache.get(Item.m_41445_((int)index))));
    }

    @Unique
    private ModelResourceLocation mfix$getLocation(Item item) {
        ModelResourceLocation map = this.overrideLocationsVanilla.getOrDefault(item, SENTINEL_VANILLA);
        if (map == SENTINEL_VANILLA) {
            map = ModelLocationCache.get(item);
        }
        return map;
    }

    private BakedModel mfix$getModelForItem(Item item) {
        ModelResourceLocation map = this.mfix$getLocation(item);
        return map == null ? null : this.m_109393_().m_119422_(map);
    }

    @Overwrite
    public BakedModel m_109394_(Item item) {
        return this.mfix$itemModelCache.get(item);
    }

    @Overwrite
    public void m_109396_(Item item, ModelResourceLocation location) {
        this.overrideLocationsVanilla.put(item, location);
    }

    @Overwrite
    public void m_109403_() {
        this.mfix$itemModelCache.clear();
    }
}

