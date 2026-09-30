/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.SupportType
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraftforge.common.IPlantable
 *  net.minecraftforge.common.PlantType
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package snownee.kiwi.mixin.customization.forge;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SupportType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.PlantType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import snownee.kiwi.customization.CustomFeatureTags;

@Mixin(value={Block.class})
public abstract class BlockMixin {
    @Inject(method={"canSustainPlant"}, at={@At(value="HEAD")}, cancellable=true, remap=false)
    private void kiwi$canSustainPlant(BlockState state, BlockGetter world, BlockPos pos, Direction facing, IPlantable plantable, CallbackInfoReturnable<Boolean> cir) {
        PlantType type = plantable.getPlantType(world, pos.m_121945_(facing));
        if (type == PlantType.PLAINS && state.m_60659_(world, pos, Direction.UP, SupportType.CENTER) && state.m_204336_(CustomFeatureTags.SUSTAIN_PLANT)) {
            cir.setReturnValue((Object)true);
        }
    }
}

