/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib.core.keyframe;

import software.bernie.geckolib.core.keyframe.Keyframe;

public record KeyframeLocation<T extends Keyframe<?>>(T keyframe, double startTick) {
}

