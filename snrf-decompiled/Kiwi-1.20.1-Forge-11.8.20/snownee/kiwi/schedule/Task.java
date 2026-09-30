/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
package snownee.kiwi.schedule;

import javax.annotation.Nullable;
import snownee.kiwi.schedule.ITicker;

public abstract class Task<T extends ITicker> {
    public abstract boolean tick(T var1);

    @Nullable
    public abstract T ticker();

    public boolean shouldSave() {
        return true;
    }
}

