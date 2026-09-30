/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.util.type.map;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class HashMapDouble<K>
extends HashMap<K, Double> {
    public HashMapDouble() {
    }

    public HashMapDouble(Map<? extends K, ? extends Double> paramMap) {
        super(paramMap);
    }

    public void scale(double scale) {
        for (Map.Entry entry : this.entrySet()) {
            entry.setValue((Double)entry.getValue() * scale);
        }
    }

    @Override
    public Double put(K paramK, Double paramV) {
        Double value = (Double)this.get(paramK);
        value = value != null ? Double.valueOf(value + paramV) : paramV;
        return super.put(paramK, value);
    }

    @Override
    public void putAll(Map<? extends K, ? extends Double> paramMap) {
        for (Map.Entry<K, Double> entry : paramMap.entrySet()) {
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

