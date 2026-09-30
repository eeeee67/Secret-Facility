/*
 * Decompiled with CFR 0.152.
 */
package com.railwayteam.railways.mixin_interfaces;

public interface IUpdateCount {
    public int railways$getUpdateCount();

    public void railways$fromParent(IUpdateCount var1);

    public void railways$markUpdate();

    public static boolean outOfSync(IUpdateCount a, IUpdateCount b) {
        return a.railways$getUpdateCount() != b.railways$getUpdateCount();
    }
}

