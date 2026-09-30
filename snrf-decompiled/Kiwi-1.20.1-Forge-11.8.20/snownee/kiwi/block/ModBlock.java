/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.HitResult
 *  org.jetbrains.annotations.Nullable
 */
package snownee.kiwi.block;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;
import snownee.kiwi.block.IKiwiBlock;
import snownee.kiwi.block.entity.ModBlockEntity;

public class ModBlock
extends Block
implements IKiwiBlock {
    public ModBlock(BlockBehaviour.Properties builder) {
        super(builder);
    }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter world, BlockPos pos, Player player) {
        return ModBlock.pick(state, target, world, pos, player);
    }

    public static ItemStack pick(BlockState state, @Nullable HitResult target, BlockGetter world, BlockPos pos, @Nullable Player player) {
        ItemStack stack = state.m_60734_().m_7397_(world, pos, state);
        BlockEntity tile = world.m_7702_(pos);
        if (tile instanceof ModBlockEntity && !tile.m_6326_() && ((ModBlockEntity)tile).persistData) {
            CompoundTag data = tile.m_187480_();
            data.m_128473_("x");
            data.m_128473_("y");
            data.m_128473_("z");
            BlockItem.m_186338_((ItemStack)stack, (BlockEntityType)tile.m_58903_(), (CompoundTag)data);
        }
        return stack;
    }
}

