/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntArrayMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  org.lwjgl.opengl.GL43
 */
package com.lowdragmc.shimmer.client.shader;

import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import org.lwjgl.opengl.GL43;

public class Query {
    public static int queryUniformBlockIndex(int programId, String uniformBlockName) {
        return GL43.glGetUniformBlockIndex((int)programId, (CharSequence)uniformBlockName);
    }

    public static Object2IntMap<String> queryUniformOffsetInUniformBufferOffset(int programID, int uboIndex) {
        Object2IntArrayMap map = new Object2IntArrayMap();
        int[] propNumberActiveVariable = new int[]{37636};
        int[] propActiveVariable = new int[]{37637};
        int[] propOffset = new int[]{37628};
        int[] activeUniforms = new int[1];
        int[] lengthOne = new int[]{1};
        GL43.glGetProgramResourceiv((int)programID, (int)37602, (int)uboIndex, (int[])propNumberActiveVariable, (int[])lengthOne, (int[])activeUniforms);
        int[] data = new int[activeUniforms[0]];
        GL43.glGetProgramResourceiv((int)programID, (int)37602, (int)uboIndex, (int[])propActiveVariable, (int[])lengthOne, (int[])data);
        int[] offsetData = new int[1];
        for (int uniformIndex = 0; uniformIndex < activeUniforms[0]; ++uniformIndex) {
            String name = GL43.glGetProgramResourceName((int)programID, (int)37601, (int)data[uniformIndex]);
            GL43.glGetProgramResourceiv((int)programID, (int)37601, (int)data[uniformIndex], (int[])propOffset, (int[])lengthOne, (int[])offsetData);
            map.put((Object)name, offsetData[0]);
        }
        return map;
    }
}

