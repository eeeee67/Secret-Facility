/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib.core.animatable;

import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;

public interface GeoAnimatable {
    public void registerControllers(AnimatableManager.ControllerRegistrar var1);

    public AnimatableInstanceCache getAnimatableInstanceCache();

    default public double getBoneResetTime() {
        return 1.0;
    }

    default public boolean shouldPlayAnimsWhileGamePaused() {
        return false;
    }

    public double getTick(Object var1);

    default public AnimatableInstanceCache animatableCacheOverride() {
        return null;
    }
}

