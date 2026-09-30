/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.types.Type
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.entity.BlockEntityType$BlockEntitySupplier
 *  net.minecraft.world.level.block.state.BlockState
 */
package snownee.kiwi.block.entity;

import com.mojang.datafixers.types.Type;
import java.util.Set;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class TagBasedBlockEntityType<T extends BlockEntity>
extends BlockEntityType<T> {
    private final TagKey<Block> tag;

    public TagBasedBlockEntityType(BlockEntityType.BlockEntitySupplier<? extends T> factory, TagKey<Block> tag, Type<?> datafixer) {
        super(factory, Set.of(), datafixer);
        this.tag = tag;
    }

    public boolean m_155262_(BlockState state) {
        return state.m_204336_(this.tag);
    }
}

