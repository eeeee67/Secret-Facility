/*
 * Decompiled with CFR 0.152.
 */
package com.lowdragmc.shimmer.core;

public interface IMainTarget {
    public int getColorBloomTextureId();

    public void clearBloomTexture(boolean var1);

    public void destroyBloomTextureBuffers();

    public void setBloomFilterMode(int var1);

    public void createBuffersHeads(int var1, int var2, boolean var3);

    public void createBuffersTail(int var1, int var2, boolean var3);
}

