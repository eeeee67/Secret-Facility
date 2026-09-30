/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  net.minecraft.util.ExtraCodecs
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition$Builder
 *  net.minecraft.world.level.block.state.properties.IntegerProperty
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.jetbrains.annotations.Nullable
 */
package snownee.kiwi.customization.block.component;

import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.Nullable;
import snownee.kiwi.customization.block.KBlockSettings;
import snownee.kiwi.customization.block.KBlockUtils;
import snownee.kiwi.customization.block.component.KBlockComponent;
import snownee.kiwi.customization.block.component.LayeredComponent;
import snownee.kiwi.customization.block.loader.KBlockComponents;

public record StackableComponent(IntegerProperty property) implements KBlockComponent,
LayeredComponent
{
    public static final Codec<StackableComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)ExtraCodecs.m_269197_((int)0, (int)1).optionalFieldOf("min", (Object)1).forGetter(StackableComponent::minValue), (App)ExtraCodecs.f_144629_.fieldOf("max").forGetter(StackableComponent::maxValue)).apply((Applicative)instance, StackableComponent::create));

    public static StackableComponent create(int max) {
        return StackableComponent.create(1, max);
    }

    public static StackableComponent create(int min, int max) {
        return new StackableComponent(KBlockUtils.internProperty(IntegerProperty.m_61631_((String)"c", (int)min, (int)max)));
    }

    @Override
    public KBlockComponent.Type<?> type() {
        return KBlockComponents.STACKABLE.getOrCreate();
    }

    @Override
    public void injectProperties(Block block, StateDefinition.Builder<Block, BlockState> builder) {
        builder.m_61104_(new Property[]{this.property});
    }

    @Override
    public BlockState registerDefaultState(BlockState state) {
        return (BlockState)state.m_61124_((Property)this.property, (Comparable)Integer.valueOf(this.getDefaultLayer()));
    }

    public int minValue() {
        return this.property.f_223000_;
    }

    public int maxValue() {
        return this.property.f_223001_;
    }

    @Override
    public boolean hasAnalogOutputSignal() {
        return true;
    }

    @Override
    public int getAnalogOutputSignal(BlockState state) {
        return Math.min((Integer)state.m_61143_((Property)this.property) - this.minValue() + 1, 15);
    }

    @Override
    public BlockState getStateForPlacement(KBlockSettings settings, BlockState state, BlockPlaceContext context) {
        BlockState blockState = context.m_43725_().m_8055_(context.m_8083_());
        if (blockState.m_60713_(state.m_60734_())) {
            return (BlockState)blockState.m_61124_((Property)this.property, (Comparable)Integer.valueOf(Math.min(this.maxValue(), (Integer)blockState.m_61143_((Property)this.property) + 1)));
        }
        return state;
    }

    @Override
    @Nullable
    public Boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        if (!context.m_7078_() && context.m_43722_().m_150930_(state.m_60734_().m_5456_()) && (Integer)state.m_61143_((Property)this.property) < this.maxValue()) {
            return Boolean.TRUE;
        }
        return null;
    }

    @Override
    public IntegerProperty getLayerProperty() {
        return this.property;
    }

    @Override
    public int getDefaultLayer() {
        return this.minValue();
    }
}

