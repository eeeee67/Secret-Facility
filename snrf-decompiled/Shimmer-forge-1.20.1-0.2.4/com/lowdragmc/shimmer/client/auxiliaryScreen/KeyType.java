/*
 * Decompiled with CFR 0.152.
 */
package com.lowdragmc.shimmer.client.auxiliaryScreen;

import java.util.List;

public enum KeyType {
    COLORED_BLOCK,
    LIGHT_ITEM,
    BLOOM_PARTICLE,
    BLOOM_FLUID,
    BLOOM_BLOCK;

    public static final List<KeyType> VALUES;
    public static final KeyType DEFAULT;

    static {
        VALUES = List.of(KeyType.values());
        DEFAULT = VALUES.get(0);
    }
}

