/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.Contraption
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.nbt.Tag
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package com.mrh0.createaddition.mixin;

import com.mrh0.createaddition.blocks.modular_accumulator.ModularAccumulatorBlockEntity;
import com.simibubi.create.content.contraptions.Contraption;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={Contraption.class}, remap=false)
public abstract class ContraptionMixin {
    @Shadow
    private BlockPos anchor;

    @Inject(method={"getBlockEntityNBT"}, at={@At(value="TAIL")}, locals=LocalCapture.CAPTURE_FAILSOFT)
    protected void getTileEntityNBT(Level world, BlockPos pos, CallbackInfoReturnable<CompoundTag> info, BlockEntity tileentity, CompoundTag nbt) {
        if (tileentity instanceof ModularAccumulatorBlockEntity && nbt.m_128441_("Controller")) {
            nbt.m_128365_("Controller", (Tag)NbtUtils.m_129224_((BlockPos)NbtUtils.m_129239_((CompoundTag)nbt.m_128469_("Controller")).m_121996_((Vec3i)this.anchor)));
        }
    }
}

