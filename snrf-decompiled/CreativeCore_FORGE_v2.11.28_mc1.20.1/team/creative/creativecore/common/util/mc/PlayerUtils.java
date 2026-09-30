/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.GameType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.common.ForgeMod
 */
package team.creative.creativecore.common.util.mc;

import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.ForgeMod;

public class PlayerUtils {
    public static CompoundTag getPersistentData(Player player) {
        return player.getPersistentData();
    }

    @OnlyIn(value=Dist.CLIENT)
    private static GameType getGameTypeClient(Player player) {
        return Minecraft.m_91087_().f_91072_.m_105295_();
    }

    public static boolean isAdventure(Player player) {
        return PlayerUtils.getGameType(player) == GameType.ADVENTURE;
    }

    public static GameType getGameType(Player player) {
        if (player instanceof ServerPlayer) {
            return ((ServerPlayer)player).f_8941_.m_9290_();
        }
        return PlayerUtils.getGameTypeClient(player);
    }

    public static double getReach(Player player) {
        double attrib = player.m_21051_((Attribute)ForgeMod.BLOCK_REACH.get()).m_22135_();
        return player.m_7500_() ? attrib : attrib - 0.5;
    }

    public static void addOrDrop(Player player, ItemStack stack) {
        if (!stack.m_41619_() && !player.m_36356_(stack)) {
            player.m_7197_(stack, true, false);
        }
    }

    public static void addOrDrop(Player player, Container container) {
        for (int i = 0; i < container.m_6643_(); ++i) {
            PlayerUtils.addOrDrop(player, container.m_8020_(i));
        }
    }
}

