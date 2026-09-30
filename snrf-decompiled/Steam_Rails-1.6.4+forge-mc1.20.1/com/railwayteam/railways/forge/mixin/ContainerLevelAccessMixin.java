/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.inventory.ContainerLevelAccess
 *  org.spongepowered.asm.mixin.Mixin
 */
package com.railwayteam.railways.forge.mixin;

import net.minecraft.world.inventory.ContainerLevelAccess;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value={ContainerLevelAccess.class}, priority=2000)
public interface ContainerLevelAccessMixin {
}

