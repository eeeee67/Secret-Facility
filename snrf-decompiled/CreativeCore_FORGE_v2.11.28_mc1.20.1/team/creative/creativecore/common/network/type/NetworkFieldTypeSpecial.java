/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.network.type;

import java.lang.reflect.Type;
import java.util.function.BiPredicate;
import team.creative.creativecore.common.network.type.NetworkFieldType;

public abstract class NetworkFieldTypeSpecial<T>
extends NetworkFieldType<T> {
    public final BiPredicate<Class, Type> predicate;

    public NetworkFieldTypeSpecial(BiPredicate<Class, Type> predicate) {
        this.predicate = predicate;
    }
}

