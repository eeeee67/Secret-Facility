/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.mixin_interfaces;

import org.jetbrains.annotations.Nullable;

public interface ICarriageBufferDistanceTracker {
    @Nullable
    public Integer railways$getLeadingDistance();

    @Nullable
    public Integer railways$getTrailingDistance();

    public void railways$setLeadingDistance(int var1);

    public void railways$setTrailingDistance(int var1);
}

