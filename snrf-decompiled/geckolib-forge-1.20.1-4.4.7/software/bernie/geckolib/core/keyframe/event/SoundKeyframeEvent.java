/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib.core.keyframe.event;

import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.keyframe.event.KeyFrameEvent;
import software.bernie.geckolib.core.keyframe.event.data.SoundKeyframeData;

public class SoundKeyframeEvent<T extends GeoAnimatable>
extends KeyFrameEvent<T, SoundKeyframeData> {
    public SoundKeyframeEvent(T entity, double animationTick, AnimationController<T> controller, SoundKeyframeData keyFrameData) {
        super(entity, animationTick, controller, keyFrameData);
    }

    @Override
    public SoundKeyframeData getKeyframeData() {
        return (SoundKeyframeData)super.getKeyframeData();
    }
}

