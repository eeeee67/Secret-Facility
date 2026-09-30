/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntArrayMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMaps
 *  net.minecraft.world.level.block.state.StateDefinition
 *  net.minecraft.world.level.block.state.StateHolder
 */
package org.embeddedt.modernfix.blockstate;

import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.StateHolder;

public class FerriteCorePostProcess {
    private static final boolean willPostProcess;
    private static final MethodHandle theTable;
    private static final MethodHandle toKeyIndex;
    private static final Object2IntMap<?> EMPTY_MAP;

    public static <O, S extends StateHolder<O, S>> void postProcess(StateDefinition<O, S> state) {
        if (!willPostProcess) {
            return;
        }
        try {
            if (state.m_61092_().size() == 0) {
                for (StateHolder holder : state.m_61056_()) {
                    Object table = theTable.invoke(holder);
                    toKeyIndex.invoke(table, EMPTY_MAP);
                }
            }
        }
        catch (Throwable e) {
            e.printStackTrace();
        }
    }

    static {
        boolean success = true;
        MethodHandle table = null;
        MethodHandle keyIndex = null;
        try {
            Class<?> fastMap = Class.forName("malte0811.ferritecore.fastmap.FastMap");
            Field field = fastMap.getDeclaredField("toKeyIndex");
            field.setAccessible(true);
            keyIndex = MethodHandles.publicLookup().unreflectSetter(field);
            field = StateHolder.class.getDeclaredField("ferritecore_globalTable");
            field.setAccessible(true);
            table = MethodHandles.publicLookup().unreflectGetter(field);
        }
        catch (ReflectiveOperationException | RuntimeException e) {
            e.printStackTrace();
            success = false;
        }
        willPostProcess = success;
        theTable = table;
        toKeyIndex = keyIndex;
        Object2IntArrayMap map = new Object2IntArrayMap();
        map.defaultReturnValue(-1);
        EMPTY_MAP = Object2IntMaps.unmodifiable((Object2IntMap)map);
    }
}

