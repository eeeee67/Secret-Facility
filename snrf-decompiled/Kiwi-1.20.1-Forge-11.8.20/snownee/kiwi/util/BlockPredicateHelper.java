/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.critereon.BlockPredicate
 *  net.minecraft.advancements.critereon.NbtPredicate
 *  net.minecraft.world.level.block.state.BlockState
 *  org.apache.commons.lang3.NotImplementedException
 */
package snownee.kiwi.util;

import net.minecraft.advancements.critereon.BlockPredicate;
import net.minecraft.advancements.critereon.NbtPredicate;
import net.minecraft.world.level.block.state.BlockState;
import org.apache.commons.lang3.NotImplementedException;

public class BlockPredicateHelper {
    public static boolean fastMatch(BlockPredicate predicate, BlockState blockstate) {
        if (predicate == BlockPredicate.f_17902_) {
            return true;
        }
        if (predicate.f_17903_ != null && !blockstate.m_204336_(predicate.f_17903_)) {
            return false;
        }
        if (predicate.f_146710_ != null && !predicate.f_146710_.contains(blockstate.m_60734_())) {
            return false;
        }
        if (!predicate.f_17905_.m_67667_(blockstate)) {
            return false;
        }
        if (predicate.f_17906_ != NbtPredicate.f_57471_) {
            throw new NotImplementedException();
        }
        return true;
    }
}

