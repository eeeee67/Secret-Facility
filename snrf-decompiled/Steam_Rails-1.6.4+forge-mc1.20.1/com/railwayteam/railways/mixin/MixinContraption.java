/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.simibubi.create.content.contraptions.Contraption
 *  com.simibubi.create.content.contraptions.MountedStorageManager
 *  com.simibubi.create.foundation.blockEntity.SmartBlockEntity
 *  com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour
 *  com.simibubi.create.foundation.fluid.CombinedTankWrapper
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.nbt.Tag
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.railwayteam.railways.mixin_interfaces.IContraptionFuel;
import com.railwayteam.railways.mixin_interfaces.IFuelInventory;
import com.railwayteam.railways.mixin_interfaces.IPreAssembleCallback;
import com.railwayteam.railways.util.AbstractionUtils;
import com.simibubi.create.content.contraptions.Contraption;
import com.simibubi.create.content.contraptions.MountedStorageManager;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.fluid.CombinedTankWrapper;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Contraption.class})
public abstract class MixinContraption
implements IContraptionFuel {
    @Shadow
    protected MountedStorageManager storage;

    @Shadow
    protected abstract BlockPos toLocalPos(BlockPos var1);

    @Inject(method={"getBlockEntityNBT"}, at={@At(value="RETURN")})
    private void getBlockEntityNBT(Level world, BlockPos pos, CallbackInfoReturnable<CompoundTag> cir) {
        BlockEntity blockEntity = world.m_7702_(pos);
        if (blockEntity == null) {
            return;
        }
        CompoundTag nbt = (CompoundTag)cir.getReturnValue();
        if (nbt == null) {
            return;
        }
        if (AbstractionUtils.isInstanceOfFuelTankBlockEntity(blockEntity) && nbt.m_128441_("Controller")) {
            nbt.m_128365_("Controller", (Tag)NbtUtils.m_129224_((BlockPos)this.toLocalPos(NbtUtils.m_129239_((CompoundTag)nbt.m_128469_("Controller")))));
        }
    }

    @Inject(method={"removeBlocksFromWorld"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/Level;removeBlockEntity(Lnet/minecraft/core/BlockPos;)V")})
    private void applyPreTransformCallback(Level world, BlockPos offset, CallbackInfo ci, @Local(name={"add"}) BlockPos add) {
        BlockEntity be = world.m_7702_(add);
        if (be instanceof IPreAssembleCallback) {
            IPreAssembleCallback preTransformCallback = (IPreAssembleCallback)be;
            preTransformCallback.railways$preAssemble();
        }
        if (be instanceof SmartBlockEntity) {
            SmartBlockEntity smartBE = (SmartBlockEntity)be;
            for (BlockEntityBehaviour behaviour : smartBE.getAllBehaviours()) {
                if (!(behaviour instanceof IPreAssembleCallback)) continue;
                IPreAssembleCallback preTransformCallback = (IPreAssembleCallback)behaviour;
                preTransformCallback.railways$preAssemble();
            }
        }
    }

    @Override
    public CombinedTankWrapper railways$getSharedFuelTanks() {
        return ((IFuelInventory)this.storage).railways$getFuelFluids();
    }
}

