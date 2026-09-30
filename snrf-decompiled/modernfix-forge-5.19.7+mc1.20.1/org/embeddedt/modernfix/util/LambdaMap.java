/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.embeddedt.modernfix.util;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class LambdaMap<K, V>
implements Map<K, V> {
    private final Function<K, V> mapSupplier;

    public LambdaMap(Function<K, V> supplier) {
        this.mapSupplier = supplier;
    }

    @Override
    public int size() {
        return 1;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public boolean containsKey(Object o) {
        return true;
    }

    @Override
    public boolean containsValue(Object o) {
        return true;
    }

    @Override
    public V get(Object o) {
        return this.mapSupplier.apply(o);
    }

    @Override
    @Nullable
    public V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override
    public V remove(Object o) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void putAll(@NotNull Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
    }

    @Override
    @NotNull
    public Set<K> keySet() {
        return Collections.emptySet();
    }

    @Override
    @NotNull
    public Collection<V> values() {
        return Collections.emptyList();
    }

    @Override
    @NotNull
    public Set<Map.Entry<K, V>> entrySet() {
        return Collections.emptySet();
    }
}

