/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.simibubi.create.content.trains.bogey.AbstractBogeyBlock
 *  com.simibubi.create.content.trains.bogey.AbstractBogeyBlockEntity
 *  com.simibubi.create.content.trains.bogey.BogeySizes$BogeySize
 *  com.simibubi.create.content.trains.bogey.BogeyStyle
 *  com.simibubi.create.content.trains.track.ITrackBlock
 *  com.simibubi.create.content.trains.track.TrackMaterial$TrackType
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 *  org.spongepowered.asm.mixin.injection.callback.LocalCapture
 */
package com.railwayteam.railways.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.railwayteam.railways.registry.CRBogeyStyles;
import com.simibubi.create.content.trains.bogey.AbstractBogeyBlock;
import com.simibubi.create.content.trains.bogey.AbstractBogeyBlockEntity;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.bogey.BogeyStyle;
import com.simibubi.create.content.trains.track.ITrackBlock;
import com.simibubi.create.content.trains.track.TrackMaterial;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value={AbstractBogeyBlock.class}, remap=false)
public abstract class MixinAbstractBogeyBlock {
    @Unique
    private final ThreadLocal<TrackMaterial.TrackType> railways$trackType = new ThreadLocal();

    @Shadow
    protected abstract BlockState copyProperties(BlockState var1, BlockState var2);

    @Shadow
    public abstract BlockState getStateOfSize(AbstractBogeyBlockEntity var1, BogeySizes.BogeySize var2);

    @Inject(method={"use"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/entity/player/Player;displayClientMessage(Lnet/minecraft/network/chat/Component;Z)V", remap=true, ordinal=0)}, locals=LocalCapture.CAPTURE_FAILSOFT, cancellable=true, remap=true)
    private void placeCorrectedBlock(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir, ItemStack stack, BlockEntity be, AbstractBogeyBlockEntity sbbe, BogeyStyle currentStyle, BogeySizes.BogeySize size, BogeyStyle style) {
        if (state.m_60734_() != style.getBlockOfSize(size)) {
            CompoundTag oldData = sbbe.getBogeyData();
            level.m_7731_(pos, this.copyProperties(state, this.getStateOfSize(sbbe, size)), 3);
            BlockEntity newBlockEntity = level.m_7702_(pos);
            if (!(newBlockEntity instanceof AbstractBogeyBlockEntity)) {
                cir.setReturnValue((Object)InteractionResult.FAIL);
                return;
            }
            AbstractBogeyBlockEntity newBlockEntity1 = (AbstractBogeyBlockEntity)newBlockEntity;
            newBlockEntity1.setBogeyData(oldData);
        }
    }

    @Inject(method={"getNextStyle(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Lcom/simibubi/create/content/trains/bogey/BogeyStyle;"}, at={@At(value="HEAD")}, remap=true)
    private void storeSupportType(Level level, BlockPos pos, CallbackInfoReturnable<BogeyStyle> cir) {
        AbstractBogeyBlock $this = (AbstractBogeyBlock)this;
        BlockPos trackPos = $this.isUpsideDown(level.m_8055_(pos)) ? pos.m_7494_() : pos.m_7495_();
        Block block = level.m_8055_(trackPos).m_60734_();
        if (block instanceof ITrackBlock) {
            ITrackBlock trackBlock = (ITrackBlock)block;
            this.railways$trackType.set(trackBlock.getMaterial().trackType);
        } else {
            this.railways$trackType.remove();
        }
    }

    @Inject(method={"getNextStyle(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Lcom/simibubi/create/content/trains/bogey/BogeyStyle;"}, at={@At(value="RETURN")}, remap=true)
    private void clearSupportType(Level level, BlockPos pos, CallbackInfoReturnable<BogeyStyle> cir) {
        this.railways$trackType.remove();
    }

    @Inject(method={"use"}, at={@At(value="INVOKE", target="Lcom/simibubi/create/content/trains/bogey/AbstractBogeyBlock;getNextStyle(Lcom/simibubi/create/content/trains/bogey/BogeyStyle;)Lcom/simibubi/create/content/trains/bogey/BogeyStyle;")}, remap=true)
    private void storeSupportTypeUse(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
        AbstractBogeyBlock $this = (AbstractBogeyBlock)this;
        BlockPos trackPos = $this.isUpsideDown(state) ? pos.m_7494_() : pos.m_7495_();
        Block block = level.m_8055_(trackPos).m_60734_();
        if (block instanceof ITrackBlock) {
            ITrackBlock trackBlock = (ITrackBlock)block;
            this.railways$trackType.set(trackBlock.getMaterial().trackType);
        } else {
            this.railways$trackType.remove();
        }
    }

    @Inject(method={"use"}, at={@At(value="RETURN")}, remap=true)
    private void clearSupportTypeUse(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
        this.railways$trackType.remove();
    }

    @WrapOperation(method={"getNextStyle(Lcom/simibubi/create/content/trains/bogey/BogeyStyle;)Lcom/simibubi/create/content/trains/bogey/BogeyStyle;"}, at={@At(value="INVOKE", target="Ljava/util/Map;values()Ljava/util/Collection;")})
    private Collection<BogeyStyle> filterStyles(Map<ResourceLocation, BogeyStyle> instance, Operation<Collection<BogeyStyle>> original) {
        TrackMaterial.TrackType trackType = this.railways$trackType.get();
        if (trackType == null) {
            return (Collection)original.call(new Object[]{instance});
        }
        return ((Collection)original.call(new Object[]{instance})).stream().filter(style -> CRBogeyStyles.styleFitsTrack(style, trackType)).toList();
    }

    @WrapOperation(method={"getNextStyle(Lcom/simibubi/create/content/trains/bogey/BogeyStyle;)Lcom/simibubi/create/content/trains/bogey/BogeyStyle;"}, at={@At(value="INVOKE", target="Lcom/simibubi/create/foundation/utility/Iterate;cycleValue(Ljava/util/List;Ljava/lang/Object;)Ljava/lang/Object;")})
    private Object wrapCycleWithFallback(List<Object> list, Object style, Operation<Object> original) {
        try {
            return original.call(new Object[]{list, style});
        }
        catch (IllegalArgumentException e) {
            return list.get(0);
        }
    }
}

