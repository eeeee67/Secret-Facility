/*
 * Decompiled with CFR 0.152.
 */
package de.markusbordihn.easynpc.data.server;

import de.markusbordihn.easynpc.data.server.ServerDataAccessor;

public final class ServerDataItem<T> {
    final ServerDataAccessor<T> entityDataAccessor;
    private T value;

    public ServerDataItem(ServerDataAccessor<T> entityDataAccessor, T value) {
        this.entityDataAccessor = entityDataAccessor;
        this.value = value;
    }

    public ServerDataAccessor<T> getAccessor() {
        return this.entityDataAccessor;
    }

    public T getValue() {
        return this.value;
    }

    public void setValue(T customData) {
        this.value = customData;
    }
}

