/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib.core.keyframe.event.data;

import java.util.Objects;
import software.bernie.geckolib.core.keyframe.event.data.KeyFrameData;

public class SoundKeyframeData
extends KeyFrameData {
    private final String sound;

    public SoundKeyframeData(Double startTick, String sound) {
        super(startTick);
        this.sound = sound;
    }

    public String getSound() {
        return this.sound;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getStartTick(), this.sound);
    }
}

