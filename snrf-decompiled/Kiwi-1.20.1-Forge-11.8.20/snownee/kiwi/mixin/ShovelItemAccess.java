/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ShovelItem
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package snownee.kiwi.mixin;

import java.util.Map;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ShovelItem.class})
public interface ShovelItemAccess {
    @Accessor
    public static Map<Block, BlockState> getFLATTENABLES() {
        throw new IllegalStateException();
    }

    @Accessor
    @Mutable
    public static void setFLATTENABLES(Map<Block, BlockState> map) {
        throw new IllegalStateException();
    }
}

