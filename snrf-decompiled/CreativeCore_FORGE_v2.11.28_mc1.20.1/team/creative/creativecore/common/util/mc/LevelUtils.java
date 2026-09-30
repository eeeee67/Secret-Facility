/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.Containers
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 */
package team.creative.creativecore.common.util.mc;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import team.creative.creativecore.common.level.ISubLevel;

public class LevelUtils {
    public static void dropItem(Level level, List<ItemStack> stacks, BlockPos pos) {
        for (int i = 0; i < stacks.size(); ++i) {
            LevelUtils.dropItem(level, stacks.get(i), pos);
        }
    }

    public static void dropItem(Level level, ItemStack stack, BlockPos pos) {
        if (stack == null) {
            return;
        }
        if (level instanceof ISubLevel) {
            pos = ((ISubLevel)level).transformToRealWorld(pos);
            level = ((ISubLevel)level).getRealLevel();
        }
        Containers.m_18992_((Level)level, (double)pos.m_123341_(), (double)pos.m_123342_(), (double)pos.m_123343_(), (ItemStack)stack);
    }

    public static void dropItem(Player player, ItemStack stack) {
        if (stack != null) {
            LevelUtils.dropItem(player.m_9236_(), stack, player.m_20183_());
        }
    }

    public static void dropItem(Player player, List<ItemStack> stacks) {
        for (int i = 0; i < stacks.size(); ++i) {
            LevelUtils.dropItem(player, stacks.get(i));
        }
    }
}

