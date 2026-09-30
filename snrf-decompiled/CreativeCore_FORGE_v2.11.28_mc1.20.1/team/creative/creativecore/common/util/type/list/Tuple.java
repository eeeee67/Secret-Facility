/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.util.type.list;

import java.util.Map;

public class Tuple<K, V>
implements Map.Entry<K, V> {
    public K key;
    public V value;

    public Tuple(K key, V value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public K getKey() {
        return this.key;
    }

    @Override
    public V getValue() {
        return this.value;
    }

    @Override
    public V setValue(V value) {
        this.value = value;
        return value;
    }

    @Override
    public int hashCode() {
        return this.key.hashCode();
    }

    public boolean is(K key) {
        if (this.key != null) {
            return this.key.equals(key);
        }
        return key == null;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Tuple) {
            Tuple tuple = (Tuple)obj;
            return this.key.equals(tuple.key);
        }
        return false;
    }

    public String toString() {
        return "(" + this.key + "," + this.value + ")";
    }
}

