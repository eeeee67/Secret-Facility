/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.Vec3
 *  org.joml.Vector3f
 */
package snownee.kiwi.util;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public final class MathUtil {
    private MathUtil() {
    }

    public static List<Vec3> fibonacciSphere(Vec3 start, double radius, int samples, boolean randomize) {
        double rnd = 1.0;
        if (randomize) {
            rnd = Math.random() * (double)samples;
        }
        double offset = 2.0 / (double)samples;
        double increment = Math.PI * (3.0 - Math.sqrt(5.0));
        ArrayList points = Lists.newArrayListWithCapacity((int)samples);
        for (int i = 0; i < samples; ++i) {
            double y = (double)i * offset - 1.0 + offset / 2.0;
            double r = Math.sqrt(1.0 - y * y) * radius;
            double phi = ((double)i + rnd) % (double)samples * increment;
            double x = Math.cos(phi) * r;
            double z = Math.sin(phi) * r;
            points.add(new Vec3(start.f_82479_ + x, start.f_82480_ + y * radius, start.f_82481_ + z));
        }
        return points;
    }

    public static int posOnLine(Vec3 start, Vec3 end, Collection<BlockPos> list) {
        list.add(BlockPos.m_274446_((Position)start));
        if (start.equals((Object)end)) {
            return 1;
        }
        int c = 1;
        double ex = Mth.m_14139_((double)-1.0E-7, (double)end.f_82479_, (double)start.f_82479_);
        double ey = Mth.m_14139_((double)-1.0E-7, (double)end.f_82480_, (double)start.f_82480_);
        double ez = Mth.m_14139_((double)-1.0E-7, (double)end.f_82481_, (double)start.f_82481_);
        double sx = Mth.m_14139_((double)-1.0E-7, (double)start.f_82479_, (double)end.f_82479_);
        double sy = Mth.m_14139_((double)-1.0E-7, (double)start.f_82480_, (double)end.f_82480_);
        double sz = Mth.m_14139_((double)-1.0E-7, (double)start.f_82481_, (double)end.f_82481_);
        int x = Mth.m_14107_((double)sx);
        int y = Mth.m_14107_((double)sy);
        int z = Mth.m_14107_((double)sz);
        double subX = ex - sx;
        double subY = ey - sy;
        double subZ = ez - sz;
        int signX = Mth.m_14205_((double)subX);
        int signY = Mth.m_14205_((double)subY);
        int signZ = Mth.m_14205_((double)subZ);
        double d9 = signX == 0 ? Double.MAX_VALUE : (double)signX / subX;
        double d10 = signY == 0 ? Double.MAX_VALUE : (double)signY / subY;
        double d11 = signZ == 0 ? Double.MAX_VALUE : (double)signZ / subZ;
        double d12 = d9 * (signX > 0 ? 1.0 - Mth.m_14185_((double)sx) : Mth.m_14185_((double)sx));
        double d13 = d10 * (signY > 0 ? 1.0 - Mth.m_14185_((double)sy) : Mth.m_14185_((double)sy));
        double d14 = d11 * (signZ > 0 ? 1.0 - Mth.m_14185_((double)sz) : Mth.m_14185_((double)sz));
        while (d12 <= 1.0 || d13 <= 1.0 || d14 <= 1.0) {
            if (d12 < d13) {
                if (d12 < d14) {
                    x += signX;
                    d12 += d9;
                } else {
                    z += signZ;
                    d14 += d11;
                }
            } else if (d13 < d14) {
                y += signY;
                d13 += d10;
            } else {
                z += signZ;
                d14 += d11;
            }
            list.add(new BlockPos(x, y, z));
            ++c;
        }
        return c;
    }

    public static Vector3f RGBtoHSV(int rgb) {
        int r = rgb >> 16 & 0xFF;
        int g = rgb >> 8 & 0xFF;
        int b = rgb & 0xFF;
        int max = Math.max(r, Math.max(g, b));
        int min = Math.min(r, Math.min(g, b));
        float v = max;
        float delta = max - min;
        if (max == 0) {
            float s = 0.0f;
            float h = -1.0f;
            return new Vector3f(h, s, 0.0f);
        }
        float s = delta / (float)max;
        float h = r == max ? (float)(g - b) / delta : (g == max ? 2.0f + (float)(b - r) / delta : 4.0f + (float)(r - g) / delta);
        h /= 6.0f;
        if (h < 0.0f) {
            h += 1.0f;
        }
        return new Vector3f(h, s, v / 255.0f);
    }
}

