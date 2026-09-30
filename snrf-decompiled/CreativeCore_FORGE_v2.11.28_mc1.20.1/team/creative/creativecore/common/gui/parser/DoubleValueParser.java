/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 */
package team.creative.creativecore.common.gui.parser;

import net.minecraft.network.chat.Component;
import team.creative.creativecore.common.util.math.Maths;

@FunctionalInterface
public interface DoubleValueParser {
    public static final DoubleValueParser NONE = (v, max) -> "" + Maths.safeRound(v);
    public static final DoubleValueParser BLOCKS = (v, max) -> Component.m_237110_((String)"minecraft.blocks.counting", (Object[])new Object[]{Float.valueOf(Maths.safeRound(v))}).getString();
    public static final DoubleValueParser PERCENT = (v, max) -> (int)(Maths.safeDivide(v, max) * 100.0) + "%";
    public static final DoubleValueParser ANGLE = (v, max) -> Maths.safeRound(v) + "\u00b0";

    public String parse(double var1, double var3);
}

