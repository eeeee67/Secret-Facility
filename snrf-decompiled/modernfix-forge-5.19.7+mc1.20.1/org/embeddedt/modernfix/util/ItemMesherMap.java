/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.model.ModelResourceLocation
 *  net.minecraft.core.registries.BuiltInRegistries
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.embeddedt.modernfix.util;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ItemMesherMap<K>
implements Map<K, ModelResourceLocation> {
    private final Function<K, ModelResourceLocation> getLocation;

    public ItemMesherMap(Function<K, ModelResourceLocation> getLocation) {
        this.getLocation = getLocation;
    }

    @Override
    public int size() {
        return BuiltInRegistries.f_257033_.m_6566_().size();
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public boolean containsKey(Object key) {
        return true;
    }

    @Override
    public boolean containsValue(Object value) {
        return false;
    }

    @Override
    public ModelResourceLocation get(Object key) {
        return this.getLocation.apply(key);
    }

    @Override
    @Nullable
    public ModelResourceLocation put(K key, ModelResourceLocation value) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ModelResourceLocation remove(Object key) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void putAll(@NotNull Map<? extends K, ? extends ModelResourceLocation> m) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override
    @NotNull
    public Set<K> keySet() {
        throw new UnsupportedOperationException();
    }

    @Override
    @NotNull
    public Collection<ModelResourceLocation> values() {
        throw new UnsupportedOperationException();
    }

    @Override
    @NotNull
    public Set<Map.Entry<K, ModelResourceLocation>> entrySet() {
        throw new UnsupportedOperationException();
    }
}

