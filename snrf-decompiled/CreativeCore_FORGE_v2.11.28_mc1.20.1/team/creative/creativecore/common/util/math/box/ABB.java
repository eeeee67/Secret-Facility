/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 *  org.jetbrains.annotations.Nullable
 */
package team.creative.creativecore.common.util.math.box;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import team.creative.creativecore.common.util.math.base.Axis;
import team.creative.creativecore.common.util.math.base.Facing;
import team.creative.creativecore.common.util.math.box.BoxCorner;
import team.creative.creativecore.common.util.math.box.BoxUtils;
import team.creative.creativecore.common.util.math.collision.CollisionCoordinator;
import team.creative.creativecore.common.util.math.matrix.IVecOrigin;
import team.creative.creativecore.common.util.math.vec.Vec3d;

public class ABB {
    public double minX;
    public double minY;
    public double minZ;
    public double maxX;
    public double maxY;
    public double maxZ;

    public static double min(AABB bb, Direction.Axis axis) {
        return switch (axis) {
            default -> throw new IncompatibleClassChangeError();
            case Direction.Axis.X -> bb.f_82288_;
            case Direction.Axis.Y -> bb.f_82289_;
            case Direction.Axis.Z -> bb.f_82290_;
        };
    }

    public static double max(AABB bb, Direction.Axis axis) {
        return switch (axis) {
            default -> throw new IncompatibleClassChangeError();
            case Direction.Axis.X -> bb.f_82291_;
            case Direction.Axis.Y -> bb.f_82292_;
            case Direction.Axis.Z -> bb.f_82293_;
        };
    }

    public static double min(AABB bb, Axis axis) {
        return switch (axis) {
            default -> throw new IncompatibleClassChangeError();
            case Axis.X -> bb.f_82288_;
            case Axis.Y -> bb.f_82289_;
            case Axis.Z -> bb.f_82290_;
        };
    }

    public static double max(AABB bb, Axis axis) {
        return switch (axis) {
            default -> throw new IncompatibleClassChangeError();
            case Axis.X -> bb.f_82291_;
            case Axis.Y -> bb.f_82292_;
            case Axis.Z -> bb.f_82293_;
        };
    }

    public double get(AABB bb, Facing facing) {
        return switch (facing) {
            default -> throw new IncompatibleClassChangeError();
            case Facing.EAST -> bb.f_82291_;
            case Facing.WEST -> bb.f_82288_;
            case Facing.UP -> bb.f_82292_;
            case Facing.DOWN -> bb.f_82289_;
            case Facing.SOUTH -> bb.f_82293_;
            case Facing.NORTH -> bb.f_82290_;
        };
    }

    public static ABB createEmptyBox() {
        return new ABB(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY);
    }

    @Nullable
    public static BlockHitResult clip(Iterable<ABB> boxes, Vec3 pos, Vec3 look, BlockPos blockPos) {
        BlockHitResult hit = null;
        double distance = Double.POSITIVE_INFINITY;
        for (ABB box : boxes) {
            double tempDistance;
            BlockHitResult temp = box.rayTrace(pos, look, blockPos);
            if (temp == null || !((tempDistance = pos.m_82557_(temp.m_82450_())) < distance)) continue;
            hit = temp;
            distance = tempDistance;
        }
        return hit;
    }

    public ABB(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        this.minX = minX;
        this.minY = minY;
        this.minZ = minZ;
        this.maxX = maxX;
        this.maxY = maxY;
        this.maxZ = maxZ;
    }

    public ABB(AABB bb) {
        this(bb.f_82288_, bb.f_82289_, bb.f_82290_, bb.f_82291_, bb.f_82292_, bb.f_82293_);
    }

    public ABB(ABB bb) {
        this(bb.minX, bb.minY, bb.minZ, bb.maxX, bb.maxY, bb.maxZ);
    }

    public double get(Facing facing) {
        return switch (facing) {
            default -> throw new IncompatibleClassChangeError();
            case Facing.EAST -> this.maxX;
            case Facing.WEST -> this.minX;
            case Facing.UP -> this.maxY;
            case Facing.DOWN -> this.minY;
            case Facing.SOUTH -> this.maxZ;
            case Facing.NORTH -> this.minZ;
        };
    }

    public double min(Direction.Axis axis) {
        return switch (axis) {
            default -> throw new IncompatibleClassChangeError();
            case Direction.Axis.X -> this.minX;
            case Direction.Axis.Y -> this.minY;
            case Direction.Axis.Z -> this.minZ;
        };
    }

    public double max(Direction.Axis axis) {
        return switch (axis) {
            default -> throw new IncompatibleClassChangeError();
            case Direction.Axis.X -> this.maxX;
            case Direction.Axis.Y -> this.maxY;
            case Direction.Axis.Z -> this.maxZ;
        };
    }

    public double min(Axis axis) {
        return switch (axis) {
            default -> throw new IncompatibleClassChangeError();
            case Axis.X -> this.minX;
            case Axis.Y -> this.minY;
            case Axis.Z -> this.minZ;
        };
    }

    public double max(Axis axis) {
        return switch (axis) {
            default -> throw new IncompatibleClassChangeError();
            case Axis.X -> this.maxX;
            case Axis.Y -> this.maxY;
            case Axis.Z -> this.maxZ;
        };
    }

    public Vec3d corner(BoxCorner corner) {
        return new Vec3d(this.cornerX(corner), this.cornerY(corner), this.cornerZ(corner));
    }

    public double cornerValue(AABB bb, BoxCorner corner, Axis axis) {
        return this.get(corner.getFacing(axis));
    }

    public double cornerX(BoxCorner corner) {
        return this.get(corner.x);
    }

    public double cornerY(BoxCorner corner) {
        return this.get(corner.y);
    }

    public double cornerZ(BoxCorner corner) {
        return this.get(corner.z);
    }

    public boolean intersectsWithAxis(Axis axis, AABB bb2) {
        return switch (axis) {
            default -> throw new IncompatibleClassChangeError();
            case Axis.X -> {
                if (this.minY < bb2.f_82292_ && this.maxY > bb2.f_82289_ && this.minZ < bb2.f_82293_ && this.maxZ > bb2.f_82290_) {
                    yield true;
                }
                yield false;
            }
            case Axis.Y -> {
                if (this.minX < bb2.f_82291_ && this.maxX > bb2.f_82288_ && this.minZ < bb2.f_82293_ && this.maxZ > bb2.f_82290_) {
                    yield true;
                }
                yield false;
            }
            case Axis.Z -> this.minX < bb2.f_82291_ && this.maxX > bb2.f_82288_ && this.minY < bb2.f_82292_ && this.maxY > bb2.f_82289_;
        };
    }

    public boolean intersectsWithAxis(Axis axis, ABB bb2) {
        return switch (axis) {
            default -> throw new IncompatibleClassChangeError();
            case Axis.X -> {
                if (this.minY < bb2.maxY && this.maxY > bb2.minY && this.minZ < bb2.maxZ && this.maxZ > bb2.minZ) {
                    yield true;
                }
                yield false;
            }
            case Axis.Y -> {
                if (this.minX < bb2.maxX && this.maxX > bb2.minX && this.minZ < bb2.maxZ && this.maxZ > bb2.minZ) {
                    yield true;
                }
                yield false;
            }
            case Axis.Z -> this.minX < bb2.maxX && this.maxX > bb2.minX && this.minY < bb2.maxY && this.maxY > bb2.minY;
        };
    }

    public boolean intersectsWithAxis(Axis one, Axis two, double valueOne, double valueTwo) {
        return this.min(one) < valueOne && this.max(one) > valueOne && this.min(two) < valueTwo && this.max(two) > valueTwo;
    }

    public double calculateAxisOffset(Axis axis, Axis one, Axis two, AABB other, double offset) {
        if (this.intersectsWithAxis(axis, other)) {
            double newDistance;
            if (offset > 0.0 && ABB.max(other, axis) <= this.min(axis)) {
                double newDistance2 = this.min(axis) - ABB.max(other, axis);
                if (newDistance2 < offset) {
                    return newDistance2;
                }
            } else if (offset < 0.0 && ABB.min(other, axis) >= this.max(axis) && (newDistance = this.max(axis) - ABB.min(other, axis)) > offset) {
                return newDistance;
            }
        }
        return offset;
    }

    public ABB copy() {
        return new ABB(this);
    }

    public void move(double x, double y, double z) {
        this.minX += x;
        this.minY += y;
        this.minZ += z;
        this.maxX += x;
        this.maxY += y;
        this.maxZ += z;
    }

    public ABB moveCopy(double x, double y, double z) {
        ABB bb = this.copy();
        bb.move(x, y, z);
        return bb;
    }

    public Vec3d[] getCorners() {
        Vec3d[] corners = new Vec3d[BoxCorner.values().length];
        for (int i = 0; i < corners.length; ++i) {
            corners[i] = this.corner(BoxCorner.values()[i]);
        }
        return corners;
    }

    public Vec3d[] getRotatedCorners(IVecOrigin origin) {
        Vec3d[] corners = this.getCorners();
        for (int i = 0; i < corners.length; ++i) {
            origin.transformPointToWorld(corners[i]);
        }
        return corners;
    }

    public Vec3d[] getOuterCorner(Facing facing, IVecOrigin origin, double minOne, double minTwo, double maxOne, double maxTwo) {
        Vec3d[] corners = this.getCorners();
        double value = 0.0;
        Enum selected = null;
        Axis axis = facing.axis;
        for (int i = 0; i < corners.length; ++i) {
            Vec3d vec = corners[i];
            origin.transformPointToWorld(vec);
            double vectorValue = vec.get(axis);
            if (selected != null && !(facing.positive ? vectorValue > value : vectorValue < value)) continue;
            selected = BoxCorner.values()[i];
            value = vectorValue;
        }
        return new Vec3d[]{corners[selected.ordinal()], corners[((BoxCorner)selected).neighborOne.ordinal()], corners[((BoxCorner)selected).neighborTwo.ordinal()], corners[((BoxCorner)selected).neighborThree.ordinal()]};
    }

    public void include(Vec3d vec) {
        this.minX = Math.min(this.minX, vec.x);
        this.minY = Math.min(this.minY, vec.y);
        this.minZ = Math.min(this.minZ, vec.z);
        this.maxX = Math.max(this.maxX, vec.x);
        this.maxY = Math.max(this.maxY, vec.y);
        this.maxZ = Math.max(this.maxZ, vec.z);
    }

    public void include(Facing facing, double value) {
        switch (facing) {
            case EAST: {
                this.maxX = Math.max(this.maxX, value);
                break;
            }
            case WEST: {
                this.minX = Math.min(this.minX, value);
                break;
            }
            case UP: {
                this.maxY = Math.max(this.maxY, value);
                break;
            }
            case DOWN: {
                this.minY = Math.min(this.minY, value);
                break;
            }
            case SOUTH: {
                this.maxZ = Math.max(this.maxZ, value);
                break;
            }
            case NORTH: {
                this.minZ = Math.min(this.minZ, value);
            }
        }
    }

    public AABB toVanilla() {
        return new AABB(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
    }

    public BlockHitResult rayTrace(Vec3 pos, Vec3 look, BlockPos blockPos) {
        double[] time = new double[]{1.0};
        double x = look.f_82479_ - pos.f_82479_;
        double y = look.f_82480_ - pos.f_82480_;
        double z = look.f_82481_ - pos.f_82481_;
        Facing facing = this.clipFacing(pos, time, null, x, y, z, blockPos);
        if (facing == null) {
            return null;
        }
        return new BlockHitResult(pos.m_82520_(x * time[0], y * time[0], z * time[0]), facing.toVanilla(), blockPos, false);
    }

    private Facing clipFacing(Vec3 pos, double[] time, Facing facing, double x, double y, double z, BlockPos blockPos) {
        for (int i = 0; i < Facing.VALUES.length; ++i) {
            Facing toClip = Facing.VALUES[i];
            if (!(toClip.positive ? toClip.axis.get(x, y, z) < 1.0E-7 : toClip.axis.get(x, y, z) > 1.0E-7)) continue;
            facing = this.clipPoint(time, facing, toClip, x, y, z, pos, blockPos);
        }
        return facing;
    }

    private Facing clipPoint(double[] time, Facing original, Facing toClip, double x, double y, double z, Vec3 pos, BlockPos blockPos) {
        double d0 = (this.get(toClip) + (double)blockPos.m_123304_(toClip.axis.toVanilla()) - pos.m_82507_(toClip.axis.toVanilla())) / toClip.axis.get(x, y, z);
        double d1 = pos.m_82507_(toClip.one().toVanilla()) + d0 * toClip.one().get(x, y, z);
        double d2 = pos.m_82507_(toClip.two().toVanilla()) + d0 * toClip.two().get(x, y, z);
        if (0.0 < d0 && d0 < time[0] && this.min(toClip.one()) + (double)blockPos.m_123304_(toClip.one().toVanilla()) - 1.0E-7 < d1 && d1 < this.max(toClip.one()) + (double)blockPos.m_123304_(toClip.one().toVanilla()) + 1.0E-7 && this.min(toClip.two()) + (double)blockPos.m_123304_(toClip.two().toVanilla()) - 1.0E-7 < d2 && d2 < this.max(toClip.two()) + (double)blockPos.m_123304_(toClip.two().toVanilla()) + 1.0E-7) {
            time[0] = d0;
            return toClip;
        }
        return original;
    }

    public ABB createRotatedSurrounding(CollisionCoordinator coordinator) {
        Vec3d[] corners = this.getRotatedCorners(coordinator.original());
        ABB bb = ABB.createEmptyBox();
        for (int i = 0; i < corners.length; ++i) {
            Vec3d vec = corners[i];
            bb.include(vec);
            if (coordinator.hasOnlyTranslation()) {
                vec.add(coordinator.translation);
                bb.include(vec);
                continue;
            }
            BoxUtils.includeMaxRotationInBox(bb, new Vec3d(vec), Axis.X, coordinator);
            BoxUtils.includeMaxRotationInBox(bb, new Vec3d(vec), Axis.Y, coordinator);
            BoxUtils.includeMaxRotationInBox(bb, new Vec3d(vec), Axis.Z, coordinator);
            coordinator.transform(vec, 1.0);
            bb.include(vec);
        }
        return bb;
    }

    public ABB createRotatedSurroundingInverseInternal(CollisionCoordinator coordinator) {
        Vec3d[] corners = this.getCorners();
        ABB bb = ABB.createEmptyBox();
        for (int i = 0; i < corners.length; ++i) {
            Vec3d vec = corners[i];
            bb.include(vec);
            if (coordinator.hasOnlyTranslation()) {
                vec.sub(coordinator.translation);
                bb.include(vec);
                continue;
            }
            BoxUtils.includeMaxRotationInBoxInverse(bb, new Vec3d(vec), Axis.X, coordinator);
            BoxUtils.includeMaxRotationInBoxInverse(bb, new Vec3d(vec), Axis.Y, coordinator);
            BoxUtils.includeMaxRotationInBoxInverse(bb, new Vec3d(vec), Axis.Z, coordinator);
            coordinator.transformInverted(vec, 1.0);
            bb.include(vec);
        }
        return bb;
    }

    public boolean contains(Vec3d vec) {
        return this.contains(vec.x, vec.y, vec.z);
    }

    public boolean contains(Vec3 vec) {
        return this.contains(vec.f_82479_, vec.f_82480_, vec.f_82481_);
    }

    public boolean intersectsPrecise(AABB bb) {
        return this.intersects(bb.f_82288_, bb.f_82289_, bb.f_82290_, bb.f_82291_, bb.f_82292_, bb.f_82293_);
    }

    public boolean intersects(AABB bb) {
        return this.intersects(bb.f_82288_, bb.f_82289_, bb.f_82290_, bb.f_82291_, bb.f_82292_, bb.f_82293_);
    }

    public boolean intersects(ABB bb) {
        return this.intersects(bb.minX, bb.minY, bb.minZ, bb.maxX, bb.maxY, bb.maxZ);
    }

    public boolean intersects(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        return this.minX < maxX && this.maxX > minX && this.minY < maxY && this.maxY > minY && this.minZ < maxZ && this.maxZ > minZ;
    }

    public boolean intersects(Vec3 vec1, Vec3 vec2) {
        return this.intersects(Math.min(vec1.f_82479_, vec2.f_82479_), Math.min(vec1.f_82480_, vec2.f_82480_), Math.min(vec1.f_82481_, vec2.f_82481_), Math.max(vec1.f_82479_, vec2.f_82479_), Math.max(vec1.f_82480_, vec2.f_82480_), Math.max(vec1.f_82481_, vec2.f_82481_));
    }

    public boolean contains(double x, double y, double z) {
        return x >= this.minX && x < this.maxX && y >= this.minY && y < this.maxY && z >= this.minZ && z < this.maxZ;
    }

    public Vec3 getCenter() {
        return new Vec3(Mth.m_14139_((double)0.5, (double)this.minX, (double)this.maxX), Mth.m_14139_((double)0.5, (double)this.minY, (double)this.maxY), Mth.m_14139_((double)0.5, (double)this.minZ, (double)this.maxZ));
    }

    public String toString() {
        return "ABB[" + this.minX + ", " + this.minY + ", " + this.minZ + "] -> [" + this.maxX + ", " + this.maxY + ", " + this.maxZ + "]";
    }

    public boolean equals(AABB bb) {
        return this.minX == bb.f_82288_ && this.minY == bb.f_82289_ && this.minZ == bb.f_82290_ && this.maxX == bb.f_82291_ && this.maxY == bb.f_82292_ && this.maxZ == bb.f_82293_;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ABB) {
            ABB bb = (ABB)obj;
            return this.minX == bb.minX && this.minY == bb.minY && this.minZ == bb.minZ && this.maxX == bb.maxX && this.maxY == bb.maxY && this.maxZ == bb.maxZ;
        }
        return false;
    }

    protected ABB combine(ABB box) {
        boolean z;
        boolean x = this.minX == box.minX && this.maxX == box.maxX;
        boolean y = this.minY == box.minY && this.maxY == box.maxY;
        boolean bl = z = this.minZ == box.minZ && this.maxZ == box.maxZ;
        if (x && y && z) {
            return this;
        }
        if (x && y) {
            if (this.minZ == box.maxZ) {
                return new ABB(this.minX, this.minY, box.minZ, this.maxX, this.maxY, this.maxZ);
            }
            if (this.maxZ == box.minZ) {
                return new ABB(this.minX, this.minY, this.minZ, this.maxX, this.maxY, box.maxZ);
            }
        }
        if (x && z) {
            if (this.minY == box.maxY) {
                return new ABB(this.minX, box.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
            }
            if (this.maxY == box.minY) {
                return new ABB(this.minX, this.minY, this.minZ, this.maxX, box.maxY, this.maxZ);
            }
        }
        if (y && z) {
            if (this.minX == box.maxX) {
                return new ABB(box.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
            }
            if (this.maxX == box.minX) {
                return new ABB(this.minX, this.minY, this.minZ, box.maxX, this.maxY, this.maxZ);
            }
        }
        return null;
    }
}

