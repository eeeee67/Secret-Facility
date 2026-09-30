/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Function
 *  it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap
 *  net.minecraft.client.resources.model.BakedModel
 */
package org.embeddedt.modernfix.dynamicresources;

import it.unimi.dsi.fastutil.Function;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceLinkedOpenHashMap;
import java.util.concurrent.locks.StampedLock;
import net.minecraft.client.resources.model.BakedModel;

public class DynamicModelCache<K> {
    private final Reference2ReferenceLinkedOpenHashMap<K, BakedModel> cache = new Reference2ReferenceLinkedOpenHashMap();
    private final StampedLock lock = new StampedLock();
    private final Function<K, BakedModel> modelRetriever;
    private final boolean allowNulls;

    public DynamicModelCache(Function<K, BakedModel> modelRetriever, boolean allowNulls) {
        this.modelRetriever = modelRetriever;
        this.allowNulls = allowNulls;
    }

    public void clear() {
        long stamp = this.lock.writeLock();
        try {
            this.cache.clear();
        }
        finally {
            this.lock.unlock(stamp);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean needToPopulate(K state) {
        long stamp = this.lock.readLock();
        try {
            boolean bl = !this.cache.containsKey(state);
            return bl;
        }
        finally {
            this.lock.unlock(stamp);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private BakedModel getModelFromCache(K state) {
        long stamp = this.lock.readLock();
        try {
            BakedModel bakedModel = (BakedModel)this.cache.get(state);
            return bakedModel;
        }
        finally {
            this.lock.unlock(stamp);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private BakedModel cacheModel(K state) {
        BakedModel model = (BakedModel)this.modelRetriever.apply(state);
        long stamp = this.lock.writeLock();
        try {
            this.cache.putAndMoveToFirst(state, (Object)model);
            if (this.cache.size() >= 1000) {
                this.cache.removeLast();
            }
        }
        finally {
            this.lock.unlock(stamp);
        }
        return model;
    }

    public BakedModel get(K key) {
        BakedModel model = this.getModelFromCache(key);
        if (model == null && (!this.allowNulls || this.needToPopulate(key))) {
            model = this.cacheModel(key);
        }
        return model;
    }
}

