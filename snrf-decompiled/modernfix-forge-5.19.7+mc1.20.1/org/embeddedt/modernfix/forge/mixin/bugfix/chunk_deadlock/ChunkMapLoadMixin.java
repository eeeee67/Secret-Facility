/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  net.minecraft.server.level.ChunkHolder
 *  net.minecraft.server.level.ChunkMap
 *  net.minecraft.world.level.chunk.LevelChunk
 *  net.minecraftforge.fml.util.ObfuscationReflectionHelper
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 */
package org.embeddedt.modernfix.forge.mixin.bugfix.chunk_deadlock;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.lang.reflect.Field;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraftforge.fml.util.ObfuscationReflectionHelper;
import org.embeddedt.modernfix.ModernFix;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={ChunkMap.class})
public abstract class ChunkMapLoadMixin {
    private static final Field currentlyLoadingField = ObfuscationReflectionHelper.findField(ChunkHolder.class, (String)"currentlyLoading");

    @Shadow
    @Nullable
    protected abstract ChunkHolder m_140327_(long var1);

    private static void setCurrentlyLoading(ChunkHolder holder, LevelChunk value) {
        try {
            currentlyLoadingField.set(holder, value);
        }
        catch (ReflectiveOperationException e) {
            e.printStackTrace();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @WrapOperation(method={"*"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/chunk/LevelChunk;runPostLoad()V")})
    private void setCurrentLoadingThenPostLoad(LevelChunk chunk, Operation<Void> operation) {
        ChunkHolder holder = this.m_140327_(chunk.m_7697_().m_45588_());
        if (holder != null) {
            LevelChunk prevLoading = null;
            try {
                prevLoading = (LevelChunk)currentlyLoadingField.get(holder);
            }
            catch (ReflectiveOperationException e) {
                e.printStackTrace();
            }
            try {
                ChunkMapLoadMixin.setCurrentlyLoading(holder, chunk);
                operation.call(new Object[]{chunk});
            }
            finally {
                ChunkMapLoadMixin.setCurrentlyLoading(holder, prevLoading);
            }
        }
        ModernFix.LOGGER.warn("Unable to find chunk holder for loading chunk");
        operation.call(new Object[]{chunk});
    }
}

