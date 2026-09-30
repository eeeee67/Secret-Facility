/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.ReloadableServerResources
 */
package org.embeddedt.modernfix.duck.reuse_datapacks;

import java.util.Collection;
import net.minecraft.server.ReloadableServerResources;

public interface ICachingResourceClient {
    public void setCachedResources(ReloadableServerResources var1);

    public void setCachedDataPackConfig(Collection<String> var1);
}

