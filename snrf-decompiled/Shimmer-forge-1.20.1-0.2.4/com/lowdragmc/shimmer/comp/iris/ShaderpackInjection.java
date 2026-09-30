/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Tuple
 */
package com.lowdragmc.shimmer.comp.iris;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.util.Tuple;

public enum ShaderpackInjection {
    TERRAIN;

    private final List<Tuple<Predicate<String>, Function<String, String>>> VSH_INJECTIONS = new ArrayList<Tuple<Predicate<String>, Function<String, String>>>();
    private final List<Tuple<Predicate<String>, Function<String, String>>> FSH_INJECTIONS = new ArrayList<Tuple<Predicate<String>, Function<String, String>>>();

    public void registerTerrainVshInjection(Predicate<String> predicate, Function<String, String> injection) {
        this.VSH_INJECTIONS.add((Tuple<Predicate<String>, Function<String, String>>)new Tuple(predicate, injection));
    }

    public void registerTerrainFshInjection(Predicate<String> predicate, Function<String, String> injection) {
        this.FSH_INJECTIONS.add((Tuple<Predicate<String>, Function<String, String>>)new Tuple(predicate, injection));
    }

    public String injectTerrainVsh(String vsh) {
        for (Tuple<Predicate<String>, Function<String, String>> injection : this.VSH_INJECTIONS) {
            if (!((Predicate)injection.m_14418_()).test(vsh)) continue;
            return (String)((Function)injection.m_14419_()).apply(vsh);
        }
        return vsh;
    }

    public String injectTerrainFsh(String fsh) {
        for (Tuple<Predicate<String>, Function<String, String>> injection : this.FSH_INJECTIONS) {
            if (!((Predicate)injection.m_14418_()).test(fsh)) continue;
            return (String)((Function)injection.m_14419_()).apply(fsh);
        }
        return fsh;
    }
}

