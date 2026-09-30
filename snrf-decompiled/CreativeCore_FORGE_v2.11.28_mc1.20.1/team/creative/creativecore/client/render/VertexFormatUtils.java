/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.VertexFormat
 *  com.mojang.blaze3d.vertex.VertexFormatElement
 */
package team.creative.creativecore.client.render;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;

public class VertexFormatUtils {
    private static int VERTEX_FORMAT_SIZE;
    private static int VERTEX_FORMAT_INT_SIZE;
    private static int POSITION_OFFSET;
    private static int UV_OFFSET;

    public static void update() {
        VertexFormat format = DefaultVertexFormat.f_85811_;
        VERTEX_FORMAT_SIZE = format.m_86020_();
        VERTEX_FORMAT_INT_SIZE = format.m_86017_();
        UV_OFFSET = -1;
        ImmutableList elements = format.m_86023_();
        block4: for (int i = 0; i < elements.size(); ++i) {
            switch (((VertexFormatElement)elements.get(i)).m_86048_()) {
                case POSITION: {
                    POSITION_OFFSET = format.getOffset(i);
                    continue block4;
                }
                case UV: {
                    if (UV_OFFSET != -1) continue block4;
                    UV_OFFSET = format.getOffset(i);
                }
            }
        }
    }

    public static int blockFormatSize() {
        return VERTEX_FORMAT_SIZE;
    }

    public static int blockFormatIntSize() {
        return VERTEX_FORMAT_INT_SIZE;
    }

    public static int blockPositionOffset() {
        return POSITION_OFFSET;
    }

    public static int blockUvOffset() {
        return UV_OFFSET;
    }

    static {
        VertexFormatUtils.update();
    }
}

