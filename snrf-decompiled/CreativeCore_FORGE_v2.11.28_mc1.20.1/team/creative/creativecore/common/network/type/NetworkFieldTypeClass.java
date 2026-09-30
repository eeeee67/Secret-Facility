/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  org.jetbrains.annotations.Nullable
 */
package team.creative.creativecore.common.network.type;

import java.lang.reflect.Type;
import net.minecraft.network.FriendlyByteBuf;
import org.jetbrains.annotations.Nullable;
import team.creative.creativecore.common.network.type.NetworkFieldType;

public abstract class NetworkFieldTypeClass<T>
extends NetworkFieldType<T> {
    protected abstract void writeContent(T var1, FriendlyByteBuf var2);

    @Override
    public final void write(T content, Class classType, @Nullable Type genericType, FriendlyByteBuf buffer) {
        this.writeContent(content, buffer);
    }

    protected abstract T readContent(FriendlyByteBuf var1);

    @Override
    public final T read(Class classType, @Nullable Type genericType, FriendlyByteBuf buffer) {
        return this.readContent(buffer);
    }
}

