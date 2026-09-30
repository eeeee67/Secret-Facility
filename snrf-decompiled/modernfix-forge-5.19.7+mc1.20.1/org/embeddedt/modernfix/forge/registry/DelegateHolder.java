/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Holder$Reference
 *  net.minecraft.core.Registry
 *  net.minecraft.resources.ResourceKey
 */
package org.embeddedt.modernfix.forge.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public interface DelegateHolder<T> {
    public Holder.Reference<T> mfix$getDelegate(ResourceKey<Registry<T>> var1);

    public void mfix$setDelegate(ResourceKey<Registry<T>> var1, Holder.Reference<T> var2);
}

