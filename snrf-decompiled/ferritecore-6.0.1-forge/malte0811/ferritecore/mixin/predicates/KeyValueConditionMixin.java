/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  net.minecraft.client.renderer.block.model.multipart.KeyValueCondition
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 */
package malte0811.ferritecore.mixin.predicates;

import com.google.common.base.Splitter;
import java.util.function.Predicate;
import malte0811.ferritecore.impl.KeyValueConditionImpl;
import net.minecraft.client.renderer.block.model.multipart.KeyValueCondition;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={KeyValueCondition.class}, priority=2000)
public class KeyValueConditionMixin {
    @Shadow
    @Final
    private String f_111935_;
    @Shadow
    @Final
    private String f_111936_;
    @Shadow
    @Final
    private static Splitter f_111934_;

    @Overwrite
    public Predicate<BlockState> m_7289_(StateDefinition<Block, BlockState> stateContainer) {
        return KeyValueConditionImpl.getPredicate(stateContainer, this.f_111935_, this.f_111936_, f_111934_);
    }
}

