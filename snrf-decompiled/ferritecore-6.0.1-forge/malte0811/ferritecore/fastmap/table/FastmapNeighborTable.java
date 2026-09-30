/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Table$Cell
 *  com.google.common.collect.Tables
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package malte0811.ferritecore.fastmap.table;

import com.google.common.collect.Table;
import com.google.common.collect.Tables;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import malte0811.ferritecore.ducks.FastMapStateHolder;
import malte0811.ferritecore.fastmap.FastMap;
import malte0811.ferritecore.fastmap.table.NeighborTableBase;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class FastmapNeighborTable<S>
extends NeighborTableBase<S> {
    private final FastMapStateHolder<S> owner;

    public FastmapNeighborTable(FastMapStateHolder<S> owner) {
        this.owner = owner;
    }

    public boolean contains(@Nullable Object rowKey, @Nullable Object columnKey) {
        if (!(columnKey instanceof Comparable) || !(rowKey instanceof Property)) {
            return false;
        }
        Property rowProperty = (Property)rowKey;
        Object valueInState = this.owner.getStateMap().getValue(this.owner.getStateIndex(), rowProperty);
        if (valueInState == null || valueInState.equals(columnKey)) {
            return false;
        }
        return rowProperty.m_6908_().contains(columnKey);
    }

    public boolean containsRow(@Nullable Object rowKey) {
        if (!(rowKey instanceof Property)) {
            return false;
        }
        Property rowProperty = (Property)rowKey;
        return this.owner.getStateMap().getValue(this.owner.getStateIndex(), rowProperty) != null;
    }

    public boolean containsColumn(@Nullable Object columnKey) {
        FastMap<S> map = this.owner.getStateMap();
        for (int i = 0; i < map.numProperties(); ++i) {
            Map.Entry<Property<?>, Comparable<?>> entry = map.getEntry(i, this.owner.getStateIndex());
            if (entry.getValue().equals(columnKey) || !entry.getKey().m_6908_().contains(columnKey)) continue;
            return true;
        }
        return false;
    }

    public boolean containsValue(@Nullable Object value) {
        if (value == null) {
            return false;
        }
        FastMap<S> map = this.owner.getStateMap();
        for (int propIndex = 0; propIndex < map.numProperties(); ++propIndex) {
            if (!this.isNeighbor(map.getKey(propIndex).getProperty(), value)) continue;
            return true;
        }
        return false;
    }

    private <T extends Comparable<T>> boolean isNeighbor(Property<T> prop, Object potentialNeighbor) {
        FastMap<S> map = this.owner.getStateMap();
        T valueInState = map.getValue(this.owner.getStateIndex(), prop);
        for (Comparable neighborValue : prop.m_6908_()) {
            S neighbor;
            if (neighborValue.equals(valueInState) || !potentialNeighbor.equals(neighbor = map.with(this.owner.getStateIndex(), prop, valueInState))) continue;
            return true;
        }
        return false;
    }

    public S get(@Nullable Object rowKey, @Nullable Object columnKey) {
        if (!(rowKey instanceof Property)) {
            return null;
        }
        Property rowProperty = (Property)rowKey;
        return this.owner.getStateMap().withUnsafe(this.owner.getStateIndex(), rowProperty, columnKey);
    }

    public boolean isEmpty() {
        return this.owner.getStateMap().isSingleState();
    }

    public int size() {
        int numNeighbors = 0;
        for (int i = 0; i < this.owner.getStateMap().numProperties(); ++i) {
            numNeighbors += this.owner.getStateMap().getKey(i).numValues();
        }
        return numNeighbors;
    }

    public Map<Comparable<?>, S> row(@NotNull Property<?> rowKey) {
        HashMap<Comparable, S> rowMap = new HashMap<Comparable, S>();
        Object contained = this.owner.getStateMap().getValue(this.owner.getStateIndex(), rowKey);
        for (Comparable val : rowKey.m_6908_()) {
            if (val.equals(contained)) continue;
            rowMap.put(val, this.owner.getStateMap().withUnsafe(this.owner.getStateIndex(), rowKey, val));
        }
        return rowMap;
    }

    public Map<Property<?>, S> column(@NotNull Comparable<?> columnKey) {
        FastMap<S> map = this.owner.getStateMap();
        int index = this.owner.getStateIndex();
        HashMap rowMap = new HashMap();
        for (int i = 0; i < map.numProperties(); ++i) {
            Property<?> rowKey = map.getKey(i).getProperty();
            Object contained = map.getValue(index, rowKey);
            for (Comparable val : rowKey.m_6908_()) {
                if (val.equals(contained) || !val.equals(columnKey)) continue;
                rowMap.put(rowKey, map.withUnsafe(index, rowKey, val));
            }
        }
        return rowMap;
    }

    public Set<Table.Cell<Property<?>, Comparable<?>, S>> cellSet() {
        FastMap<S> map = this.owner.getStateMap();
        int index = this.owner.getStateIndex();
        HashSet rowMap = new HashSet();
        for (int i = 0; i < map.numProperties(); ++i) {
            Property<?> rowKey = map.getKey(i).getProperty();
            Object contained = map.getValue(index, rowKey);
            for (Comparable val : rowKey.m_6908_()) {
                if (val.equals(contained)) continue;
                rowMap.add(Tables.immutableCell(rowKey, (Object)val, map.withUnsafe(index, rowKey, val)));
            }
        }
        return rowMap;
    }

    public Set<Property<?>> rowKeySet() {
        return this.owner.getVanillaPropertyMap().keySet();
    }

    public Set<Comparable<?>> columnKeySet() {
        FastMap<S> map = this.owner.getStateMap();
        HashSet rowMap = new HashSet();
        for (int i = 0; i < map.numProperties(); ++i) {
            Property<?> rowKey = map.getKey(i).getProperty();
            Object contained = map.getValue(this.owner.getStateIndex(), rowKey);
            for (Comparable val : rowKey.m_6908_()) {
                if (val.equals(contained)) continue;
                rowMap.add(val);
            }
        }
        return rowMap;
    }

    public Collection<S> values() {
        FastMap<S> map = this.owner.getStateMap();
        int index = this.owner.getStateIndex();
        HashSet<S> rowMap = new HashSet<S>();
        for (int i = 0; i < map.numProperties(); ++i) {
            Property<?> rowKey = map.getKey(i).getProperty();
            Object contained = map.getValue(index, rowKey);
            for (Comparable val : rowKey.m_6908_()) {
                if (val.equals(contained)) continue;
                rowMap.add(map.withUnsafe(index, rowKey, val));
            }
        }
        return rowMap;
    }

    public Map<Property<?>, Map<Comparable<?>, S>> rowMap() {
        FastMap<S> map = this.owner.getStateMap();
        HashMap rowMap = new HashMap();
        for (int i = 0; i < map.numProperties(); ++i) {
            Property<?> rowKey = map.getKey(i).getProperty();
            rowMap.put(rowKey, this.row(rowKey));
        }
        return rowMap;
    }

    public Map<Comparable<?>, Map<Property<?>, S>> columnMap() {
        Map<Property<?>, Map<Comparable<?>, S>> rowMap = this.rowMap();
        HashMap colMap = new HashMap();
        for (Map.Entry<Property<?>, Map<Comparable<?>, S>> entry : rowMap.entrySet()) {
            for (Map.Entry<Comparable<?>, S> innerEntry : entry.getValue().entrySet()) {
                colMap.computeIfAbsent(innerEntry.getKey(), $ -> new HashMap()).put(entry.getKey(), innerEntry.getValue());
            }
        }
        return colMap;
    }
}

