/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.searchtree.RefreshableSearchTree
 *  net.minecraft.world.item.ItemStack
 */
package org.embeddedt.modernfix.searchtree;

import java.util.Collections;
import java.util.List;
import net.minecraft.client.searchtree.RefreshableSearchTree;
import net.minecraft.world.item.ItemStack;
import org.embeddedt.modernfix.searchtree.SearchTreeProviderRegistry;

public class DummySearchTree<T>
implements RefreshableSearchTree<T> {
    static final SearchTreeProviderRegistry.Provider PROVIDER = new SearchTreeProviderRegistry.Provider(){

        @Override
        public RefreshableSearchTree<ItemStack> getSearchTree(boolean tag) {
            return new DummySearchTree<ItemStack>();
        }

        @Override
        public boolean canUse() {
            return true;
        }

        @Override
        public String getName() {
            return "Dummy";
        }
    };

    public void m_214078_() {
    }

    public List<T> m_6293_(String pSearchText) {
        return Collections.emptyList();
    }
}

