/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.syncher.EntityDataSerializer
 */
package de.markusbordihn.easynpc.data.server;

import de.markusbordihn.easynpc.data.server.ServerDataIndex;
import net.minecraft.network.syncher.EntityDataSerializer;

public final class ServerDataAccessor<T> {
    private final ServerDataIndex serverDataIndex;
    private final EntityDataSerializer<T> entityDataSerializer;

    public ServerDataAccessor(int index, EntityDataSerializer<T> entityDataSerializer) {
        this(ServerDataIndex.getIndex(index), entityDataSerializer);
    }

    public ServerDataAccessor(ServerDataIndex serverDataIndex, EntityDataSerializer<T> entityDataSerializer) {
        this.serverDataIndex = serverDataIndex;
        this.entityDataSerializer = entityDataSerializer;
    }

    public ServerDataIndex getIndex() {
        return this.serverDataIndex;
    }

    public EntityDataSerializer<T> getSerializer() {
        return this.entityDataSerializer;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null && this.getClass() == object.getClass()) {
            ServerDataAccessor entityDataAccessor = (ServerDataAccessor)object;
            return this.serverDataIndex == entityDataAccessor.serverDataIndex;
        }
        return false;
    }

    public int hashCode() {
        return this.serverDataIndex.hashCode();
    }

    public String toString() {
        return "<custom data: " + this.serverDataIndex + " serializer:" + this.entityDataSerializer + ">";
    }
}

