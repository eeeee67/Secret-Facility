/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 */
package de.markusbordihn.easynpc.item.configuration;

import de.markusbordihn.easynpc.entity.EasyNPCBaseEntity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class MoveEasyNPCItem
extends Item {
    public static final String ID = "move_easy_npc";
    private final Map<Player, LivingEntity> targetedLivingEntityMap = new HashMap<Player, LivingEntity>();

    public MoveEasyNPCItem(Item.Properties properties) {
        super(properties);
    }

    public InteractionResult m_6880_(ItemStack itemStack, Player player, LivingEntity livingEntity, InteractionHand hand) {
        if (!player.m_9236_().f_46443_ && livingEntity instanceof EasyNPCBaseEntity) {
            ServerPlayer serverPlayer;
            EasyNPCBaseEntity easyNPCBaseEntity = (EasyNPCBaseEntity)livingEntity;
            if (player instanceof ServerPlayer && ((serverPlayer = (ServerPlayer)player).m_7500_() || easyNPCBaseEntity.isOwner(serverPlayer))) {
                this.targetedLivingEntityMap.put(player, (LivingEntity)easyNPCBaseEntity);
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }

    public boolean m_6777_(BlockState blockState, Level level, BlockPos blockPos, Player player) {
        if (!player.m_9236_().f_46443_ && this.targetedLivingEntityMap.containsKey(player)) {
            LivingEntity targetedLivingEntity = this.targetedLivingEntityMap.get(player);
            targetedLivingEntity.m_6027_((double)blockPos.m_123341_() + 0.5, (double)blockPos.m_7494_().m_123342_(), (double)blockPos.m_123343_() + 0.5);
        }
        return false;
    }

    public void m_7373_(ItemStack itemStack, Level level, List<Component> tooltipList, TooltipFlag tooltipFlag) {
        tooltipList.add((Component)Component.m_237115_((String)"text.easy_npc.item.move_easy_npc"));
    }
}

