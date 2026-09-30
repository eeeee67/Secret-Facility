/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.MountedFluidStorage
 *  com.simibubi.create.foundation.fluid.SmartFluidTank
 *  com.simibubi.create.foundation.utility.animation.LerpedFloat
 *  com.simibubi.create.foundation.utility.animation.LerpedFloat$Chaser
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraftforge.fluids.FluidStack
 *  net.minecraftforge.fluids.IFluidTank
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.forge.mixin;

import com.railwayteam.railways.content.fuel.tank.FuelTankBlockEntity;
import com.simibubi.create.content.contraptions.MountedFluidStorage;
import com.simibubi.create.foundation.fluid.SmartFluidTank;
import com.simibubi.create.foundation.utility.animation.LerpedFloat;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={MountedFluidStorage.class}, remap=false)
public abstract class MountedFluidStorageMixin {
    @Shadow
    private BlockEntity blockEntity;
    @Shadow
    SmartFluidTank tank;

    @Shadow
    protected abstract void onFluidStackChanged(FluidStack var1);

    @Inject(method={"createMountedTank"}, at={@At(value="HEAD")}, cancellable=true)
    private void createMountedTank(BlockEntity be, CallbackInfoReturnable<SmartFluidTank> cir) {
        if (be instanceof FuelTankBlockEntity) {
            cir.setReturnValue((Object)new SmartFluidTank(((FuelTankBlockEntity)be).getTotalTankSize() * FuelTankBlockEntity.getCapacityMultiplier(), this::onFluidStackChanged));
        }
    }

    @Inject(method={"tick"}, at={@At(value="CONSTANT", args={"classValue=com/simibubi/create/content/fluids/tank/FluidTankBlockEntity"}, ordinal=0)})
    public void tick(Entity entity, BlockPos pos, boolean isRemote, CallbackInfo ci) {
        BlockEntity blockEntity = this.blockEntity;
        if (blockEntity instanceof FuelTankBlockEntity) {
            FuelTankBlockEntity be = (FuelTankBlockEntity)blockEntity;
            be.getFluidLevel().tickChaser();
        }
    }

    @Inject(method={"updateFluid"}, at={@At(value="INVOKE", target="Lcom/simibubi/create/foundation/fluid/SmartFluidTank;setFluid(Lnet/minecraftforge/fluids/FluidStack;)V", ordinal=0, shift=At.Shift.AFTER)}, cancellable=true)
    public void updateFluid(FluidStack fluid, CallbackInfo ci) {
        BlockEntity blockEntity = this.blockEntity;
        if (blockEntity instanceof FuelTankBlockEntity) {
            FuelTankBlockEntity tankBE = (FuelTankBlockEntity)blockEntity;
            float fillState = (float)this.tank.getFluidAmount() / (float)this.tank.getCapacity();
            if (tankBE.getFluidLevel() == null) {
                tankBE.setFluidLevel(LerpedFloat.linear().startWithValue((double)fillState));
            }
            tankBE.getFluidLevel().chase((double)fillState, 0.5, LerpedFloat.Chaser.EXP);
            IFluidTank tankInventory = tankBE.getTankInventory();
            if (tankInventory instanceof SmartFluidTank) {
                SmartFluidTank smartFT = (SmartFluidTank)tankInventory;
                smartFT.setFluid(fluid);
            }
            ci.cancel();
        }
    }
}

