/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.cache.RemovalCause
 *  com.google.common.cache.RemovalNotification
 *  com.mojang.blaze3d.audio.SoundBuffer
 *  net.minecraft.client.sounds.SoundBufferLibrary
 *  net.minecraft.resources.ResourceLocation
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 */
package org.embeddedt.modernfix.common.mixin.perf.dynamic_sounds;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.RemovalCause;
import com.google.common.cache.RemovalNotification;
import com.mojang.blaze3d.audio.SoundBuffer;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.sounds.SoundBufferLibrary;
import net.minecraft.resources.ResourceLocation;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={SoundBufferLibrary.class})
@ClientOnlyMixin
public abstract class SoundBufferLibraryMixin {
    private static final boolean debugDynamicSoundLoading = Boolean.getBoolean("modernfix.debugDynamicSoundLoading");
    @Shadow
    @Final
    @Mutable
    private Map<ResourceLocation, CompletableFuture<SoundBuffer>> f_120190_ = CacheBuilder.newBuilder().expireAfterAccess(300L, TimeUnit.SECONDS).concurrencyLevel(1).removalListener(this::onSoundRemoval).build().asMap();

    private <K extends ResourceLocation, V extends CompletableFuture<SoundBuffer>> void onSoundRemoval(RemovalNotification<K, V> notification) {
        if (notification.getCause() == RemovalCause.REPLACED && notification.getValue() == this.f_120190_.get(notification.getKey())) {
            return;
        }
        ((CompletableFuture)notification.getValue()).thenAccept(SoundBuffer::m_83801_);
        if (!debugDynamicSoundLoading) {
            return;
        }
        ResourceLocation k = (ResourceLocation)notification.getKey();
        if (k == null) {
            return;
        }
        ModernFix.LOGGER.warn("Evicted sound {}", (Object)k);
    }
}

