/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.core.Vec3i
 */
package team.creative.creativecore.common.util.math.transformation;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import team.creative.creativecore.common.util.math.vec.Vec3d;
import team.creative.creativecore.common.util.math.vec.Vec3f;

public class Mirror {
    public static Direction mirror(Direction facing, Direction.Axis axis) {
        if (facing.m_122434_() == axis) {
            return facing.m_122424_();
        }
        return facing;
    }

    public static Vec3i mirror(Vec3i vec, Direction.Axis axis) {
        return switch (axis) {
            default -> throw new IncompatibleClassChangeError();
            case Direction.Axis.X -> new Vec3i(-vec.m_123341_(), vec.m_123342_(), vec.m_123343_());
            case Direction.Axis.Y -> new Vec3i(vec.m_123341_(), -vec.m_123342_(), vec.m_123343_());
            case Direction.Axis.Z -> new Vec3i(vec.m_123341_(), vec.m_123342_(), -vec.m_123343_());
        };
    }

    public static BlockPos mirror(BlockPos vec, Direction.Axis axis) {
        return switch (axis) {
            default -> throw new IncompatibleClassChangeError();
            case Direction.Axis.X -> new BlockPos(-vec.m_123341_(), vec.m_123342_(), vec.m_123343_());
            case Direction.Axis.Y -> new BlockPos(vec.m_123341_(), -vec.m_123342_(), vec.m_123343_());
            case Direction.Axis.Z -> new BlockPos(vec.m_123341_(), vec.m_123342_(), -vec.m_123343_());
        };
    }

    public static void mirror(Vec3d vec, Direction.Axis axis) {
        switch (axis) {
            case X: {
                vec.x = -vec.x;
                break;
            }
            case Y: {
                vec.y = -vec.y;
                break;
            }
            case Z: {
                vec.z = -vec.z;
            }
        }
    }

    public static void mirror(Vec3f vec, Direction.Axis axis) {
        switch (axis) {
            case X: {
                vec.x = -vec.x;
                break;
            }
            case Y: {
                vec.y = -vec.y;
                break;
            }
            case Z: {
                vec.z = -vec.z;
            }
        }
    }
}

