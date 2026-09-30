/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Table
 *  net.minecraft.world.level.block.state.properties.Property
 */
package malte0811.ferritecore.ducks;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Table;
import malte0811.ferritecore.fastmap.FastMap;
import net.minecraft.world.level.block.state.properties.Property;

public interface FastMapStateHolder<S> {
    public FastMap<S> getStateMap();

    public void setStateMap(FastMap<S> var1);

    public int getStateIndex();

    public void setStateIndex(int var1);

    public ImmutableMap<Property<?>, Comparable<?>> getVanillaPropertyMap();

    public void replacePropertyMap(ImmutableMap<Property<?>, Comparable<?>> var1);

    public void setNeighborTable(Table<Property<?>, Comparable<?>, S> var1);

    public Table<Property<?>, Comparable<?>, S> getNeighborTable();
}

