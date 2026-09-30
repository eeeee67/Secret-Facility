/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 */
package team.creative.creativecore.common.gui.parser;

import net.minecraft.network.chat.Component;

@FunctionalInterface
public interface IntValueParser {
    public static final IntValueParser NONE = (v, max) -> "" + v;
    public static final IntValueParser PIXELS = (v, max) -> v + "px";
    public static final IntValueParser BLOCKS = (v, max) -> Component.m_237110_((String)"minecraft.blocks.counting", (Object[])new Object[]{v}).getString();

    public String parse(int var1, int var2);
}

