/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.config.premade;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class NamedList<T>
extends LinkedHashMap<String, T> {
    @Override
    public Set<Map.Entry<String, T>> entrySet() {
        return super.entrySet();
    }

    @Override
    public Set<String> keySet() {
        return super.keySet();
    }
}

