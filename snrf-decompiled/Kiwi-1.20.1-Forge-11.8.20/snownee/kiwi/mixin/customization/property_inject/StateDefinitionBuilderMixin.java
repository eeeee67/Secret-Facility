/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition$Builder
 *  net.minecraft.world.level.block.state.StateHolder
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package snownee.kiwi.mixin.customization.property_inject;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.world.level.block.state.properties.Property;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import snownee.kiwi.customization.block.KBlockSettings;

@Mixin(value={StateDefinition.Builder.class})
public abstract class StateDefinitionBuilderMixin<O, S extends StateHolder<O, S>> {
    @Shadow
    public abstract StateDefinition.Builder<O, S> m_61104_(Property<?> ... var1);

    @Inject(method={"<init>"}, at={@At(value="RETURN")})
    private void kiwi$init(O pOwner, CallbackInfo ci) {
        if (!(pOwner instanceof Block)) {
            return;
        }
        Block block = (Block)pOwner;
        KBlockSettings settings = KBlockSettings.of(block);
        if (settings == null) {
            return;
        }
        settings.injectProperties(block, (StateDefinition.Builder<Block, BlockState>)((StateDefinition.Builder)this));
    }
}

