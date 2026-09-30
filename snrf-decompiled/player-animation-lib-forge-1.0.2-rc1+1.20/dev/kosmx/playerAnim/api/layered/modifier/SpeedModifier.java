/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package dev.kosmx.playerAnim.api.layered.modifier;

import dev.kosmx.playerAnim.api.TransformType;
import dev.kosmx.playerAnim.api.layered.modifier.AbstractModifier;
import dev.kosmx.playerAnim.core.util.Vec3f;
import org.jetbrains.annotations.NotNull;

public class SpeedModifier
extends AbstractModifier {
    public float speed = 1.0f;
    private float delta = 0.0f;
    private float shiftedDelta = 0.0f;

    public SpeedModifier(float speed) {
        if (!Float.isFinite(speed)) {
            throw new IllegalArgumentException("Speed must be a finite number");
        }
        this.speed = speed;
    }

    @Override
    public void tick() {
        float delta = 1.0f - this.delta;
        this.delta = 0.0f;
        this.step(delta);
    }

    @Override
    public void setupAnim(float tickDelta) {
        float delta = tickDelta - this.delta;
        this.delta = tickDelta;
        this.step(delta);
    }

    protected void step(float delta) {
        delta *= this.speed;
        delta += this.shiftedDelta;
        while (delta > 1.0f) {
            delta -= 1.0f;
            super.tick();
        }
        super.setupAnim(delta);
        this.shiftedDelta = delta;
    }

    @Override
    @NotNull
    public Vec3f get3DTransform(@NotNull String modelName, @NotNull TransformType type, float tickDelta, @NotNull Vec3f value0) {
        return super.get3DTransform(modelName, type, this.shiftedDelta, value0);
    }

    public SpeedModifier() {
    }
}

