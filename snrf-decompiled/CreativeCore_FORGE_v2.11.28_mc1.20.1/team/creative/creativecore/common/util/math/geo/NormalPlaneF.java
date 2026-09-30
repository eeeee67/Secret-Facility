/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.util.math.geo;

import team.creative.creativecore.common.util.math.base.Axis;
import team.creative.creativecore.common.util.math.base.Facing;
import team.creative.creativecore.common.util.math.geo.Ray3f;
import team.creative.creativecore.common.util.math.geo.VectorFan;
import team.creative.creativecore.common.util.math.vec.Vec3f;
import team.creative.creativecore.common.util.math.vec.VectorUtils;

public class NormalPlaneF {
    public final Vec3f normal;
    public final Vec3f origin;

    public NormalPlaneF(Vec3f origin, Vec3f normal) {
        this.origin = origin;
        this.normal = new Vec3f(normal);
        this.normal.normalize();
    }

    public NormalPlaneF(Facing facing) {
        this.origin = new Vec3f();
        this.normal = new Vec3f();
        this.normal.set(facing.axis, (float)facing.offset());
    }

    public NormalPlaneF(Axis axis, float value, Facing facing) {
        this.origin = new Vec3f();
        this.origin.set(axis, value);
        this.normal = new Vec3f();
        this.normal.set(facing.axis, (float)facing.offset());
    }

    public boolean isInvalid() {
        return Float.isNaN(this.normal.x) || Float.isNaN(this.normal.y) || Float.isNaN(this.normal.z);
    }

    public Boolean isInFront(Vec3f vec) {
        return this.isInFront(vec, 1.0E-7f);
    }

    public Boolean isInFront(Vec3f vec, float epsilon) {
        Vec3f temp = new Vec3f(vec);
        temp.sub(this.origin);
        float result = this.normal.dot(temp);
        if (result < 0.0f ? result > -epsilon : result < epsilon) {
            return null;
        }
        return result > 0.0f;
    }

    public boolean cuts(VectorFan strip) {
        boolean front = false;
        boolean back = false;
        for (int i = 0; i < strip.count(); ++i) {
            Boolean result = this.isInFront(strip.get(i));
            if (result == null) {
                return true;
            }
            if (result.booleanValue()) {
                front = true;
            }
            if (!result.booleanValue()) {
                back = true;
            }
            if (!front || !back) continue;
            return true;
        }
        return false;
    }

    public Vec3f intersect(Vec3f start, Vec3f end) {
        Vec3f lineOrigin = start;
        Vec3f lineDirection = new Vec3f(end);
        lineDirection.sub(lineOrigin);
        lineDirection.normalize();
        if (VectorUtils.isZero(this.normal.dot(lineDirection))) {
            return null;
        }
        float t = (this.normal.dot(this.origin) - this.normal.dot(lineOrigin)) / this.normal.dot(lineDirection);
        Vec3f point = new Vec3f(lineDirection);
        point.scale(t);
        point.add(lineOrigin);
        return point;
    }

    public Vec3f intersect(Ray3f ray) {
        if (VectorUtils.isZero(this.normal.dot(ray.direction))) {
            return null;
        }
        float t = (this.normal.dot(this.origin) - this.normal.dot(ray.origin)) / this.normal.dot(ray.direction);
        Vec3f point = new Vec3f(ray.direction);
        point.scale(t);
        point.add(ray.origin);
        return point;
    }

    public Float project(Axis one, Axis two, Axis axis, float valueOne, float valueTwo) {
        Vec3f lineOrigin = new Vec3f();
        lineOrigin.set(one, valueOne);
        lineOrigin.set(two, valueTwo);
        Vec3f lineDirection = new Vec3f();
        lineDirection.set(axis, 1.0f);
        if (VectorUtils.isZero(this.normal.dot(lineDirection))) {
            return null;
        }
        float t = (this.normal.dot(this.origin) - this.normal.dot(lineOrigin)) / this.normal.dot(lineDirection);
        return Float.valueOf(lineOrigin.get(axis) + lineDirection.get(axis) * t);
    }

    public String toString() {
        return "PerpendicularPlane(" + this.origin + ",Vector(" + this.normal + "))";
    }
}

