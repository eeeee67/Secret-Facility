/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.content.schematics.requirement.ISpecialBlockItemRequirement
 *  com.simibubi.create.content.trains.bogey.AbstractBogeyBlock
 *  com.simibubi.create.content.trains.bogey.BogeySizes
 *  com.simibubi.create.content.trains.bogey.BogeyStyle
 *  com.simibubi.create.content.trains.track.TrackMaterial$TrackType
 *  com.simibubi.create.foundation.block.IBE
 *  com.simibubi.create.foundation.block.ProperWaterloggedBlock
 *  javax.annotation.ParametersAreNonnullByDefault
 *  net.minecraft.MethodsReturnNonnullByDefault
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition$Builder
 *  net.minecraft.world.level.block.state.properties.BooleanProperty
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.Vec3
 */
package com.railwayteam.railways.content.custom_bogeys.special.monobogey;

import com.google.common.collect.ImmutableList;
import com.railwayteam.railways.content.custom_bogeys.special.monobogey.MonoBogeyBlockEntity;
import com.railwayteam.railways.registry.CRTrackMaterials;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.schematics.requirement.ISpecialBlockItemRequirement;
import com.simibubi.create.content.trains.bogey.AbstractBogeyBlock;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.bogey.BogeyStyle;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.block.ProperWaterloggedBlock;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.Vec3;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public abstract class AbstractMonoBogeyBlock<T extends MonoBogeyBlockEntity>
extends AbstractBogeyBlock<T>
implements IBE<T>,
ProperWaterloggedBlock,
ISpecialBlockItemRequirement {
    public static final BooleanProperty UPSIDE_DOWN = BooleanProperty.m_61465_((String)"upside_down");
    private final List<Property<?>> properties_to_copy = ImmutableList.builder().addAll((Iterable)super.propertiesToCopy()).add((Object)UPSIDE_DOWN).build();

    public AbstractMonoBogeyBlock(BlockBehaviour.Properties pProperties) {
        super(pProperties, BogeySizes.SMALL);
        this.m_49959_((BlockState)this.m_49966_().m_61124_((Property)UPSIDE_DOWN, (Comparable)Boolean.valueOf(false)));
    }

    public BlockState getVersion(BlockState base, boolean upsideDown) {
        if (!base.m_61138_((Property)UPSIDE_DOWN)) {
            return base;
        }
        return (BlockState)base.m_61124_((Property)UPSIDE_DOWN, (Comparable)Boolean.valueOf(upsideDown));
    }

    public TrackMaterial.TrackType getTrackType(BogeyStyle style) {
        return CRTrackMaterials.CRTrackType.MONORAIL;
    }

    protected void m_7926_(StateDefinition.Builder<Block, BlockState> builder) {
        builder.m_61104_(new Property[]{UPSIDE_DOWN});
        super.m_7926_(builder);
    }

    public double getWheelPointSpacing() {
        return 2.0;
    }

    public double getWheelRadius() {
        return 0.375;
    }

    public Vec3 getConnectorAnchorOffset(boolean upsideDown) {
        return new Vec3(0.0, upsideDown ? 0.65625 : 0.34375, 1.0);
    }

    public Vec3 getConnectorAnchorOffset() {
        return this.getConnectorAnchorOffset(false);
    }

    public boolean allowsSingleBogeyCarriage() {
        return true;
    }

    public ItemStack m_7397_(BlockGetter level, BlockPos pos, BlockState state) {
        return AllBlocks.RAILWAY_CASING.asStack();
    }

    public BlockState getRotatedBlockState(BlockState state, Direction targetedFace) {
        return state;
    }

    public boolean canBeUpsideDown() {
        return true;
    }

    public boolean isUpsideDown(BlockState state) {
        return state.m_61138_((Property)UPSIDE_DOWN) && (Boolean)state.m_61143_((Property)UPSIDE_DOWN) != false;
    }

    public List<Property<?>> propertiesToCopy() {
        return this.properties_to_copy;
    }
}

