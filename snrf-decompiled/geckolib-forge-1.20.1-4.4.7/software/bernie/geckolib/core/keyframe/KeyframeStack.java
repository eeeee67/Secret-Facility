/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 */
package software.bernie.geckolib.core.keyframe;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import software.bernie.geckolib.core.keyframe.Keyframe;

public record KeyframeStack<T extends Keyframe<?>>(List<T> xKeyframes, List<T> yKeyframes, List<T> zKeyframes) {
    public KeyframeStack() {
        this((List<T>)new ObjectArrayList(), (List<T>)new ObjectArrayList(), (List<T>)new ObjectArrayList());
    }

    public static <F extends Keyframe<?>> KeyframeStack<F> from(KeyframeStack<F> otherStack) {
        return new KeyframeStack(otherStack.xKeyframes, otherStack.yKeyframes, otherStack.zKeyframes);
    }

    public double getLastKeyframeTime() {
        double xTime = 0.0;
        double yTime = 0.0;
        double zTime = 0.0;
        for (Keyframe frame : this.xKeyframes()) {
            xTime += frame.length();
        }
        for (Keyframe frame : this.yKeyframes()) {
            yTime += frame.length();
        }
        for (Keyframe frame : this.zKeyframes()) {
            zTime += frame.length();
        }
        return Math.max(xTime, Math.max(yTime, zTime));
    }
}

