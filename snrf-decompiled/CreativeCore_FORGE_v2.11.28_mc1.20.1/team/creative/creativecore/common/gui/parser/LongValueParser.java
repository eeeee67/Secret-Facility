/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.gui.parser;

import team.creative.creativecore.common.util.math.Maths;
import team.creative.creativecore.common.util.math.TimeMath;

@FunctionalInterface
public interface LongValueParser {
    public static final LongValueParser NONE = (v, max) -> "" + v;
    public static final LongValueParser TIME = (v, max) -> TimeMath.timestamp(v > max ? Maths.safePercent(v, max) : v);
    public static final LongValueParser TIME_DURATION = (v, max) -> TIME.parse(v, max) + "/" + TimeMath.timestamp(max);
    public static final LongValueParser TIME_TICK = (v, max) -> TimeMath.timestamp(Maths.tickToMs((int)(v > max ? Maths.safePercent(v, max) : v)));
    public static final LongValueParser TIME_DURATION_TICK = (v, max) -> TIME_TICK.parse(v, max) + "/" + TimeMath.timestamp(Maths.tickToMs((int)max));

    public String parse(long var1, long var3);
}

