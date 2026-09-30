/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib.core.keyframe;

import software.bernie.geckolib.core.keyframe.Keyframe;

public record AnimationPoint(Keyframe<?> keyFrame, double currentTick, double transitionLength, double animationStartValue, double animationEndValue) {
    @Override
    public String toString() {
        return "Tick: " + this.currentTick + " | Transition Length: " + this.transitionLength + " | Start Value: " + this.animationStartValue + " | End Value: " + this.animationEndValue;
    }
}

