/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.Cache
 *  com.google.common.cache.CacheBuilder
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  net.minecraft.client.resources.SkinManager
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package org.embeddedt.modernfix.common.mixin.perf.cache_profile_texture_url;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.resources.SkinManager;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={SkinManager.class})
@ClientOnlyMixin
public class SkinManagerMixin {
    @Unique
    private final Cache<MinecraftProfileTexture, String> mfix$hashCache = CacheBuilder.newBuilder().expireAfterAccess(60L, TimeUnit.SECONDS).concurrencyLevel(1).build();

    @Redirect(method={"registerTexture(Lcom/mojang/authlib/minecraft/MinecraftProfileTexture;Lcom/mojang/authlib/minecraft/MinecraftProfileTexture$Type;Lnet/minecraft/client/resources/SkinManager$SkinTextureCallback;)Lnet/minecraft/resources/ResourceLocation;"}, at=@At(value="INVOKE", target="Lcom/mojang/authlib/minecraft/MinecraftProfileTexture;getHash()Ljava/lang/String;", remap=false))
    private String useCachedHash(MinecraftProfileTexture texture) {
        String hash = (String)this.mfix$hashCache.getIfPresent((Object)texture);
        if (hash != null) {
            return hash;
        }
        try {
            return (String)this.mfix$hashCache.get((Object)texture, () -> ((MinecraftProfileTexture)texture).getHash());
        }
        catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}

