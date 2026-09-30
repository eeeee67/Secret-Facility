/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 */
package snownee.kiwi.customization.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import snownee.kiwi.customization.block.CheckedWaterloggedBlock;
import snownee.kiwi.customization.block.KBlockUtils;

public class BasicBlock
extends Block
implements CheckedWaterloggedBlock,
KBlockUtils {
    public BasicBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }
}

