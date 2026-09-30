/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.eliotlash.mclib.math.IValue
 */
package software.bernie.geckolib.core.keyframe;

import com.eliotlash.mclib.math.IValue;
import software.bernie.geckolib.core.keyframe.Keyframe;
import software.bernie.geckolib.core.keyframe.KeyframeStack;

public record BoneAnimation(String boneName, KeyframeStack<Keyframe<IValue>> rotationKeyFrames, KeyframeStack<Keyframe<IValue>> positionKeyFrames, KeyframeStack<Keyframe<IValue>> scaleKeyFrames) {
}

