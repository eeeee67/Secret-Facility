/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.searchtree.RefreshableSearchTree
 *  net.minecraft.world.item.ItemStack
 */
package org.embeddedt.modernfix.searchtree;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.searchtree.RefreshableSearchTree;
import net.minecraft.world.item.ItemStack;
import org.embeddedt.modernfix.core.ModernFixMixinPlugin;
import org.embeddedt.modernfix.searchtree.DummySearchTree;

public class SearchTreeProviderRegistry {
    private static final List<Provider> searchTreeProviders = new ArrayList<Provider>();

    public static synchronized Provider getSearchTreeProvider() {
        for (Provider p : searchTreeProviders) {
            if (!p.canUse()) continue;
            return p;
        }
        if (ModernFixMixinPlugin.instance.isOptionEnabled("perf.blast_search_trees.force.Registry")) {
            return DummySearchTree.PROVIDER;
        }
        return null;
    }

    public static synchronized void register(Provider p) {
        if (p.canUse()) {
            searchTreeProviders.add(p);
        }
    }

    public static interface Provider {
        public RefreshableSearchTree<ItemStack> getSearchTree(boolean var1);

        public boolean canUse();

        public String getName();
    }
}

