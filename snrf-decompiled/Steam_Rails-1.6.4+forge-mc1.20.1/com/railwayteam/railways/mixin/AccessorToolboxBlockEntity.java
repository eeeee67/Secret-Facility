/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.equipment.toolbox.ToolboxBlockEntity
 *  com.simibubi.create.content.equipment.toolbox.ToolboxInventory
 *  net.minecraft.world.entity.player.Player
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.railwayteam.railways.mixin;

import com.simibubi.create.content.equipment.toolbox.ToolboxBlockEntity;
import com.simibubi.create.content.equipment.toolbox.ToolboxInventory;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ToolboxBlockEntity.class}, remap=false)
public interface AccessorToolboxBlockEntity {
    @Accessor
    public ToolboxInventory getInventory();

    @Accessor
    public Map<Integer, WeakHashMap<Player, Integer>> getConnectedPlayers();
}

