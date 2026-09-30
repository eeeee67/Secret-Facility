/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 */
package snownee.kiwi.customization.builder;

import com.mojang.serialization.Codec;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public interface BuilderRule {
    public static final Codec<BuilderRule> CODEC = Codec.unit(null);

    public Stream<Block> relatedBlocks();

    public boolean matches(Player var1, ItemStack var2, BlockState var3);

    public void apply(UseOnContext var1, List<BlockPos> var2);

    public List<BlockPos> searchPositions(UseOnContext var1);
}

