/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraft.world.entity.player.Player
 *  net.minecraftforge.common.ForgeMod
 */
package com.railwayteam.railways.content.palettes.boiler.forge;

import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.ForgeMod;

public class BoilerBigOutlinesImpl {
    public static double getRange(Player player) {
        return player.m_21051_((Attribute)ForgeMod.BLOCK_REACH.get()).m_22135_();
    }
}

