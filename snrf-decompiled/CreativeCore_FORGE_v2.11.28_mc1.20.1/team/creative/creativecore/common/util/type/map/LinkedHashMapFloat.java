/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.util.type.map;

import java.text.DecimalFormat;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapFloat<K>
extends LinkedHashMap<K, Float> {
    public LinkedHashMapFloat() {
    }

    public LinkedHashMapFloat(Map<? extends K, ? extends Float> paramMap) {
        super(paramMap);
    }

    @Override
    public Float put(K paramK, Float paramV) {
        Float value = (Float)this.get(paramK);
        value = value != null ? Float.valueOf(value.floatValue() + paramV.floatValue()) : paramV;
        return super.put(paramK, value);
    }

    @Override
    public void putAll(Map<? extends K, ? extends Float> paramMap) {
        for (Map.Entry<K, Float> entry : paramMap.entrySet()) {
            this.put(entry.getKey(), entry.getValue());
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("[");
        boolean first = true;
        for (Map.Entry entry : this.entrySet()) {
            if (first) {
                first = false;
            } else {
                builder.append(",");
            }
            builder.append(entry.getKey()).append(": ").append(entry.getValue());
        }
        builder.append("]");
        return builder.toString();
    }

    public String toString(DecimalFormat df) {
        StringBuilder builder = new StringBuilder("[");
        boolean first = true;
        for (Map.Entry entry : this.entrySet()) {
            if (first) {
                first = false;
            } else {
                builder.append(",");
            }
            builder.append(entry.getKey()).append(": ").append(df.format(entry.getValue()));
        }
        builder.append("]");
        return builder.toString();
    }
}

