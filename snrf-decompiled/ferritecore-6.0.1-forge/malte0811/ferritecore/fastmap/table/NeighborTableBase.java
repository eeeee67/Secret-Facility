/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Table
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package malte0811.ferritecore.fastmap.table;

import com.google.common.collect.Table;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class NeighborTableBase<S>
implements Table<Property<?>, Comparable<?>, S> {
    protected static final String ISSUES_URL = "https://github.com/malte0811/FerriteCore/issues";

    public void clear() {
        NeighborTableBase.crashOnModify();
    }

    public final S put(@NotNull Property<?> rowKey, @NotNull Comparable<?> columnKey, @NotNull S value) {
        return (S)NeighborTableBase.crashOnModify();
    }

    public final void putAll(@NotNull Table<? extends Property<?>, ? extends Comparable<?>, ? extends S> table) {
        NeighborTableBase.crashOnModify();
    }

    public final S remove(@Nullable Object rowKey, @Nullable Object columnKey) {
        return (S)NeighborTableBase.crashOnModify();
    }

    private static <T> T crashOnModify() {
        throw new UnsupportedOperationException("A mod tried to modify the state neighbor table directly. Please report this at https://github.com/malte0811/FerriteCore/issues");
    }
}

