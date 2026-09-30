/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.FerriteCoreEntrySetAccess
 *  com.google.common.collect.UnmodifiableIterator
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package malte0811.ferritecore.fastmap.immutable;

import com.google.common.collect.FerriteCoreEntrySetAccess;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Map;
import malte0811.ferritecore.ducks.FastMapStateHolder;
import malte0811.ferritecore.fastmap.FastMap;
import malte0811.ferritecore.fastmap.immutable.FastMapEntryIterator;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class FastMapEntryEntrySet
extends FerriteCoreEntrySetAccess<Property<?>, Comparable<?>> {
    private final FastMapStateHolder<?> viewedState;

    public FastMapEntryEntrySet(FastMapStateHolder<?> viewedState) {
        this.viewedState = viewedState;
    }

    @NotNull
    public UnmodifiableIterator<Map.Entry<Property<?>, Comparable<?>>> iterator() {
        return new FastMapEntryIterator<Map.Entry<Property<?>, Comparable<?>>>(this.viewedState){

            @Override
            protected Map.Entry<Property<?>, Comparable<?>> getEntry(int propertyIndex, FastMap<?> map, int stateIndex) {
                return map.getEntry(propertyIndex, stateIndex);
            }
        };
    }

    public int size() {
        return this.viewedState.getStateMap().numProperties();
    }

    public boolean contains(@Nullable Object object) {
        if (!(object instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry)object;
        Comparable<?> valueInMap = this.viewedState.getStateMap().getValue(this.viewedState.getStateIndex(), entry.getKey());
        return valueInMap != null && valueInMap.equals(((Map.Entry)object).getValue());
    }

    public boolean isPartialView() {
        return false;
    }
}

