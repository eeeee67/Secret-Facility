/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Mirror
 *  net.minecraft.world.level.block.Rotation
 *  net.minecraft.world.level.block.state.BlockBehaviour
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.level.material.Fluids
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.Shapes
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package snownee.kiwi.mixin.customization;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import snownee.kiwi.customization.CustomizationHooks;
import snownee.kiwi.customization.block.KBlockSettings;

@Mixin(value={BlockBehaviour.class})
public class BlockBehaviourMixin {
    @Shadow
    public BlockBehaviour.Properties f_60439_;

    @Inject(method={"getShadeBrightness"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$getShadeBrightness(BlockState state, BlockGetter world, BlockPos pos, CallbackInfoReturnable<Float> cir) {
        KBlockSettings settings = KBlockSettings.of(this);
        if (settings != null && settings.glassType != null) {
            cir.setReturnValue((Object)Float.valueOf(settings.glassType.shadeBrightness()));
        }
    }

    @Inject(method={"skipRendering"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$skipRendering(BlockState pState, BlockState pAdjacentState, Direction pDirection, CallbackInfoReturnable<Boolean> cir) {
        KBlockSettings settings = KBlockSettings.of(this);
        if (settings != null && settings.glassType != null && CustomizationHooks.skipGlassRendering(pState, pAdjacentState, pDirection)) {
            cir.setReturnValue((Object)true);
        }
    }

    @Inject(method={"getVisualShape"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$getVisualShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext, CallbackInfoReturnable<VoxelShape> cir) {
        KBlockSettings settings = KBlockSettings.of(this);
        if (settings != null && settings.glassType != null) {
            cir.setReturnValue((Object)Shapes.m_83040_());
        }
    }

    @Inject(method={"getFluidState"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$getFluidState(BlockState pState, CallbackInfoReturnable<FluidState> cir) {
        KBlockSettings settings = KBlockSettings.of(this);
        if (settings != null && pState.m_61138_((Property)BlockStateProperties.f_61362_)) {
            cir.setReturnValue((Object)((Boolean)pState.m_61143_((Property)BlockStateProperties.f_61362_) != false ? Fluids.f_76193_.m_76068_(false) : Fluids.f_76191_.m_76145_()));
        }
    }

    @Inject(method={"rotate"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$rotate(BlockState pState, Rotation pRotation, CallbackInfoReturnable<BlockState> cir) {
        KBlockSettings settings = KBlockSettings.of(this);
        if (settings != null) {
            cir.setReturnValue((Object)settings.rotate(pState, pRotation));
        }
    }

    @Inject(method={"mirror"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$mirror(BlockState pState, Mirror pMirror, CallbackInfoReturnable<BlockState> cir) {
        KBlockSettings settings = KBlockSettings.of(this);
        if (settings != null) {
            cir.setReturnValue((Object)settings.mirror(pState, pMirror));
        }
    }

    @Inject(method={"useShapeForLightOcclusion"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$useShapeForLightOcclusion(BlockState pState, CallbackInfoReturnable<Boolean> cir) {
        KBlockSettings settings = KBlockSettings.of(this);
        if (settings != null) {
            cir.setReturnValue((Object)settings.useShapeForLightOcclusion(pState));
        }
    }

    @Inject(method={"hasAnalogOutputSignal"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$hasAnalogOutputSignal(BlockState pState, CallbackInfoReturnable<Boolean> cir) {
        KBlockSettings settings = KBlockSettings.of(this);
        if (settings != null && settings.analogOutputSignal != null) {
            cir.setReturnValue((Object)true);
        }
    }

    @Inject(method={"getAnalogOutputSignal"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$getAnalogOutputSignal(BlockState pState, Level pLevel, BlockPos pPos, CallbackInfoReturnable<Integer> cir) {
        KBlockSettings settings = KBlockSettings.of(this);
        if (settings != null && settings.analogOutputSignal != null) {
            cir.setReturnValue((Object)settings.analogOutputSignal.applyAsInt(pState));
        }
    }
}

