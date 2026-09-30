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

public abstract class NetworkFieldType<T> {
    public abstract void write(T var1, Class var2, @Nullable Type var3, FriendlyByteBuf var4);

    public abstract T read(Class var1, @Nullable Type var2, FriendlyByteBuf var3);
}

