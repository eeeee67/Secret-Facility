/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.content.schematics.requirement.ISpecialBlockItemRequirement
 *  com.simibubi.create.content.trains.bogey.AbstractBogeyBlock
 *  com.simibubi.create.content.trains.bogey.BogeySizes$BogeySize
 *  com.simibubi.create.content.trains.bogey.BogeyStyle
 *  com.simibubi.create.content.trains.track.TrackMaterial$TrackType
 *  com.simibubi.create.foundation.block.IBE
 *  com.simibubi.create.foundation.block.ProperWaterloggedBlock
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.Vec3
 *  org.jetbrains.annotations.NotNull
 */
package com.railwayteam.railways.content.custom_bogeys.blocks.base;

import com.railwayteam.railways.content.custom_bogeys.blocks.base.be.CRBogeyBlockEntity;
import com.railwayteam.railways.registry.CRBlockEntities;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.schematics.requirement.ISpecialBlockItemRequirement;
import com.simibubi.create.content.trains.bogey.AbstractBogeyBlock;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.bogey.BogeyStyle;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.foundation.block.IBE;
import com.simibubi.create.foundation.block.ProperWaterloggedBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class CRBogeyBlock
extends AbstractBogeyBlock<CRBogeyBlockEntity>
implements IBE<CRBogeyBlockEntity>,
ProperWaterloggedBlock,
ISpecialBlockItemRequirement {
    private final BogeyStyle defaultStyle;

    protected CRBogeyBlock(BlockBehaviour.Properties props, BogeyStyle defaultStyle, BogeySizes.BogeySize size) {
        super(props, size);
        this.defaultStyle = defaultStyle;
        this.m_49959_((BlockState)this.m_49966_().m_61124_((Property)WATERLOGGED, (Comparable)Boolean.valueOf(false)));
    }

    public TrackMaterial.TrackType getTrackType(BogeyStyle style) {
        return TrackMaterial.TrackType.STANDARD;
    }

    public double getWheelPointSpacing() {
        return 2.0;
    }

    public double getWheelRadius() {
        return 0.40625;
    }

    public Vec3 getConnectorAnchorOffset() {
        return new Vec3(0.0, 0.21875, 1.0);
    }

    public BogeyStyle getDefaultStyle() {
        return this.defaultStyle;
    }

    @NotNull
    public ItemStack m_7397_(@NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull BlockState state) {
        return AllBlocks.RAILWAY_CASING.asStack();
    }

    public Class<CRBogeyBlockEntity> getBlockEntityClass() {
        return CRBogeyBlockEntity.class;
    }

    public BlockEntityType<? extends CRBogeyBlockEntity> getBlockEntityType() {
        return (BlockEntityType)CRBlockEntities.BOGEY.get();
    }
}

