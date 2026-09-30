/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Rarity
 *  net.minecraft.world.level.Level
 */
package com.mrh0.createaddition.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;

public class ElectrumAmulet
extends Item {
    public ElectrumAmulet(Item.Properties props) {
        super(props.m_41487_(1));
    }

    public Rarity m_41460_(ItemStack pStack) {
        return Rarity.UNCOMMON;
    }

    public void m_6883_(ItemStack stack, Level level, Entity entity, int pSlotId, boolean pIsSelected) {
        if (!(entity instanceof Player)) {
            return;
        }
        Player player = (Player)entity;
        if (player.m_21223_() <= 8.0f) {
            player.m_7292_(new MobEffectInstance(MobEffects.f_19621_, 3, 0, true, true, true));
            player.m_7292_(new MobEffectInstance(MobEffects.f_19617_, 3, 0, true, true, true));
        }
    }
}

