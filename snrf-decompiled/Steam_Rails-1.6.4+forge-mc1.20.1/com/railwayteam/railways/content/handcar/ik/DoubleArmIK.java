/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.phys.Vec2
 */
package com.railwayteam.railways.content.handcar.ik;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec2;

public class DoubleArmIK {
    public static Vec2 calculateJointOffset(Vec2 topPoint, Vec2 bottomPoint, double k, double g) {
        double d = DoubleArmIK.distance(topPoint, bottomPoint);
        Vec2 localIntersection = DoubleArmIK.getIntersection(d, k, g);
        double dx = topPoint.f_82470_ - bottomPoint.f_82470_;
        double dy = topPoint.f_82471_ - bottomPoint.f_82471_;
        double alpha = Mth.m_14136_((double)dx, (double)dy);
        double r = localIntersection.m_165907_();
        float theta = (float)(Mth.m_14136_((double)localIntersection.f_82471_, (double)(-localIntersection.f_82470_)) - alpha);
        float globalX = (float)r * Mth.m_14089_((float)theta);
        float globalY = (float)r * Mth.m_14031_((float)theta);
        return new Vec2(globalX, globalY);
    }

    private static double distance(Vec2 topPoint, Vec2 bottomPoint) {
        topPoint = topPoint.m_165910_(bottomPoint.m_165913_());
        return topPoint.m_165907_();
    }

    private static Vec2 getIntersection(double d, double k, double g) {
        double g2 = g * g;
        double d2 = d * d;
        double k2 = k * k;
        double y = (g2 + d2 - k2) / (2.0 * d);
        double y2 = y * y;
        double x = Math.sqrt(g2 - y2);
        return new Vec2((float)x, (float)y);
    }
}

