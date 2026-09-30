/*
 * Decompiled with CFR 0.152.
 */
package com.lowdragmc.shimmer.comp.iris;

import com.lowdragmc.shimmer.comp.iris.ShaderpackInjection;
import java.util.function.Predicate;

public class ShaderpackInjections {
    public static void injectShaders() {
        ShaderpackInjections.injectTerrain();
    }

    public static void injectTerrain() {
        ShaderpackInjection.TERRAIN.registerTerrainVshInjection(ShaderpackInjections.contains("BSL Shaders"), s -> ShaderpackInjections.injectBefore(s, "if (mc_Entity.x >= 10200 && mc_Entity.x < 10300)", ShaderpackInjections.bloomUV("mat = 3.0;")));
        ShaderpackInjection.TERRAIN.registerTerrainVshInjection(ShaderpackInjections.contains("_   ___ _____ ___    _   _    _____  __"), s -> ShaderpackInjections.injectBefore(s, "if (mc_Entity.x == 10269 || mc_Entity.x == 10273 || mc_Entity.x == 10274)", ShaderpackInjections.bloomUV("mat = 4.0;")));
        ShaderpackInjection.TERRAIN.registerTerrainVshInjection(ShaderpackInjections.contains("Complementary"), s -> ShaderpackInjections.injectAfter(s, "mat = int(mc_Entity.x + 0.5);", ShaderpackInjections.bloomUV("mat = 11000;")));
        ShaderpackInjection.TERRAIN.registerTerrainFshInjection(ShaderpackInjections.contains("Complementary"), s -> ShaderpackInjections.injectBefore(s, "vec2 lmCoordM = lmCoord;", "if (mat == 11000) emission = 4.0;"));
        ShaderpackInjection.TERRAIN.registerTerrainVshInjection(ShaderpackInjections.contains("Super Duper Vanilla"), s -> ShaderpackInjections.injectAfter(s, "blockId = int(mc_Entity.x);", ShaderpackInjections.bloomUV("blockId = 11000;")));
        ShaderpackInjection.TERRAIN.registerTerrainFshInjection(ShaderpackInjections.contains("Super Duper Vanilla"), s -> ShaderpackInjections.injectBefore(s, "material.albedo.rgb = toLinear(material.albedo.rgb);", "if (blockId == 11000) {material.emissive = .5;material.smoothness = 0.9;}"));
    }

    private static Predicate<String> contains(String str) {
        return s -> s.contains(str);
    }

    private static String injectBefore(String content, String before, String injection) {
        int index = content.indexOf(before);
        if (index == -1) {
            return content;
        }
        return content.substring(0, index) + injection + content.substring(index);
    }

    private static String injectAfter(String content, String after, String injection) {
        int index = content.indexOf(after);
        if (index == -1) {
            return content;
        }
        return content.substring(0, index + after.length()) + injection + content.substring(index + after.length());
    }

    private static String bloomUV(String injection) {
        return "if((int(gl_MultiTexCoord1.x) & 0x100) != 0) {%s}".formatted(injection);
    }
}

