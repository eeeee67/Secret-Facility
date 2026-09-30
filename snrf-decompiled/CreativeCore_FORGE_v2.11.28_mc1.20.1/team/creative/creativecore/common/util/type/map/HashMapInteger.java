/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.util.type.map;

import java.util.HashMap;
import java.util.Map;

public class HashMapInteger<K>
extends HashMap<K, Integer> {
    public HashMapInteger() {
    }

    public HashMapInteger(Map<? extends K, ? extends Integer> paramMap) {
        super(paramMap);
    }

    public void scale(int scale) {
        for (Map.Entry entry : this.entrySet()) {
            entry.setValue((Integer)entry.getValue() * scale);
        }
    }

    @Override
    public Integer put(K paramK, Integer paramV) {
        Integer value = (Integer)this.get(paramK);
        value = value != null ? Integer.valueOf(value + paramV) : paramV;
        return super.put(paramK, value);
    }

    @Override
    public void putAll(Map<? extends K, ? extends Integer> paramMap) {
        for (Map.Entry<K, Integer> entry : paramMap.entrySet()) {
            this.put(entry.getKey(), entry.getValue());
        }
    }
}

