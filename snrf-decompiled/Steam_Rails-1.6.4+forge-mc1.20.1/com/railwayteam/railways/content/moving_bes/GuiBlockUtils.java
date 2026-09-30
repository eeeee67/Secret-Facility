/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.ContainerLevelAccess
 *  net.minecraft.world.level.Level
 *  org.jetbrains.annotations.Nullable
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.content.moving_bes;

import com.railwayteam.railways.content.moving_bes.GuiBlockContraptionWorld;
import com.railwayteam.railways.content.moving_bes.GuiBlockLevelAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class GuiBlockUtils {
    public static void checkAccess(ContainerLevelAccess containerLevelAccess, Player player, CallbackInfoReturnable<Boolean> cir) {
        if (containerLevelAccess instanceof GuiBlockLevelAccess) {
            cir.setReturnValue((Object)((Boolean)containerLevelAccess.m_39299_((level, pos) -> player.m_20275_((double)pos.m_123341_() + 0.5, (double)pos.m_123342_() + 0.5, (double)pos.m_123343_() + 0.5) <= 64.0, (Object)true)));
        }
    }

    @Nullable
    public static GuiBlockLevelAccess createNewGuiContraptionWorld(Level level) {
        if (level instanceof GuiBlockContraptionWorld) {
            GuiBlockContraptionWorld guiBlockContraptionWorld = (GuiBlockContraptionWorld)level;
            return new GuiBlockLevelAccess(guiBlockContraptionWorld.getLevel(), guiBlockContraptionWorld.contraption.entity, guiBlockContraptionWorld.blockPos);
        }
        return null;
    }
}

