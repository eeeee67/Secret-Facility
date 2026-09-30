/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.world.level.chunk.LightChunkGetter
 *  net.minecraft.world.level.lighting.LevelLightEngine
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.embeddedt.modernfix.common.mixin.bugfix.world_leaks;

import java.util.concurrent.atomic.AtomicReferenceArray;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.chunk.LightChunkGetter;
import net.minecraft.world.level.lighting.LevelLightEngine;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Minecraft.class})
@ClientOnlyMixin
public class MinecraftMixin {
    @Shadow
    @Nullable
    public ClientLevel f_91073_;

    @Inject(method={"clearLevel(Lnet/minecraft/client/gui/screens/Screen;)V"}, at={@At(value="FIELD", opcode=181, target="Lnet/minecraft/client/Minecraft;level:Lnet/minecraft/client/multiplayer/ClientLevel;")})
    private void clearLevelDataForLeaks(CallbackInfo ci) {
        if (this.f_91073_ != null) {
            try {
                AtomicReferenceArray chunks = this.f_91073_.m_7726_().f_104410_.f_104466_;
                for (int i = 0; i < chunks.length(); ++i) {
                    chunks.set(i, null);
                }
                this.f_91073_.m_7726_().f_104409_ = new LevelLightEngine((LightChunkGetter)this.f_91073_.m_7726_(), false, false);
                this.f_91073_.f_151512_.clear();
            }
            catch (RuntimeException e) {
                ModernFix.LOGGER.error("Exception clearing level data", (Throwable)e);
            }
        }
    }
}

