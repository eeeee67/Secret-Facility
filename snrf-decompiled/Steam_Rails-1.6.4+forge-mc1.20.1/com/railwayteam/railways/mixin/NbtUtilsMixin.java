/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.HolderGetter
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.nbt.Tag
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.railwayteam.railways.base.datafixers.CompatCherryTrackFix;
import net.minecraft.core.HolderGetter;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={NbtUtils.class})
public class NbtUtilsMixin {
    @Inject(method={"readBlockState"}, at={@At(value="HEAD")})
    private static void railways$upgradeBlocks(HolderGetter<Block> blockGetter, CompoundTag tag, CallbackInfoReturnable<BlockState> cir) {
        if (tag.m_128425_("Name", 8)) {
            if (tag.m_128461_("Name").equals("railways:mono_bogey_upside_down")) {
                tag.m_128359_("Name", "railways:mono_bogey");
                CompoundTag properties = tag.m_128469_("Properties");
                properties.m_128359_("upside_down", "true");
                tag.m_128365_("Properties", (Tag)properties);
            }
            if (CompatCherryTrackFix.standardCherryOld.contains((Object)tag.m_128461_("Name"))) {
                NbtUtilsMixin.railways$fixCherryTrackData(tag, "railways:track_cherry");
            } else if (CompatCherryTrackFix.wideCherryOld.contains((Object)tag.m_128461_("Name"))) {
                NbtUtilsMixin.railways$fixCherryTrackData(tag, "railways:track_cherry_wide");
            } else if (CompatCherryTrackFix.narrowCherryOld.contains((Object)tag.m_128461_("Name"))) {
                NbtUtilsMixin.railways$fixCherryTrackData(tag, "railways:track_cherry_narrow");
            }
        }
    }

    @Unique
    private static void railways$fixCherryTrackData(CompoundTag tag, String name) {
        tag.m_128359_("Name", name);
        CompoundTag properties = tag.m_128469_("Properties");
        tag.m_128365_("Properties", (Tag)properties);
    }
}

