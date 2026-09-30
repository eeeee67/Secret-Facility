/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.util.type.map;

import java.text.DecimalFormat;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDouble<K>
extends LinkedHashMap<K, Double> {
    public LinkedHashMapDouble() {
    }

    public LinkedHashMapDouble(Map<? extends K, ? extends Double> paramMap) {
        super(paramMap);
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

