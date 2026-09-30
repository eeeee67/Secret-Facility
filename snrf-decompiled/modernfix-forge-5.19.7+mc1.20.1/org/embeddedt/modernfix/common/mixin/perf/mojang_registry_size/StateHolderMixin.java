/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ArrayTable
 *  com.google.common.collect.HashBasedTable
 *  com.google.common.collect.ImmutableTable
 *  com.google.common.collect.Table
 *  net.minecraft.world.level.block.state.StateHolder
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.embeddedt.modernfix.common.mixin.perf.mojang_registry_size;

import com.google.common.collect.ArrayTable;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.Table;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.world.level.block.state.properties.Property;
import org.embeddedt.modernfix.annotation.RequiresMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={StateHolder.class})
@RequiresMod(value="!ferritecore")
public class StateHolderMixin {
    @Shadow
    private Table<Property<?>, Comparable<?>, ?> f_61114_;

    @Inject(method={"populateNeighbours"}, at={@At(value="RETURN")}, require=0)
    private void replaceEmptyTable(CallbackInfo ci) {
        if ((this.f_61114_ instanceof ArrayTable || this.f_61114_ instanceof HashBasedTable) && this.f_61114_.isEmpty()) {
            this.f_61114_ = ImmutableTable.of();
        }
    }
}

