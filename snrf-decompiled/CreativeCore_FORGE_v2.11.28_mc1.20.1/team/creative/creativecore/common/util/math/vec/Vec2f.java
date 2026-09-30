/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.util.math.vec;

import team.creative.creativecore.common.util.math.vec.VecNf;

public class Vec2f
extends VecNf<Vec2f> {
    public float x;
    public float y;

    public Vec2f() {
    }

    public Vec2f(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Vec2f(Vec2f vec) {
        super(vec);
    }

    @Override
    public void set(Vec2f vec) {
        this.x = vec.x;
        this.y = vec.y;
    }

    @Override
    public float get(int dim) {
        if (dim == 0) {
            return this.x;
        }
        if (dim == 1) {
            return this.y;
        }
        return 0.0f;
    }

    @Override
    public void set(int dim, float value) {
        if (dim == 0) {
            this.x = value;
        } else if (dim == 1) {
            this.y = value;
        }
    }

    @Override
    public int dimensions() {
        return 2;
    }

    @Override
    public Vec2f copy() {
        return new Vec2f(this.x, this.y);
    }

    @Override
    public void add(float x, float y) {
        this.x += x;
        this.y += y;
    }

    @Override
    public void add(Vec2f vec) {
        this.x += this.x;
        this.y += this.y;
    }

    @Override
    public void sub(float x, float y) {
        this.x -= x;
        this.y -= y;
    }

    @Override
    public void sub(Vec2f vec) {
        this.x -= vec.x;
        this.y -= vec.y;
    }

    @Override
    public void scale(double scale) {
        this.x *= (float)scale;
        this.y *= (float)scale;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Vec2f) {
            return ((Vec2f)obj).x == this.x && ((Vec2f)obj).y == this.y;
        }
        return false;
    }

    @Override
    public boolean epsilonEquals(Vec2f var1, float var2) {
        float var3 = this.x - var1.x;
        if (Float.isNaN(var3)) {
            return false;
        }
        float f = var3 < 0.0f ? -var3 : var3;
        if (f > var2) {
            return false;
        }
        var3 = this.y - var1.y;
        if (Float.isNaN(var3)) {
            return false;
        }
        return (var3 < 0.0f ? -var3 : var3) <= var2;
    }

    @Override
    public double distance(Vec2f vec) {
        double x = this.x - vec.x;
        double y = this.y - vec.y;
        return Math.sqrt(x * x + y * y);
    }

    @Override
    public double distanceSqr(Vec2f vec) {
        double x = this.x - vec.x;
        double y = this.y - vec.y;
        return x * x + y * y;
    }

    @Override
    public double length() {
        return Math.sqrt(this.x * this.x + this.y * this.y);
    }

    @Override
    public double lengthSquared() {
        return this.x * this.x + this.y * this.y;
    }

    @Override
    public double angle(Vec2f vec) {
        double vDot = (double)this.dot(vec) / (this.length() * vec.length());
        if (vDot < -1.0) {
            vDot = -1.0;
        }
        if (vDot > 1.0) {
            vDot = 1.0;
        }
        return Math.acos(vDot);
    }

    @Override
    public float dot(Vec2f vec) {
        return this.x * vec.x + this.y * vec.y;
    }
}

