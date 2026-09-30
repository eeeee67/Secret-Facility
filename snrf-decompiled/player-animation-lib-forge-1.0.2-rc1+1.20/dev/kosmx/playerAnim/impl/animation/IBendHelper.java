/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.model.geom.ModelPart
 *  net.minecraft.core.Direction
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package dev.kosmx.playerAnim.impl.animation;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kosmx.playerAnim.core.util.Pair;
import dev.kosmx.playerAnim.impl.Helper;
import dev.kosmx.playerAnim.impl.animation.BendHelper;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;

@ApiStatus.Internal
public interface IBendHelper {
    public static final IBendHelper INSTANCE = Helper.isBendEnabled() ? new BendHelper() : new DummyBendable();

    public static void rotateMatrixStack(PoseStack matrices, Pair<Float, Float> pair) {
        float offset = 0.375f;
        matrices.m_252880_(0.0f, offset, 0.0f);
        float bend = pair.getRight().floatValue();
        float axisf = -pair.getLeft().floatValue();
        Vector3f axis = new Vector3f((float)Math.cos(axisf), 0.0f, (float)Math.sin(axisf));
        matrices.m_252781_(new Quaternionf().rotateAxis(bend, (Vector3fc)axis));
        matrices.m_252880_(0.0f, -offset, 0.0f);
    }

    public void bend(ModelPart var1, float var2, float var3);

    public void bend(ModelPart var1, @Nullable Pair<Float, Float> var2);

    public void initBend(ModelPart var1, Direction var2);

    public static class DummyBendable
    implements IBendHelper {
        @Override
        public void bend(ModelPart modelPart, float a, float b) {
        }

        @Override
        public void bend(ModelPart modelPart, @Nullable Pair<Float, Float> pair) {
        }

        @Override
        public void initBend(ModelPart modelPart, Direction direction) {
        }
    }
}

