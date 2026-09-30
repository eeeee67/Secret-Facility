/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.kinetics.base.KineticBlockEntity
 *  com.simibubi.create.content.kinetics.belt.behaviour.DirectBeltInputBehaviour
 *  com.simibubi.create.content.processing.sequenced.SequencedAssemblyRecipe
 *  com.simibubi.create.foundation.blockEntity.SmartBlockEntity
 *  com.simibubi.create.foundation.blockEntity.behaviour.BehaviourType
 *  com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour
 *  com.simibubi.create.foundation.utility.VecHelper
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.core.Vec3i
 *  net.minecraft.core.particles.ItemParticleOption
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.Container
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.common.util.LazyOptional
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.IItemHandlerModifiable
 *  net.minecraftforge.items.ItemHandlerHelper
 *  net.minecraftforge.items.ItemStackHandler
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 *  net.minecraftforge.items.wrapper.RecipeWrapper
 */
package com.mrh0.createaddition.blocks.rolling_mill;

import com.mrh0.createaddition.blocks.rolling_mill.RollingMillBlock;
import com.mrh0.createaddition.config.Config;
import com.mrh0.createaddition.index.CARecipes;
import com.mrh0.createaddition.recipe.rolling.RollingRecipe;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.belt.behaviour.DirectBeltInputBehaviour;
import com.simibubi.create.content.processing.sequenced.SequencedAssemblyRecipe;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BehaviourType;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.utility.VecHelper;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;
import net.minecraftforge.items.wrapper.RecipeWrapper;

public class RollingMillBlockEntity
extends KineticBlockEntity {
    public ItemStackHandler inputInv = new ItemStackHandler(1);
    public ItemStackHandler outputInv = new ItemStackHandler(9);
    public LazyOptional<IItemHandler> capability = LazyOptional.of(() -> new RollingMillInventoryHandler());
    public int timer;
    private RollingRecipe lastRecipe;

    public RollingMillBlockEntity(BlockEntityType<? extends RollingMillBlockEntity> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        super.addBehaviours(behaviours);
        behaviours.add((BlockEntityBehaviour)new DirectBeltInputBehaviour((SmartBlockEntity)this));
    }

    public void tick() {
        super.tick();
        if (this.getSpeed() == 0.0f) {
            return;
        }
        for (int i = 0; i < this.outputInv.getSlots(); ++i) {
            if (this.outputInv.getStackInSlot(i).m_41613_() != this.outputInv.getSlotLimit(i)) continue;
            return;
        }
        if (this.timer > 0) {
            this.timer -= this.getProcessingSpeed();
            if (this.f_58857_.f_46443_) {
                this.spawnParticles();
                return;
            }
            if (this.timer <= 0) {
                this.process();
            }
            return;
        }
        Direction ejectDirection = this.getEjectDirection();
        for (int slot = 0; slot < this.outputInv.getSlots(); ++slot) {
            ItemStack tryExport;
            ItemStack stack = this.outputInv.getStackInSlot(slot);
            if (stack.m_41619_() || (tryExport = ((DirectBeltInputBehaviour)this.getBehaviour(DirectBeltInputBehaviour.TYPE)).tryExportingToBeltFunnel(stack, ejectDirection, false)) == null || tryExport.m_41613_() == stack.m_41613_()) continue;
            this.outputInv.setStackInSlot(slot, tryExport);
            this.m_6596_();
            this.sendData();
        }
        Vec3i step = new Vec3i(ejectDirection.m_122429_(), ejectDirection.m_122430_(), ejectDirection.m_122431_());
        BlockPos nextPos = this.m_58899_().m_121955_(step);
        DirectBeltInputBehaviour behaviour = (DirectBeltInputBehaviour)BlockEntityBehaviour.get((BlockGetter)this.f_58857_, (BlockPos)nextPos, (BehaviourType)DirectBeltInputBehaviour.TYPE);
        if (behaviour != null) {
            boolean changed = false;
            if (this.f_58857_.f_46443_ && !this.isVirtual()) {
                return;
            }
            for (int slot = 0; slot < this.outputInv.getSlots(); ++slot) {
                ItemStack rest;
                ItemStack stack = this.outputInv.getStackInSlot(slot);
                if (stack.m_41619_() || (rest = behaviour.handleInsertion(stack, ejectDirection, false)).equals(stack, false)) continue;
                this.outputInv.setStackInSlot(slot, rest);
                changed = true;
            }
            if (changed) {
                this.m_6596_();
                this.sendData();
            }
        }
        if (this.inputInv.getStackInSlot(0).m_41619_()) {
            return;
        }
        RecipeWrapper inventoryIn = new RecipeWrapper((IItemHandlerModifiable)this.inputInv);
        if (this.lastRecipe == null || !this.lastRecipe.matches(inventoryIn, this.f_58857_)) {
            Optional<RollingRecipe> recipe = this.find(inventoryIn, this.f_58857_);
            if (recipe.isEmpty()) {
                this.timer = 100;
            } else {
                this.lastRecipe = recipe.get();
                this.timer = RollingMillBlockEntity.getProcessingDuration();
            }
            this.sendData();
            return;
        }
        this.timer = RollingMillBlockEntity.getProcessingDuration();
        this.sendData();
    }

    private Direction getEjectDirection() {
        RollingMillBlock block = (RollingMillBlock)this.m_58900_().m_60734_();
        float speed = this.getSpeed();
        block.getRotationAxis(this.m_58900_());
        boolean rotation = speed >= 0.0f;
        Direction ejectDirection = Direction.UP;
        switch (block.getRotationAxis(this.m_58900_())) {
            case X: {
                ejectDirection = rotation ? Direction.SOUTH : Direction.NORTH;
                break;
            }
            case Z: {
                ejectDirection = rotation ? Direction.WEST : Direction.EAST;
            }
        }
        return ejectDirection;
    }

    public void remove() {
        this.capability.invalidate();
        super.remove();
    }

    private void process() {
        Object recipe;
        List results;
        if (this.m_58904_() == null) {
            return;
        }
        RecipeWrapper inventoryIn = new RecipeWrapper((IItemHandlerModifiable)this.inputInv);
        Optional sequenced = SequencedAssemblyRecipe.getRecipe((Level)this.f_58857_, (ItemStack)inventoryIn.m_8020_(0), CARecipes.ROLLING_TYPE.get(), RollingRecipe.class);
        if (sequenced.isPresent() && !(results = (recipe = (RollingRecipe)((Object)sequenced.get())).rollResults()).isEmpty()) {
            ItemStack result = (ItemStack)results.get(0);
            ItemHandlerHelper.insertItemStacked((IItemHandler)this.outputInv, (ItemStack)result, (boolean)false);
            ItemStack stackInSlot = this.inputInv.getStackInSlot(0);
            stackInSlot.m_41774_(1);
            this.inputInv.setStackInSlot(0, stackInSlot);
            this.sendData();
            this.m_6596_();
            return;
        }
        if (this.lastRecipe == null || !this.lastRecipe.matches(inventoryIn, this.f_58857_)) {
            recipe = this.find(inventoryIn, this.f_58857_);
            if (((Optional)recipe).isEmpty()) {
                return;
            }
            this.lastRecipe = (RollingRecipe)((Object)((Optional)recipe).get());
        }
        ItemStack result = this.lastRecipe.assemble(inventoryIn, this.m_58904_().m_9598_()).m_41777_();
        ItemHandlerHelper.insertItemStacked((IItemHandler)this.outputInv, (ItemStack)result, (boolean)false);
        ItemStack stackInSlot = this.inputInv.getStackInSlot(0);
        stackInSlot.m_41774_(1);
        this.inputInv.setStackInSlot(0, stackInSlot);
        this.sendData();
        this.m_6596_();
    }

    public void spawnParticles() {
        ItemStack stackInSlot = this.inputInv.getStackInSlot(0);
        if (stackInSlot.m_41619_()) {
            return;
        }
        ItemParticleOption data = new ItemParticleOption(ParticleTypes.f_123752_, stackInSlot);
        float angle = this.f_58857_.f_46441_.m_188501_() * 360.0f;
        Vec3 offset = new Vec3(0.0, 0.0, 0.5);
        offset = VecHelper.rotate((Vec3)offset, (double)angle, (Direction.Axis)Direction.Axis.Y);
        Vec3 target = VecHelper.rotate((Vec3)offset, (double)(this.getSpeed() > 0.0f ? 25.0 : -25.0), (Direction.Axis)Direction.Axis.Y);
        Vec3 center = offset.m_82549_(VecHelper.getCenterOf((Vec3i)this.f_58858_));
        target = VecHelper.offsetRandomly((Vec3)target.m_82546_(offset), (RandomSource)this.f_58857_.f_46441_, (float)0.0078125f);
        this.f_58857_.m_7106_((ParticleOptions)data, center.f_82479_, center.f_82480_, center.f_82481_, target.f_82479_, target.f_82480_, target.f_82481_);
    }

    public void write(CompoundTag compound, boolean clientPacket) {
        compound.m_128405_("Timer", this.timer);
        compound.m_128365_("InputInventory", (Tag)this.inputInv.serializeNBT());
        compound.m_128365_("OutputInventory", (Tag)this.outputInv.serializeNBT());
        super.write(compound, clientPacket);
    }

    protected void read(CompoundTag compound, boolean clientPacket) {
        this.timer = compound.m_128451_("Timer");
        this.inputInv.deserializeNBT(compound.m_128469_("InputInventory"));
        this.outputInv.deserializeNBT(compound.m_128469_("OutputInventory"));
        super.read(compound, clientPacket);
    }

    public int getProcessingSpeed() {
        return Mth.m_14045_((int)((int)Math.abs(this.getSpeed() / 16.0f)), (int)1, (int)512);
    }

    public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
        if (this.isItemHandlerCap(cap)) {
            return this.capability.cast();
        }
        return super.getCapability(cap, side);
    }

    private boolean canProcess(ItemStack stack) {
        ItemStackHandler tester = new ItemStackHandler(1);
        tester.setStackInSlot(0, stack);
        RecipeWrapper inventoryIn = new RecipeWrapper((IItemHandlerModifiable)tester);
        Optional sequenced = SequencedAssemblyRecipe.getRecipe((Level)this.f_58857_, (ItemStack)stack, CARecipes.ROLLING_TYPE.get(), RollingRecipe.class);
        if (sequenced.isPresent()) {
            return true;
        }
        if (this.lastRecipe != null && this.lastRecipe.matches(inventoryIn, this.f_58857_)) {
            return true;
        }
        return this.find(inventoryIn, this.f_58857_).isPresent();
    }

    public Optional<RollingRecipe> find(RecipeWrapper inv, Level world) {
        Optional sequenced = SequencedAssemblyRecipe.getRecipe((Level)this.f_58857_, (ItemStack)inv.m_8020_(0), CARecipes.ROLLING_TYPE.get(), RollingRecipe.class);
        if (sequenced.isPresent()) {
            return sequenced;
        }
        return world.m_7465_().m_44015_(CARecipes.ROLLING_TYPE.get(), (Container)inv, world);
    }

    public static int getProcessingDuration() {
        return (Integer)Config.ROLLING_MILL_PROCESSING_DURATION.get();
    }

    public float calculateStressApplied() {
        float impact;
        this.lastStressApplied = impact = (float)((Integer)Config.ROLLING_MILL_STRESS.get()).intValue();
        return impact;
    }

    private class RollingMillInventoryHandler
    extends CombinedInvWrapper {
        public RollingMillInventoryHandler() {
            super(new IItemHandlerModifiable[]{RollingMillBlockEntity.this.inputInv, RollingMillBlockEntity.this.outputInv});
        }

        public boolean isItemValid(int slot, ItemStack stack) {
            if (RollingMillBlockEntity.this.outputInv == this.getHandlerFromIndex(this.getIndexForSlot(slot))) {
                return false;
            }
            return RollingMillBlockEntity.this.canProcess(stack) && super.isItemValid(slot, stack);
        }

        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            if (RollingMillBlockEntity.this.outputInv == this.getHandlerFromIndex(this.getIndexForSlot(slot))) {
                return stack;
            }
            if (!this.isItemValid(slot, stack)) {
                return stack;
            }
            return super.insertItem(slot, stack, simulate);
        }

        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            if (RollingMillBlockEntity.this.inputInv == this.getHandlerFromIndex(this.getIndexForSlot(slot))) {
                return ItemStack.f_41583_;
            }
            return super.extractItem(slot, amount, simulate);
        }
    }
}

