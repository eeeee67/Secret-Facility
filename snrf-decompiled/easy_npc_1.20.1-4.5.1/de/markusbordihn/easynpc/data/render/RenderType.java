/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.data.render;

import java.util.stream.Stream;

public enum RenderType {
    CUSTOM,
    DEFAULT,
    CUSTOM_ENTITY;


    public static RenderType get(String renderType) {
        if (renderType == null || renderType.isEmpty()) {
            return DEFAULT;
        }
        try {
            return RenderType.valueOf(renderType);
        }
        catch (IllegalArgumentException e) {
            return DEFAULT;
        }
    }

    public static Stream<String> getRenderTypeNames() {
        return Stream.of(RenderType.values()).map(Enum::name);
    }
}

