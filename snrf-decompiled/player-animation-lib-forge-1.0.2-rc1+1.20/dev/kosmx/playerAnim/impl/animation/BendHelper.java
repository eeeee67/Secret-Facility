/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.github.kosmx.bendylib.ModelPartAccessor
 *  io.github.kosmx.bendylib.impl.BendableCuboid
 *  io.github.kosmx.bendylib.impl.BendableCuboid$Builder
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.core.Direction
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.Nullable
 */
package dev.kosmx.playerAnim.impl.animation;

import dev.kosmx.playerAnim.core.util.Pair;
import dev.kosmx.playerAnim.impl.animation.IBendHelper;
import io.github.kosmx.bendylib.ModelPartAccessor;
import io.github.kosmx.bendylib.impl.BendableCuboid;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.Internal
public class BendHelper
implements IBendHelper {
    @Override
    public void bend(ModelPart modelPart, float a, float b) {
        ModelPartAccessor.optionalGetCuboid((ModelPart)modelPart, (int)0).ifPresent(mutableCuboid -> ((BendableCuboid)mutableCuboid.getAndActivateMutator("bend")).applyBend(a, b));
    }

    @Override
    public void bend(ModelPart modelPart, @Nullable Pair<Float, Float> pair) {
        if (pair != null) {
            this.bend(modelPart, pair.getLeft().floatValue(), pair.getRight().floatValue());
        } else {
            ModelPartAccessor.optionalGetCuboid((ModelPart)modelPart, (int)0).ifPresent(mutableCuboid -> mutableCuboid.getAndActivateMutator(null));
        }
    }

    @Override
    public void initBend(ModelPart modelPart, Direction direction) {
        ModelPartAccessor.optionalGetCuboid((ModelPart)modelPart, (int)0).ifPresent(mutableModelPart -> mutableModelPart.registerMutator("bend", data -> new BendableCuboid.Builder().setDirection(direction).build(data)));
    }
}

