/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package com.railwayteam.railways.util;

import org.jetbrains.annotations.ApiStatus;

public class MixinVariables {
    @ApiStatus.Internal
    public static boolean trackEdgeTemporarilyFlipped = false;
    @ApiStatus.Internal
    public static boolean trackEdgeCarriageTravelling = false;
    @ApiStatus.Internal
    public static boolean temporarilySkipSwitches = false;
    @ApiStatus.Internal
    public static int signalPropagatorCallDepth = 0;
    @ApiStatus.Internal
    public static int navigationCallDepth = 0;
    @ApiStatus.Internal
    public static boolean largeGhastFireballExplosion = false;
}

