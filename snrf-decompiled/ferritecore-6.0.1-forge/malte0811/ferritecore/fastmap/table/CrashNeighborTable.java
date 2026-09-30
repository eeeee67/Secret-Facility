/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Table$Cell
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package malte0811.ferritecore.fastmap.table;

import com.google.common.collect.Table;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import malte0811.ferritecore.fastmap.table.NeighborTableBase;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CrashNeighborTable<S>
extends NeighborTableBase<S> {
    private static final CrashNeighborTable<?> INSTANCE = new CrashNeighborTable();

    public static <S> CrashNeighborTable<S> getInstance() {
        return INSTANCE;
    }

    private CrashNeighborTable() {
    }

    public boolean contains(@Nullable Object rowKey, @Nullable Object columnKey) {
        return (Boolean)CrashNeighborTable.crashOnAccess();
    }

    public boolean containsRow(@Nullable Object rowKey) {
        return (Boolean)CrashNeighborTable.crashOnAccess();
    }

    public boolean containsColumn(@Nullable Object columnKey) {
        return (Boolean)CrashNeighborTable.crashOnAccess();
    }

    public boolean containsValue(@Nullable Object value) {
        return (Boolean)CrashNeighborTable.crashOnAccess();
    }

    public S get(@Nullable Object rowKey, @Nullable Object columnKey) {
        return (S)CrashNeighborTable.crashOnAccess();
    }

    public boolean isEmpty() {
        return (Boolean)CrashNeighborTable.crashOnAccess();
    }

    public int size() {
        return (Integer)CrashNeighborTable.crashOnAccess();
    }

    public Map<Comparable<?>, S> row(@NotNull Property<?> rowKey) {
        return (Map)CrashNeighborTable.crashOnAccess();
    }

    public Map<Property<?>, S> column(@NotNull Comparable<?> columnKey) {
        return (Map)CrashNeighborTable.crashOnAccess();
    }

    public Set<Table.Cell<Property<?>, Comparable<?>, S>> cellSet() {
        return (Set)CrashNeighborTable.crashOnAccess();
    }

    public Set<Property<?>> rowKeySet() {
        return (Set)CrashNeighborTable.crashOnAccess();
    }

    public Set<Comparable<?>> columnKeySet() {
        return (Set)CrashNeighborTable.crashOnAccess();
    }

    public Collection<S> values() {
        return (Collection)CrashNeighborTable.crashOnAccess();
    }

    public Map<Property<?>, Map<Comparable<?>, S>> rowMap() {
        return (Map)CrashNeighborTable.crashOnAccess();
    }

    public Map<Comparable<?>, Map<Property<?>, S>> columnMap() {
        return (Map)CrashNeighborTable.crashOnAccess();
    }

    private static <T> T crashOnAccess() {
        throw new UnsupportedOperationException("A mod tried to access the state neighbor table directly. Please report this at https://github.com/malte0811/FerriteCore/issues. As a temporary workaround you can enable \"populateNeighborTable\" in the FerriteCore config");
    }
}

