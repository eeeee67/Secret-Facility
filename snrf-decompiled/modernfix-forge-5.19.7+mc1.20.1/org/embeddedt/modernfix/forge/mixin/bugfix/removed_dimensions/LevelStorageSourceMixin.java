/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.storage.LevelStorageSource
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 */
package org.embeddedt.modernfix.forge.mixin.bugfix.removed_dimensions;

import net.minecraft.world.level.storage.LevelStorageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value={LevelStorageSource.class})
public class LevelStorageSourceMixin {
    @ModifyArg(method={"*"}, at=@At(value="INVOKE", target="Lcom/mojang/serialization/DataResult;getOrThrow(ZLjava/util/function/Consumer;)Ljava/lang/Object;", ordinal=0), index=0)
    private static boolean alwaysAllowPartialDimensions(boolean flag) {
        return true;
    }
}

