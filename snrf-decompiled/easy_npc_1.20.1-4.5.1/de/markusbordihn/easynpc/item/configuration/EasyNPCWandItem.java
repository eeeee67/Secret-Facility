/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.item.configuration;

import de.markusbordihn.easynpc.data.configuration.ConfigurationType;
import de.markusbordihn.easynpc.entity.EasyNPCBaseEntity;
import de.markusbordihn.easynpc.menu.MenuManager;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EasyNPCWandItem
extends Item {
    public static final String ID = "easy_npc_wand";
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");
    private static final int GLOWING_DURATION = 80;

    public EasyNPCWandItem(Item.Properties properties) {
        super(properties);
    }

    public void m_6883_(ItemStack itemStack, Level level, Entity entity, int slot, boolean selected) {
        if (selected && entity instanceof Player) {
            Player player = (Player)entity;
            for (EasyNPCBaseEntity easyNPCEntity : level.m_6443_(EasyNPCBaseEntity.class, player.m_20191_().m_82400_(0.5), Entity::m_6084_)) {
                if (easyNPCEntity.m_21023_(MobEffects.f_19619_)) {
                    MobEffectInstance mobEffect = easyNPCEntity.m_21124_(MobEffects.f_19619_);
                    if (mobEffect == null || mobEffect.m_19557_() >= 5) continue;
                    easyNPCEntity.m_7292_(new MobEffectInstance(MobEffects.f_19619_, 80, 1, false, false));
                    continue;
                }
                easyNPCEntity.m_7292_(new MobEffectInstance(MobEffects.f_19619_, 80, 1, false, false));
            }
        }
    }

    public InteractionResult m_6225_(UseOnContext userContext) {
        Level level = userContext.m_43725_();
        Player player = userContext.m_43723_();
        if (player instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer)player;
            BlockPos blockPos = userContext.m_8083_();
            AABB aabbAbove = new AABB((double)blockPos.m_123341_() - 0.25, (double)blockPos.m_123342_() - 2.0, (double)blockPos.m_123343_() - 0.25, (double)blockPos.m_123341_() + 0.25, (double)blockPos.m_123342_() + 2.0, (double)blockPos.m_123343_() + 0.25);
            for (EasyNPCBaseEntity easyNPCEntity : level.m_6443_(EasyNPCBaseEntity.class, aabbAbove.m_82400_(0.5), Entity::m_6084_)) {
                if (easyNPCEntity == null) continue;
                MenuManager.getMenuHandler().openConfigurationMenu(ConfigurationType.MAIN, serverPlayer, easyNPCEntity);
                return InteractionResult.SUCCESS;
            }
            AABB aabbAround = new AABB((double)blockPos.m_123341_() - 0.5, (double)blockPos.m_123342_() - 0.5, (double)blockPos.m_123343_() - 0.5, (double)blockPos.m_123341_() + 1.0, (double)blockPos.m_123342_() + 1.0, (double)blockPos.m_123343_() + 1.0);
            for (EasyNPCBaseEntity easyNPCEntity : level.m_6443_(EasyNPCBaseEntity.class, aabbAround.m_82400_(0.5), Entity::m_6084_)) {
                if (easyNPCEntity == null) continue;
                MenuManager.getMenuHandler().openConfigurationMenu(ConfigurationType.MAIN, serverPlayer, easyNPCEntity);
                return InteractionResult.SUCCESS;
            }
            for (EasyNPCBaseEntity easyNPCEntity : level.m_6443_(EasyNPCBaseEntity.class, aabbAround.m_82400_(2.5), Entity::m_6084_)) {
                if (easyNPCEntity == null) continue;
                MenuManager.getMenuHandler().openConfigurationMenu(ConfigurationType.MAIN, serverPlayer, easyNPCEntity);
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }

    public boolean m_5812_(ItemStack itemStack) {
        return true;
    }

    public void m_7373_(ItemStack itemStack, Level level, List<Component> tooltipList, TooltipFlag tooltipFlag) {
        tooltipList.add((Component)Component.m_237115_((String)"text.easy_npc.item.easy_npc_wand"));
    }
}

