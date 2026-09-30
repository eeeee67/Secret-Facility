/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.util.math;

public class Maths {
    public static final float EPSILON = 0.001f;

    public static boolean smallerThanAndEquals(double a, double b) {
        return a < b || Maths.equals(a, b);
    }

    public static boolean greaterThanAndEquals(double a, double b) {
        return a > b || Maths.equals(a, b);
    }

    public static boolean equals(double a, double b) {
        return a == b || Math.abs(a - b) < (double)0.001f;
    }

    public static long tickToMs(int ticks) {
        return (long)ticks * 50L;
    }

    public static int msToTick(long ms) {
        return (int)(ms / 50L);
    }

    public static double safeDivide(double v1, double v2) {
        if (v1 == 0.0 || v2 == 0.0) {
            return 0.0;
        }
        return v1 / v2;
    }

    public static long safePercent(long v1, long v2) {
        if (v1 == 0L || v2 == 0L) {
            return 0L;
        }
        return v1 % v2;
    }

    public static float safeRound(double value) {
        return value != 0.0 ? (float)Math.round(value * 100.0) / 100.0f : 0.0f;
    }

    public static int min(int a, int b, int c) {
        return a <= b ? (a <= c ? a : c) : (b <= c ? b : c);
    }

    public static float min(float a, float b, float c) {
        return a <= b ? (a <= c ? a : c) : (b <= c ? b : c);
    }

    public static double min(double a, double b, double c) {
        return a <= b ? (a <= c ? a : c) : (b <= c ? b : c);
    }

    public static long min(long a, long b, long c) {
        return a <= b ? (a <= c ? a : c) : (b <= c ? b : c);
    }

    public static int max(int a, int b, int c) {
        return a >= b ? (a >= c ? a : c) : (b >= c ? b : c);
    }

    public static float max(float a, float b, float c) {
        return a >= b ? (a >= c ? a : c) : (b >= c ? b : c);
    }

    public static double max(double a, double b, double c) {
        return a >= b ? (a >= c ? a : c) : (b >= c ? b : c);
    }

    public static long max(long a, long b, long c) {
        return a >= b ? (a >= c ? a : c) : (b >= c ? b : c);
    }
}

