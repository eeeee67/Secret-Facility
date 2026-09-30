/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package dev.kosmx.playerAnim.impl;

import dev.kosmx.playerAnim.api.IPlayer;
import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.impl.animation.AnimationApplier;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.Internal
public interface IAnimatedPlayer
extends IPlayer {
    @Deprecated(forRemoval=true)
    default public AnimationApplier getAnimation() {
        return this.playerAnimator_getAnimation();
    }

    public AnimationApplier playerAnimator_getAnimation();

    @Nullable
    public IAnimation playerAnimator_getAnimation(@NotNull ResourceLocation var1);

    @Nullable
    public IAnimation playerAnimator_setAnimation(@NotNull ResourceLocation var1, @Nullable IAnimation var2);
}

