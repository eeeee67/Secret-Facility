/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib.core.animatable.model;

import java.util.Optional;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.model.CoreBakedGeoModel;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.Animation;
import software.bernie.geckolib.core.animation.AnimationProcessor;
import software.bernie.geckolib.core.animation.AnimationState;

public interface CoreGeoModel<E extends GeoAnimatable> {
    public CoreBakedGeoModel getBakedGeoModel(String var1);

    default public Optional<? extends CoreGeoBone> getBone(String name) {
        return Optional.ofNullable(this.getAnimationProcessor().getBone(name));
    }

    public AnimationProcessor<E> getAnimationProcessor();

    public Animation getAnimation(E var1, String var2);

    public void handleAnimations(E var1, long var2, AnimationState<E> var4);

    default public void setCustomAnimations(E animatable, long instanceId, AnimationState<E> animationState) {
    }

    default public void applyMolangQueries(E animatable, double animTime) {
    }
}

