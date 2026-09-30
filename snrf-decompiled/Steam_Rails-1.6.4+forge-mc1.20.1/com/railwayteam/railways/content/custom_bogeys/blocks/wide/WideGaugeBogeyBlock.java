/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.bogey.BogeySizes
 *  com.simibubi.create.content.trains.bogey.BogeySizes$BogeySize
 *  com.simibubi.create.content.trains.bogey.BogeyStyle
 *  com.simibubi.create.content.trains.track.TrackMaterial$TrackType
 *  com.tterrag.registrate.util.nullness.NonNullFunction
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.phys.Vec3
 */
package com.railwayteam.railways.content.custom_bogeys.blocks.wide;

import com.railwayteam.railways.content.custom_bogeys.blocks.base.CRBogeyBlock;
import com.railwayteam.railways.registry.CRBogeyStyles;
import com.railwayteam.railways.registry.CRTrackMaterials;
import com.simibubi.create.content.trains.bogey.BogeySizes;
import com.simibubi.create.content.trains.bogey.BogeyStyle;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.Vec3;

public class WideGaugeBogeyBlock
extends CRBogeyBlock {
    public static NonNullFunction<BlockBehaviour.Properties, WideGaugeBogeyBlock> create(boolean large) {
        return props -> new WideGaugeBogeyBlock((BlockBehaviour.Properties)props, large ? BogeySizes.LARGE : BogeySizes.SMALL);
    }

    protected WideGaugeBogeyBlock(BlockBehaviour.Properties props, BogeySizes.BogeySize size) {
        this(props, CRBogeyStyles.WIDE_DEFAULT, size);
    }

    protected WideGaugeBogeyBlock(BlockBehaviour.Properties props, BogeyStyle style, BogeySizes.BogeySize size) {
        super(props, style, size);
    }

    @Override
    public TrackMaterial.TrackType getTrackType(BogeyStyle style) {
        return CRTrackMaterials.CRTrackType.WIDE_GAUGE;
    }

    @Override
    public Vec3 getConnectorAnchorOffset() {
        return new Vec3(0.0, 0.21875, this.size == BogeySizes.SMALL ? 1.5 : 1.125);
    }

    @Override
    public double getWheelRadius() {
        return (this.size == BogeySizes.LARGE ? 12.5 : 6.5) / 16.0;
    }
}

