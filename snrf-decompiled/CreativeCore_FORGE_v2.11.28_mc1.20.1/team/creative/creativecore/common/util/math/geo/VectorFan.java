/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.BufferBuilder$RenderedBuffer
 *  com.mojang.blaze3d.vertex.BufferUploader
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.PoseStack$Pose
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.blaze3d.vertex.VertexFormat$Mode
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.util.Mth
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.joml.Matrix4f
 */
package team.creative.creativecore.common.util.math.geo;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix4f;
import team.creative.creativecore.client.render.VertexFormatUtils;
import team.creative.creativecore.client.render.box.QuadGeneratorContext;
import team.creative.creativecore.client.render.box.RenderBox;
import team.creative.creativecore.client.render.model.CreativeBakedQuad;
import team.creative.creativecore.common.util.math.base.Axis;
import team.creative.creativecore.common.util.math.collision.IntersectionHelper;
import team.creative.creativecore.common.util.math.geo.NormalPlaneD;
import team.creative.creativecore.common.util.math.geo.NormalPlaneF;
import team.creative.creativecore.common.util.math.geo.Ray2d;
import team.creative.creativecore.common.util.math.geo.Ray3f;
import team.creative.creativecore.common.util.math.utils.BooleanUtils;
import team.creative.creativecore.common.util.math.vec.Vec2f;
import team.creative.creativecore.common.util.math.vec.Vec3d;
import team.creative.creativecore.common.util.math.vec.Vec3f;
import team.creative.creativecore.common.util.math.vec.VectorUtils;

public class VectorFan {
    public static final float EPSILON = 1.0E-4f;
    protected Vec3f[] coords;

    protected static void setLineNormal(Vec3f normal, Vec3f first, Vec3f second) {
        VectorFan.setLineNormal(normal, first.x, first.y, first.z, second.x, second.y, second.z);
    }

    protected static void setLineNormal(Vec3f normal, float x1, float y1, float z1, float x2, float y2, float z2) {
        float f = x2 - x1;
        float f1 = y2 - y1;
        float f2 = z2 - z1;
        float f3 = Mth.m_14116_((float)(f * f + f1 * f1 + f2 * f2));
        normal.set(f /= f3, f1 /= f3, f2 /= f3);
    }

    private static boolean isPointBetween(Vec3f start, Vec3f end, Vec3f between) {
        float x = (end.y - start.y) * (between.z - start.z) - (end.z - start.z) * (between.y - start.y);
        float y = (between.x - start.x) * (end.z - start.z) - (between.z - start.z) * (end.x - start.x);
        float z = (end.x - start.x) * (between.y - start.y) - (end.y - start.y) * (between.x - start.x);
        float test = Math.abs(x) + Math.abs(y) + Math.abs(z);
        return Math.abs(test) < 1.0E-4f;
    }

    public VectorFan(Vec3f[] coords) {
        this.coords = coords;
    }

    public Vec3f[] getCoords() {
        return this.coords;
    }

    public Vec3f get(int index) {
        return this.coords[index];
    }

    public int count() {
        return this.coords.length;
    }

    protected Vec3f[] cutMinMax(Axis one, Axis two, Axis axis, float minOne, float minTwo, float maxOne, float maxTwo) {
        boolean allTheSame = true;
        boolean allValue = false;
        boolean[] inside = new boolean[this.coords.length];
        for (int i = 0; i < inside.length; ++i) {
            float valueOne = this.coords[i].get(one);
            float valueTwo = this.coords[i].get(two);
            boolean bl = inside[i] = VectorUtils.greaterEquals(valueOne, minOne) && VectorUtils.smallerEquals(valueOne, maxOne) && VectorUtils.greaterEquals(valueTwo, minTwo) && VectorUtils.smallerEquals(valueTwo, maxTwo);
            if (!allTheSame) continue;
            if (i == 0) {
                allValue = inside[i];
                continue;
            }
            if (allValue == inside[i]) continue;
            allTheSame = false;
        }
        if (allTheSame && allValue) {
            return this.coords;
        }
        List<Vec2f> shape = IntersectionHelper.cutMinMax(one, two, minOne, minTwo, maxOne, maxTwo, this.coords);
        if (shape == null) {
            return null;
        }
        NormalPlaneF plane = this.createPlane();
        Vec3f[] result = new Vec3f[shape.size()];
        for (int i = 0; i < result.length; ++i) {
            Vec3f vec = new Vec3f();
            Vec2f vec2d = shape.get(i);
            vec.set(one, vec2d.x);
            vec.set(two, vec2d.y);
            vec.set(axis, plane.project(one, two, axis, vec2d.x, vec2d.y).floatValue());
            result[i] = vec;
        }
        return result;
    }

    @OnlyIn(value=Dist.CLIENT)
    public void generate(QuadGeneratorContext holder, List<BakedQuad> quads) {
        int index;
        Vec3f[] coords = this.coords;
        if (!holder.box.allowOverlap && holder.hasBounds()) {
            float offsetTwo;
            float offsetOne;
            float scaleTwo;
            float scaleOne;
            Axis one = holder.facing.one();
            Axis two = holder.facing.two();
            if (holder.scaleAndOffset) {
                scaleOne = 1.0f / VectorUtils.get(one, holder.scaleX, holder.scaleY, holder.scaleZ);
                scaleTwo = 1.0f / VectorUtils.get(two, holder.scaleX, holder.scaleY, holder.scaleZ);
                offsetOne = VectorUtils.get(one, holder.offsetX, holder.offsetY, holder.offsetZ);
                offsetTwo = VectorUtils.get(two, holder.offsetX, holder.offsetY, holder.offsetZ);
            } else {
                scaleOne = 1.0f;
                scaleTwo = 1.0f;
                offsetOne = 0.0f;
                offsetTwo = 0.0f;
            }
            float minOne = VectorUtils.get(one, holder.minX, holder.minY, holder.minZ) * scaleOne - offsetOne;
            float minTwo = VectorUtils.get(two, holder.minX, holder.minY, holder.minZ) * scaleTwo - offsetTwo;
            float maxOne = VectorUtils.get(one, holder.maxX, holder.maxY, holder.maxZ) * scaleOne - offsetOne;
            float maxTwo = VectorUtils.get(two, holder.maxX, holder.maxY, holder.maxZ) * scaleTwo - offsetTwo;
            coords = this.cutMinMax(one, two, holder.facing.axis, minOne, minTwo, maxOne, maxTwo);
        }
        if (coords == null) {
            return;
        }
        for (index = 1; index < coords.length - 2; index += 2) {
            this.generate(holder, coords[0], coords[index], coords[index + 1], coords[index + 2], quads);
        }
        if (index < coords.length - 1) {
            this.generate(holder, coords[0], coords[index], coords[index + 1], coords[index + 1], quads);
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    protected void generate(QuadGeneratorContext holder, Vec3f vec1, Vec3f vec2, Vec3f vec3, Vec3f vec4, List<BakedQuad> quads) {
        int[] vertices = (int[])holder.quad.m_111303_().clone();
        RenderBox box = holder.box;
        for (int k = 0; k < 4; ++k) {
            float vOffset;
            float uOffset;
            float z;
            float y;
            float x;
            Vec3f vec = k == 0 ? vec1 : (k == 1 ? vec2 : (k == 2 ? vec3 : vec4));
            int index = k * VertexFormatUtils.blockFormatIntSize();
            if (holder.scaleAndOffset) {
                x = vec.x * holder.scaleX + holder.offsetX - (float)holder.offset.m_123341_();
                y = vec.y * holder.scaleY + holder.offsetY - (float)holder.offset.m_123342_();
                z = vec.z * holder.scaleZ + holder.offsetZ - (float)holder.offset.m_123343_();
            } else {
                x = vec.x - (float)holder.offset.m_123341_();
                y = vec.y - (float)holder.offset.m_123342_();
                z = vec.z - (float)holder.offset.m_123343_();
            }
            if (this.doMinMaxLate() && !box.allowOverlap) {
                if (holder.facing.axis != Axis.X) {
                    x = Mth.m_14036_((float)x, (float)holder.minX, (float)holder.maxX);
                }
                if (holder.facing.axis != Axis.Y) {
                    y = Mth.m_14036_((float)y, (float)holder.minY, (float)holder.maxY);
                }
                if (holder.facing.axis != Axis.Z) {
                    z = Mth.m_14036_((float)z, (float)holder.minZ, (float)holder.maxZ);
                }
            }
            float oldX = Float.intBitsToFloat(vertices[index]);
            float oldY = Float.intBitsToFloat(vertices[index + 1]);
            float oldZ = Float.intBitsToFloat(vertices[index + 2]);
            vertices[index] = Float.floatToIntBits(x + (float)holder.offset.m_123341_());
            vertices[index + 1] = Float.floatToIntBits(y + (float)holder.offset.m_123342_());
            vertices[index + 2] = Float.floatToIntBits(z + (float)holder.offset.m_123343_());
            if (box.keepVU) continue;
            int uvIndex = index + holder.uvOffset;
            if (holder.uvInverted) {
                uOffset = (holder.facing.getV(oldX, oldY, oldZ) - holder.facing.getV(x, y, z)) / holder.facing.getV(holder.sizeX, holder.sizeY, holder.sizeZ) * holder.sizeU;
                vOffset = (holder.facing.getU(oldX, oldY, oldZ) - holder.facing.getU(x, y, z)) / holder.facing.getU(holder.sizeX, holder.sizeY, holder.sizeZ) * holder.sizeV;
            } else {
                uOffset = (holder.facing.getU(oldX, oldY, oldZ) - holder.facing.getU(x, y, z)) / holder.facing.getU(holder.sizeX, holder.sizeY, holder.sizeZ) * holder.sizeU;
                vOffset = (holder.facing.getV(oldX, oldY, oldZ) - holder.facing.getV(x, y, z)) / holder.facing.getV(holder.sizeX, holder.sizeY, holder.sizeZ) * holder.sizeV;
            }
            vertices[uvIndex] = Float.floatToIntBits(Float.intBitsToFloat(vertices[uvIndex]) - uOffset);
            vertices[uvIndex + 1] = Float.floatToIntBits(Float.intBitsToFloat(vertices[uvIndex + 1]) - vOffset);
        }
        CreativeBakedQuad quad = new CreativeBakedQuad(vertices, holder.quad, holder.box, holder.color, holder.shouldOverrideColor, holder.facing.toVanilla());
        quads.add(quad);
    }

    protected boolean doMinMaxLate() {
        return false;
    }

    public void renderPreview(Matrix4f matrix, BufferBuilder builder, int red, int green, int blue, int alpha) {
        builder.m_166779_(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.f_85815_);
        for (int i = 0; i < this.coords.length; ++i) {
            Vec3f vec = this.coords[i];
            builder.m_252986_(matrix, vec.x, vec.y, vec.z).m_6122_(red, green, blue, alpha).m_5752_();
        }
        BufferUploader.m_231202_((BufferBuilder.RenderedBuffer)builder.m_231175_());
    }

    public void renderPreview(Matrix4f matrix, BufferBuilder builder, float offX, float offY, float offZ, float scaleX, float scaleY, float scaleZ, int red, int green, int blue, int alpha) {
        builder.m_166779_(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.f_85815_);
        for (int i = 0; i < this.coords.length; ++i) {
            Vec3f vec = this.coords[i];
            builder.m_252986_(matrix, vec.x * scaleX + offX, vec.y * scaleY + offY, vec.z * scaleZ + offZ).m_6122_(red, green, blue, alpha).m_5752_();
        }
        BufferUploader.m_231202_((BufferBuilder.RenderedBuffer)builder.m_231175_());
    }

    public void forAllEdges(BiConsumer<Vec3f, Vec3f> consumer) {
        int i;
        int index;
        for (index = 0; index < this.coords.length - 3; index += 2) {
            consumer.accept(this.coords[this.coords.length - 1], this.coords[0]);
            for (i = index + 1; i < index + 4; ++i) {
                consumer.accept(this.coords[i - 1], this.coords[i]);
            }
        }
        if (index < this.coords.length - 2) {
            consumer.accept(this.coords[this.coords.length - 1], this.coords[0]);
            for (i = index + 1; i < index + 3; ++i) {
                consumer.accept(this.coords[i - 1], this.coords[i]);
            }
        }
    }

    protected void renderLinePoint() {
    }

    public void renderLines(PoseStack.Pose pose, VertexConsumer consumer, int red, int green, int blue, int alpha) {
        Vec3f normal = new Vec3f();
        this.forAllEdges((x, y) -> {
            VectorFan.setLineNormal(normal, x, y);
            consumer.m_252986_(pose.m_252922_(), x.x, x.y, x.z).m_6122_(red, green, blue, alpha).m_252939_(pose.m_252943_(), normal.x, normal.y, normal.z).m_5752_();
            consumer.m_252986_(pose.m_252922_(), y.x, y.y, y.z).m_6122_(red, green, blue, alpha).m_252939_(pose.m_252943_(), normal.x, normal.y, normal.z).m_5752_();
        });
    }

    public void renderLines(PoseStack.Pose pose, VertexConsumer consumer, int red, int green, int blue, int alpha, Vec3d center, double dGrow) {
        float grow = (float)dGrow;
        Vec3f normal = new Vec3f();
        this.forAllEdges((x, y) -> {
            float x1 = x.x;
            x1 = (double)x1 > center.x ? (x1 += grow) : (x1 -= grow);
            float y1 = x.y;
            y1 = (double)y1 > center.y ? (y1 += grow) : (y1 -= grow);
            float z1 = x.z;
            z1 = (double)z1 > center.z ? (z1 += grow) : (z1 -= grow);
            float x2 = y.x;
            x2 = (double)x2 > center.x ? (x2 += grow) : (x2 -= grow);
            float y2 = y.y;
            y2 = (double)y2 > center.y ? (y2 += grow) : (y2 -= grow);
            float z2 = y.z;
            z2 = (double)z2 > center.z ? (z2 += grow) : (z2 -= grow);
            VectorFan.setLineNormal(normal, x1, y1, z1, x2, y2, z2);
            consumer.m_252986_(pose.m_252922_(), x1, y1, z1).m_6122_(red, green, blue, alpha).m_252939_(pose.m_252943_(), normal.x, normal.y, normal.z).m_5752_();
            consumer.m_252986_(pose.m_252922_(), x2, y2, z2).m_6122_(red, green, blue, alpha).m_252939_(pose.m_252943_(), normal.x, normal.y, normal.z).m_5752_();
        });
    }

    public void renderLines(PoseStack.Pose pose, VertexConsumer consumer, float offX, float offY, float offZ, float scaleX, float scaleY, float scaleZ, int red, int green, int blue, int alpha) {
        Vec3f normal = new Vec3f();
        this.forAllEdges((x, y) -> {
            float x1 = x.x * scaleX + offX;
            float y1 = x.y * scaleY + offY;
            float z1 = x.z * scaleZ + offZ;
            float x2 = y.x * scaleX + offX;
            float y2 = y.y * scaleY + offY;
            float z2 = y.z * scaleZ + offZ;
            VectorFan.setLineNormal(normal, x1, y1, z1, x2, y2, z2);
            consumer.m_252986_(pose.m_252922_(), x1, y1, z1).m_6122_(red, green, blue, alpha).m_252939_(pose.m_252943_(), normal.x, normal.y, normal.z).m_5752_();
            consumer.m_252986_(pose.m_252922_(), x2, y2, z2).m_6122_(red, green, blue, alpha).m_252939_(pose.m_252943_(), normal.x, normal.y, normal.z).m_5752_();
        });
    }

    public void renderLines(PoseStack.Pose pose, VertexConsumer consumer, float offX, float offY, float offZ, float scaleX, float scaleY, float scaleZ, int red, int green, int blue, int alpha, Vec3d center, double dGrow) {
        float grow = (float)dGrow;
        Vec3f normal = new Vec3f();
        this.forAllEdges((x, y) -> {
            float x1 = x.x * scaleX + offX;
            x1 = (double)x1 > center.x ? (x1 += grow) : (x1 -= grow);
            float y1 = x.y * scaleY + offY;
            y1 = (double)y1 > center.y ? (y1 += grow) : (y1 -= grow);
            float z1 = x.z * scaleZ + offZ;
            z1 = (double)z1 > center.z ? (z1 += grow) : (z1 -= grow);
            float x2 = y.x * scaleX + offX;
            x2 = (double)x2 > center.x ? (x2 += grow) : (x2 -= grow);
            float y2 = y.y * scaleY + offY;
            y2 = (double)y2 > center.y ? (y2 += grow) : (y2 -= grow);
            float z2 = y.z * scaleZ + offZ;
            z2 = (double)z2 > center.z ? (z2 += grow) : (z2 -= grow);
            VectorFan.setLineNormal(normal, x1, y1, z1, x2, y2, z2);
            consumer.m_252986_(pose.m_252922_(), x1, y1, z1).m_6122_(red, green, blue, alpha).m_252939_(pose.m_252943_(), normal.x, normal.y, normal.z).m_5752_();
            consumer.m_252986_(pose.m_252922_(), x2, y2, z2).m_6122_(red, green, blue, alpha).m_252939_(pose.m_252943_(), normal.x, normal.y, normal.z).m_5752_();
        });
    }

    public void add(List<Vec3f> list, Vec3f toAdd) {
        if (!list.isEmpty() && list.get(list.size() - 1).equals(toAdd)) {
            return;
        }
        if (list.size() > 1 && VectorFan.isPointBetween(list.get(list.size() - 2), toAdd, list.get(list.size() - 1))) {
            list.set(list.size() - 1, toAdd);
        } else {
            list.add(toAdd);
        }
    }

    public void set(VectorFan fan) {
        this.set(fan.coords);
    }

    public void set(Vec3f[] coords) {
        this.coords = new Vec3f[coords.length];
        System.arraycopy(coords, 0, this.coords, 0, coords.length);
    }

    public boolean cutWithoutCopy(NormalPlaneF[] planes) {
        for (int i = 0; i < planes.length; ++i) {
            this.cutWithoutCopy(planes[i]);
            if (!this.isEmpty()) continue;
            return false;
        }
        return true;
    }

    public boolean cutWithoutCopy(NormalPlaneD[] planes) {
        for (int i = 0; i < planes.length; ++i) {
            this.cutWithoutCopy(planes[i]);
            if (!this.isEmpty()) continue;
            return false;
        }
        return true;
    }

    public void cutWithoutCopy(NormalPlaneF plane) {
        this.cutInternal(plane, false);
    }

    public void cutWithoutCopy(NormalPlaneD plane) {
        this.cutInternal(plane.toFloat(), false);
    }

    public boolean isEmpty() {
        return this.coords == null;
    }

    protected VectorFan cutInternal(NormalPlaneF plane, boolean copy) {
        boolean allTheSame = true;
        Boolean allValue = null;
        Boolean[] cutted = new Boolean[this.coords.length];
        for (int i = 0; i < cutted.length; ++i) {
            cutted[i] = plane.isInFront(this.coords[i]);
            if (cutted[i] != null) {
                cutted[i] = cutted[i] == false;
            }
            if (!allTheSame) continue;
            if (i == 0) {
                allValue = cutted[i];
                continue;
            }
            if (allValue == null) {
                allValue = cutted[i];
                continue;
            }
            if (allValue == cutted[i] || cutted[i] == null) continue;
            allTheSame = false;
        }
        if (allTheSame) {
            if (allValue == null) {
                if (!copy) {
                    this.coords = null;
                }
                return null;
            }
            if (allValue.booleanValue()) {
                return this;
            }
            if (!copy) {
                this.coords = null;
            }
            return null;
        }
        ArrayList<Vec3f> right = new ArrayList<Vec3f>();
        Boolean beforeCutted = cutted[cutted.length - 1];
        Vec3f beforeVec = this.coords[this.coords.length - 1];
        for (int i = 0; i < this.coords.length; ++i) {
            Vec3f vec = this.coords[i];
            if (BooleanUtils.isTrue(cutted[i])) {
                if (BooleanUtils.isFalse(beforeCutted) && (intersection = plane.intersect(vec, beforeVec)) != null) {
                    right.add(intersection);
                }
                right.add(vec.copy());
            } else if (BooleanUtils.isFalse(cutted[i])) {
                if (BooleanUtils.isTrue(beforeCutted) && (intersection = plane.intersect(vec, beforeVec)) != null) {
                    right.add(intersection);
                }
            } else {
                right.add(vec.copy());
            }
            beforeCutted = cutted[i];
            beforeVec = vec;
        }
        if (VectorFan.isPointBetween((Vec3f)right.get(right.size() - 2), (Vec3f)right.get(0), (Vec3f)right.get(right.size() - 1))) {
            right.remove(right.size() - 1);
        }
        if (right.size() >= 3 && VectorFan.isPointBetween((Vec3f)right.get(right.size() - 1), (Vec3f)right.get(1), (Vec3f)right.get(0))) {
            right.remove(0);
        }
        if (right.size() < 3) {
            if (!copy) {
                this.coords = null;
            }
            return null;
        }
        if (copy) {
            return new VectorFan(right.toArray(new Vec3f[0]));
        }
        this.coords = right.toArray(new Vec3f[0]);
        return null;
    }

    public VectorFan cut(NormalPlaneF plane) {
        return this.cutInternal(plane, true);
    }

    public void move(float x, float y, float z) {
        for (int i = 0; i < this.coords.length; ++i) {
            this.coords[i].x += x;
            this.coords[i].y += y;
            this.coords[i].z += z;
        }
    }

    public void scale(float ratio) {
        for (int i = 0; i < this.coords.length; ++i) {
            this.coords[i].scale(ratio);
        }
    }

    public void divide(float ratio) {
        this.scale(1.0f / ratio);
    }

    public boolean intersects(NormalPlaneF plane1, NormalPlaneF plane2) {
        Boolean beforeOne = null;
        Boolean beforeTwo = null;
        Vec3f before = null;
        for (int i = 0; i <= this.coords.length; ++i) {
            Vec3f intersection;
            Vec3f vec = i == this.coords.length ? this.coords[0] : this.coords[i];
            Boolean one = plane1.isInFront(vec);
            Boolean two = plane2.isInFront(vec);
            if (BooleanUtils.isTrue(one) && BooleanUtils.isTrue(two)) {
                return true;
            }
            if (i > 0 && BooleanUtils.isTrue(one) != BooleanUtils.isTrue(beforeOne) && BooleanUtils.isTrue(two) != BooleanUtils.isTrue(beforeTwo) && (intersection = plane1.intersect(before, vec)) != null && BooleanUtils.isTrue(plane2.isInFront(intersection))) {
                return true;
            }
            before = vec;
            beforeOne = one;
            beforeTwo = two;
        }
        return false;
    }

    public VectorFan copy() {
        Vec3f[] coordsCopy = new Vec3f[this.coords.length];
        for (int i = 0; i < coordsCopy.length; ++i) {
            coordsCopy[i] = new Vec3f(this.coords[i]);
        }
        return new VectorFan(coordsCopy);
    }

    public boolean equals(Object obj) {
        if (obj instanceof VectorFan) {
            int start;
            VectorFan other = (VectorFan)obj;
            if (this.coords.length != other.coords.length) {
                return false;
            }
            for (start = 0; start < this.coords.length && !this.coords[start].equals(other.coords[0]); ++start) {
            }
            if (start < this.coords.length) {
                for (int i = 1; i < other.coords.length; ++i) {
                    if (this.coords[start = (start + 1) % this.coords.length].equals(other.coords[i])) continue;
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    private static boolean equals(Vec3f vec, Vec3f other, Axis one, Axis two) {
        float diff = vec.get(one) - other.get(one);
        if (Float.isNaN(diff)) {
            return false;
        }
        float f = diff < 0.0f ? -diff : diff;
        if (f > 1.0E-4f) {
            return false;
        }
        diff = vec.get(two) - other.get(two);
        if (Float.isNaN(diff)) {
            return false;
        }
        float f2 = diff < 0.0f ? -diff : diff;
        return !(f2 > 1.0E-4f);
    }

    public boolean equalsIgnoreOrder(VectorFan other, Axis toIgnore) {
        if (this.coords.length != other.coords.length) {
            return false;
        }
        Axis one = toIgnore.one();
        Axis two = toIgnore.two();
        for (int i = 0; i < this.coords.length; ++i) {
            boolean found = false;
            for (int j = 0; j < other.coords.length; ++j) {
                if (!VectorFan.equals(this.coords[i], other.coords[j], one, two)) continue;
                found = true;
                break;
            }
            if (found) continue;
            return false;
        }
        return true;
    }

    protected static Vec3d calculateIntercept(Ray3f ray, Vec3f triangle0, Vec3f triangle1, Vec3f triangle2) throws ParallelException {
        Vec3f edge1 = new Vec3f();
        Vec3f edge2 = new Vec3f();
        Vec3f h = new Vec3f();
        Vec3f s = new Vec3f();
        Vec3f q = new Vec3f();
        edge1.sub(triangle1, triangle0);
        edge2.sub(triangle2, triangle0);
        h.cross(ray.direction, edge2);
        double a = edge1.dot(h);
        if (a > (double)-1.0E-4f && a < (double)1.0E-4f) {
            throw new ParallelException();
        }
        double f = 1.0 / a;
        s.sub(ray.origin, triangle0);
        double u = f * (double)s.dot(h);
        if (u < 0.0 || u > 1.0) {
            return null;
        }
        q.cross(s, edge1);
        double v = f * (double)ray.direction.dot(q);
        if (v < 0.0 || u + v > 1.0) {
            return null;
        }
        double t = f * (double)edge2.dot(q);
        return new Vec3d((double)ray.direction.x * t + (double)ray.origin.x, (double)ray.direction.y * t + (double)ray.origin.y, (double)ray.direction.z * t + (double)ray.origin.z);
    }

    public Vec3d calculateIntercept(Ray3f ray) {
        try {
            for (int i = 0; i < this.coords.length - 2; ++i) {
                Vec3d result = VectorFan.calculateIntercept(ray, this.coords[0], this.coords[i + 1], this.coords[i + 2]);
                if (result == null) continue;
                return result;
            }
        }
        catch (ParallelException parallelException) {
            // empty catch block
        }
        return null;
    }

    public Vec3f createNormal() {
        Vec3f a = new Vec3f(this.coords[1]);
        a.sub(this.coords[0]);
        Vec3f b = new Vec3f(this.coords[2]);
        b.sub(this.coords[0]);
        Vec3f normal = new Vec3f();
        normal.cross(a, b);
        return normal;
    }

    public NormalPlaneF createPlane() {
        return new NormalPlaneF(this.coords[0], this.createNormal());
    }

    public NormalPlaneF createPlane(QuadGeneratorContext holder) {
        Vec3f a = new Vec3f(this.coords[1]);
        a.sub(this.coords[0]);
        if (holder.scaleAndOffset) {
            a.x *= holder.scaleX;
            a.y *= holder.scaleY;
            a.z *= holder.scaleZ;
        }
        Vec3f b = new Vec3f(this.coords[2]);
        b.sub(this.coords[0]);
        if (holder.scaleAndOffset) {
            b.x *= holder.scaleX;
            b.y *= holder.scaleY;
            b.z *= holder.scaleZ;
        }
        Vec3f normal = new Vec3f();
        normal.cross(a, b);
        Vec3f origin = new Vec3f();
        if (holder.scaleAndOffset) {
            origin.x *= holder.scaleX;
            origin.x += holder.offsetX;
            origin.y *= holder.scaleY;
            origin.y += holder.offsetY;
            origin.z *= holder.scaleZ;
            origin.z += holder.offsetZ;
        }
        return new NormalPlaneF(origin, normal);
    }

    public boolean isInside(List<List<NormalPlaneF>> shapes) {
        for (int j = 0; j < shapes.size(); ++j) {
            List<NormalPlaneF> shape = shapes.get(j);
            Boolean[] firstOutside = null;
            Boolean[] beforeOutside = null;
            Vec3f before = null;
            for (int i = 0; i <= this.coords.length; ++i) {
                int k;
                Vec3f vec = i == this.coords.length ? this.coords[0] : this.coords[i];
                Boolean[] outside = new Boolean[shape.size()];
                boolean inside = true;
                for (k = 0; k < shape.size(); ++k) {
                    Boolean front = shape.get(k).isInFront(vec);
                    if (!BooleanUtils.isFalse(front)) {
                        inside = false;
                    }
                    outside[k] = front;
                }
                if (inside) {
                    return true;
                }
                if (i > 0) {
                    for (k = 0; k < shape.size(); ++k) {
                        if (!VectorFan.isInside(shape, before, vec, beforeOutside[k], outside[k], k)) continue;
                        return true;
                    }
                    if (i < this.coords.length - 1 && i % 2 == 0) {
                        for (k = 0; k < shape.size(); ++k) {
                            if (!VectorFan.isInside(shape, this.coords[0], vec, firstOutside[k], outside[k], k)) continue;
                            return true;
                        }
                    }
                } else {
                    firstOutside = outside;
                }
                before = vec;
                beforeOutside = outside;
            }
        }
        return false;
    }

    public boolean intersect2d(VectorFan other, Axis one, Axis two, boolean inverse, float episilon) {
        if (this.equals(other)) {
            return true;
        }
        int parrallel = 0;
        Vec3f before1 = this.coords[0];
        Ray2d ray1 = new Ray2d(one, two, 0.0, 0.0, 0.0, 0.0);
        for (int i = 1; i <= this.coords.length; ++i) {
            Vec3f vec1 = i == this.coords.length ? this.coords[0] : this.coords[i];
            ray1.originOne = before1.get(one);
            ray1.originTwo = before1.get(two);
            ray1.directionOne = vec1.get(one) - before1.get(one);
            ray1.directionTwo = vec1.get(two) - before1.get(two);
            Vec3f before2 = other.coords[0];
            Ray2d ray2 = new Ray2d(one, two, 0.0, 0.0, 0.0, 0.0);
            for (int i2 = 1; i2 <= other.coords.length; ++i2) {
                Vec3f vec2;
                block6: {
                    vec2 = i2 == other.coords.length ? other.coords[0] : other.coords[i2];
                    ray2.originOne = before2.get(one);
                    ray2.originTwo = before2.get(two);
                    ray2.directionOne = vec2.get(one) - before2.get(one);
                    ray2.directionTwo = vec2.get(two) - before2.get(two);
                    try {
                        double t = ray1.intersectWhen(ray2);
                        double otherT = ray2.intersectWhen(ray1);
                        if (t > (double)episilon && t < (double)(1.0f - episilon) && otherT > (double)episilon && otherT < (double)(1.0f - episilon)) {
                            return true;
                        }
                    }
                    catch (ParallelException e) {
                        double startT = ray1.getT(one, ray2.originOne);
                        double endT = ray1.getT(one, ray2.originOne + ray2.directionOne);
                        if (!(startT > (double)episilon && startT < (double)(1.0f - episilon)) && (!(endT > (double)episilon) || !(endT < (double)(1.0f - episilon))) || ++parrallel <= 1) break block6;
                        return true;
                    }
                }
                before2 = vec2;
            }
            before1 = vec1;
        }
        return this.isInside2d(one, two, other, inverse) || other.isInside2d(one, two, this, inverse);
    }

    private boolean isInside2d(Axis one, Axis two, VectorFan other, boolean inverse) {
        Ray2d temp = new Ray2d(one, two, 0.0, 0.0, 0.0, 0.0);
        for (int i = 0; i < other.coords.length; ++i) {
            float pointOne = other.coords[i].get(one);
            float pointTwo = other.coords[i].get(two);
            boolean inside = false;
            for (int index = 0; index < this.coords.length - 2; ++index) {
                float firstOne = this.coords[0].get(one);
                float firstTwo = this.coords[0].get(two);
                float secondOne = this.coords[index + 1].get(one);
                float secondTwo = this.coords[index + 1].get(two);
                float thirdOne = this.coords[index + 2].get(one);
                float thirdTwo = this.coords[index + 2].get(two);
                temp.set(one, two, firstOne, firstTwo, secondOne, secondTwo);
                Boolean result = temp.isCoordinateToTheRight(pointOne, pointTwo);
                if (result != null && BooleanUtils.isFalse(result) != inverse) continue;
                temp.set(one, two, secondOne, secondTwo, thirdOne, thirdTwo);
                result = temp.isCoordinateToTheRight(pointOne, pointTwo);
                if (result != null && BooleanUtils.isFalse(result) != inverse) continue;
                temp.set(one, two, thirdOne, thirdTwo, firstOne, firstTwo);
                result = temp.isCoordinateToTheRight(pointOne, pointTwo);
                if (result != null && BooleanUtils.isFalse(result) != inverse) continue;
                inside = true;
                break;
            }
            if (inside) continue;
            return false;
        }
        return true;
    }

    public List<VectorFan> cut2d(List<VectorFan> cutters, Axis one, Axis two, boolean inverse, boolean takeInner) {
        ArrayList<VectorFan> temp = new ArrayList<VectorFan>();
        ArrayList<VectorFan> next = new ArrayList<VectorFan>();
        temp.add(this);
        for (VectorFan cutter : cutters) {
            for (VectorFan fan2 : temp) {
                next.addAll(fan2.cut2d(cutter, one, two, inverse, takeInner));
            }
            temp.clear();
            temp.addAll(next);
            next.clear();
        }
        return temp;
    }

    public List<VectorFan> cut2d(VectorFan cutter, Axis one, Axis two, boolean inverse, boolean takeInner) {
        ArrayList<VectorFan> done = new ArrayList<VectorFan>();
        VectorFan toCut = this;
        Vec3f before = cutter.coords[0];
        Ray2d ray = new Ray2d(one, two, 0.0, 0.0, 0.0, 0.0);
        for (int i = 1; i <= cutter.coords.length; ++i) {
            boolean last = i == cutter.coords.length;
            Vec3f vec = last ? cutter.coords[0] : cutter.coords[i];
            ray.originOne = before.get(one);
            ray.originTwo = before.get(two);
            ray.directionOne = vec.get(one) - before.get(one);
            ray.directionTwo = vec.get(two) - before.get(two);
            if ((toCut = toCut.cut2d(ray, one, two, takeInner ? null : done, inverse)) == null) {
                return done;
            }
            before = vec;
        }
        if (takeInner) {
            done.add(toCut);
        }
        return done;
    }

    protected VectorFan cut2d(Ray2d ray, Axis one, Axis two, List<VectorFan> done, boolean inverse) {
        boolean allTheSame = true;
        Boolean allValue = null;
        Boolean[] cutted = new Boolean[this.coords.length];
        for (int i = 0; i < cutted.length; ++i) {
            cutted[i] = ray.isCoordinateToTheRight(this.coords[i].get(one), this.coords[i].get(two));
            if (inverse && cutted[i] != null) {
                cutted[i] = cutted[i] == false;
            }
            if (!allTheSame) continue;
            if (i == 0) {
                allValue = cutted[i];
                continue;
            }
            if (allValue == null) {
                allValue = cutted[i];
                continue;
            }
            if (allValue == cutted[i] || cutted[i] == null) continue;
            allTheSame = false;
        }
        if (allTheSame) {
            if (allValue == null) {
                return null;
            }
            if (allValue.booleanValue()) {
                return this;
            }
            if (done != null) {
                done.add(this);
            }
            return null;
        }
        float thirdAxisValue = this.coords[0].get(Axis.third(one, two));
        ArrayList<Vec3f> left = new ArrayList<Vec3f>();
        ArrayList<Vec3f> right = new ArrayList<Vec3f>();
        Boolean beforeCutted = cutted[cutted.length - 1];
        Vec3f beforeVec = this.coords[this.coords.length - 1];
        for (int i = 0; i < this.coords.length; ++i) {
            Vec3f vec = this.coords[i];
            if (BooleanUtils.isTrue(cutted[i])) {
                if (BooleanUtils.isFalse(beforeCutted) && (intersection = ray.intersect(vec, beforeVec, thirdAxisValue)) != null) {
                    left.add(intersection);
                    right.add(intersection);
                }
                right.add(vec);
            } else if (BooleanUtils.isFalse(cutted[i])) {
                if (BooleanUtils.isTrue(beforeCutted) && (intersection = ray.intersect(vec, beforeVec, thirdAxisValue)) != null) {
                    left.add(intersection);
                    right.add(intersection);
                }
                left.add(vec);
            } else {
                left.add(vec);
                right.add(vec);
            }
            beforeCutted = cutted[i];
            beforeVec = vec;
        }
        if (left.size() >= 3 && done != null) {
            done.add(new VectorFan(left.toArray(new Vec3f[0])));
        }
        if (right.size() < 3) {
            return null;
        }
        return new VectorFan(right.toArray(new Vec3f[0]));
    }

    public static boolean isInside(List<NormalPlaneF> shape, Vec3f before, Vec3f vec, Boolean beforeOutside, Boolean outside, int currentPlane) {
        if (BooleanUtils.isFalse(beforeOutside)) {
            if (outside == null) {
                return VectorFan.isInside(shape, vec, currentPlane);
            }
            if (outside.booleanValue()) {
                Vec3f intersection = shape.get(currentPlane).intersect(before, vec);
                return intersection != null && VectorFan.isInside(shape, intersection, currentPlane);
            }
        } else if (BooleanUtils.isFalse(outside)) {
            if (beforeOutside == null) {
                return VectorFan.isInside(shape, before, currentPlane);
            }
            if (beforeOutside.booleanValue()) {
                Vec3f intersection = shape.get(currentPlane).intersect(before, vec);
                return intersection != null && VectorFan.isInside(shape, intersection, currentPlane);
            }
        }
        return false;
    }

    public static boolean isInside(List<NormalPlaneF> shape, Vec3f vec, int toSkip) {
        for (int i = 0; i < shape.size(); ++i) {
            if (i == toSkip || BooleanUtils.isFalse(shape.get(i).isInFront(vec, 1.0E-4f))) continue;
            return false;
        }
        return true;
    }

    public String toString() {
        return Arrays.toString(this.coords);
    }

    public static class ParallelException
    extends Exception {
    }
}

