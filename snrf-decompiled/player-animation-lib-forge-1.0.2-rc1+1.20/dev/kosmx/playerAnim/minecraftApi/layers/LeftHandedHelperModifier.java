/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.HumanoidArm
 *  net.minecraft.world.entity.player.Player
 */
package dev.kosmx.playerAnim.minecraftApi.layers;

import dev.kosmx.playerAnim.api.layered.modifier.MirrorModifier;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;

public class LeftHandedHelperModifier
extends MirrorModifier {
    private final Player player;

    public LeftHandedHelperModifier(Player player) {
        this.player = player;
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.player.m_5737_() == HumanoidArm.LEFT;
    }
}

