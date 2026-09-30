/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.AABB
 */
package team.creative.creativecore.common.util.math.collision;

import net.minecraft.world.phys.AABB;
import team.creative.creativecore.common.util.math.base.Facing;
import team.creative.creativecore.common.util.math.box.ABB;
import team.creative.creativecore.common.util.math.box.BoxFace;
import team.creative.creativecore.common.util.math.box.BoxUtils;
import team.creative.creativecore.common.util.math.collision.CollidingPlane;
import team.creative.creativecore.common.util.math.collision.CollisionCoordinator;
import team.creative.creativecore.common.util.math.utils.BooleanUtils;
import team.creative.creativecore.common.util.math.vec.Vec3d;

public class PlaneCache {
    public final CollidingPlane[] planes;
    public final Vec3d center;
    public final double radiusSquared;
    public final AABB bb;

    public PlaneCache(AABB box, CollisionCoordinator coordinator) {
        this.bb = box;
        double halfSizeX = (box.f_82291_ - box.f_82288_) * 0.5;
        double halfSizeY = (box.f_82292_ - box.f_82289_) * 0.5;
        double halfSizeZ = (box.f_82293_ - box.f_82290_) * 0.5;
        this.radiusSquared = halfSizeX * halfSizeX + halfSizeY * halfSizeY + halfSizeZ * halfSizeZ;
        this.center = new Vec3d(box.f_82288_ + halfSizeX, box.f_82289_ + halfSizeY, box.f_82290_ + halfSizeZ);
        this.planes = this.calculatePlanes(coordinator);
    }

    protected CollidingPlane[] calculatePlanes(CollisionCoordinator coordinator) {
        boolean north;
        Vec3d[] corners = BoxUtils.getRotatedCorners(this.bb, coordinator.original());
        boolean east = coordinator.offX > 0.0;
        boolean west = coordinator.offY < 0.0;
        boolean up = coordinator.offY > 0.0;
        boolean down = coordinator.offY < 0.0;
        boolean south = coordinator.offZ > 0.0;
        boolean bl = north = coordinator.offZ < 0.0;
        if (coordinator.hasRotY || coordinator.hasRotZ) {
            west = true;
            east = true;
        }
        if (coordinator.hasRotX || coordinator.hasRotZ) {
            down = true;
            up = true;
        }
        if (coordinator.hasRotX || coordinator.hasRotY) {
            north = true;
            south = true;
        }
        CollidingPlane[] planes = new CollidingPlane[BooleanUtils.countTrue(east, west, up, down, south, north)];
        int index = 0;
        if (east) {
            planes[index] = new CollidingPlane(this.bb, Facing.EAST, this, corners, BoxFace.get((Facing)Facing.EAST).corners);
            ++index;
        }
        if (west) {
            planes[index] = new CollidingPlane(this.bb, Facing.WEST, this, corners, BoxFace.get((Facing)Facing.WEST).corners);
            ++index;
        }
        if (up) {
            planes[index] = new CollidingPlane(this.bb, Facing.UP, this, corners, BoxFace.get((Facing)Facing.UP).corners);
            ++index;
        }
        if (down) {
            planes[index] = new CollidingPlane(this.bb, Facing.DOWN, this, corners, BoxFace.get((Facing)Facing.DOWN).corners);
            ++index;
        }
        if (south) {
            planes[index] = new CollidingPlane(this.bb, Facing.SOUTH, this, corners, BoxFace.get((Facing)Facing.SOUTH).corners);
            ++index;
        }
        if (north) {
            planes[index] = new CollidingPlane(this.bb, Facing.NORTH, this, corners, BoxFace.get((Facing)Facing.NORTH).corners);
            ++index;
        }
        return planes;
    }

    public double getPushOutScale(double minScale, ABB fakeBox, Vec3d pushVec) {
        boolean pushZ;
        double scale = Double.MAX_VALUE;
        boolean pushX = pushVec.x != 0.0;
        boolean pushY = pushVec.y != 0.0;
        boolean bl = pushZ = pushVec.z != 0.0;
        if (pushX) {
            scale = pushVec.x > 0.0 ? Math.min(scale, Math.abs((this.bb.f_82291_ - fakeBox.minX) / pushVec.x)) : Math.min(scale, Math.abs((this.bb.f_82288_ - fakeBox.maxX) / pushVec.x));
        }
        if (pushY) {
            scale = pushVec.y > 0.0 ? Math.min(scale, Math.abs((this.bb.f_82292_ - fakeBox.minY) / pushVec.y)) : Math.min(scale, Math.abs((this.bb.f_82289_ - fakeBox.maxY) / pushVec.y));
        }
        if (pushZ) {
            scale = pushVec.z > 0.0 ? Math.min(scale, Math.abs((this.bb.f_82293_ - fakeBox.minZ) / pushVec.z)) : Math.min(scale, Math.abs((this.bb.f_82290_ - fakeBox.maxZ) / pushVec.z));
        }
        if (scale <= minScale) {
            return minScale;
        }
        return scale;
    }
}

