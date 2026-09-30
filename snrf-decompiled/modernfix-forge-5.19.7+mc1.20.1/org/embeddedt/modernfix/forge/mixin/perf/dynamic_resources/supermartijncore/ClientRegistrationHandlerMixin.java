/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.supermartijn642.core.registry.ClientRegistrationHandler
 *  com.supermartijn642.core.util.Pair
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.client.resources.model.ModelBakery
 *  net.minecraft.client.resources.model.ModelState
 *  net.minecraft.client.resources.model.UnbakedModel
 *  net.minecraft.resources.ResourceLocation
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.embeddedt.modernfix.forge.mixin.perf.dynamic_resources.supermartijncore;

import com.supermartijn642.core.registry.ClientRegistrationHandler;
import com.supermartijn642.core.util.Pair;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.resources.ResourceLocation;
import org.embeddedt.modernfix.ModernFixClient;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.embeddedt.modernfix.annotation.RequiresMod;
import org.embeddedt.modernfix.api.entrypoint.ModernFixClientIntegration;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ClientRegistrationHandler.class})
@RequiresMod(value="supermartijn642corelib")
@ClientOnlyMixin
public class ClientRegistrationHandlerMixin {
    @Shadow(remap=false)
    @Final
    private List<Pair<Supplier<Stream<ResourceLocation>>, Function<BakedModel, BakedModel>>> modelOverwrites;
    private Map<ResourceLocation, Function<BakedModel, BakedModel>> modelOverwritesByLocation = new Object2ObjectOpenHashMap();

    @Redirect(method={"handleModelBakeEvent"}, at=@At(value="FIELD", target="Lcom/supermartijn642/core/registry/ClientRegistrationHandler;modelOverwrites:Ljava/util/List;"), remap=false)
    private List<?> skipModelOverwrites(ClientRegistrationHandler h) {
        this.modelOverwritesByLocation.clear();
        for (Pair<Supplier<Stream<ResourceLocation>>, Function<BakedModel, BakedModel>> pair : this.modelOverwrites) {
            Stream locationStream = (Stream)((Supplier)pair.left()).get();
            Function swapper = (Function)pair.right();
            locationStream.forEach(l -> this.modelOverwritesByLocation.put((ResourceLocation)l, swapper));
        }
        return Collections.emptyList();
    }

    @Inject(method={"<init>"}, at={@At(value="RETURN")})
    private void registerDynBake(String modid, CallbackInfo ci) {
        ModernFixClient.CLIENT_INTEGRATIONS.add(new ModernFixClientIntegration(){

            @Override
            public BakedModel onBakedModelLoad(ResourceLocation location, UnbakedModel baseModel, BakedModel originalModel, ModelState state, ModelBakery bakery) {
                Function<BakedModel, BakedModel> replacer = ClientRegistrationHandlerMixin.this.modelOverwritesByLocation.get(location);
                if (replacer != null) {
                    return replacer.apply(originalModel);
                }
                return originalModel;
            }
        });
    }
}

