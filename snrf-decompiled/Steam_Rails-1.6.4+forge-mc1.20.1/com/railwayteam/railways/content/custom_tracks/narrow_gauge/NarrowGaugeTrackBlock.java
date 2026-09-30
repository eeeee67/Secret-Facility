/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllShapes
 *  com.simibubi.create.content.trains.track.TrackBlock
 *  com.simibubi.create.content.trains.track.TrackMaterial
 *  com.simibubi.create.content.trains.track.TrackShape
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package com.railwayteam.railways.content.custom_tracks.narrow_gauge;

import com.railwayteam.railways.content.custom_tracks.NoCollisionCustomTrackBlock;
import com.railwayteam.railways.registry.CRShapes;
import com.railwayteam.railways.registry.CRTrackMaterials;
import com.simibubi.create.AllShapes;
import com.simibubi.create.content.trains.track.TrackBlock;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.content.trains.track.TrackShape;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class NarrowGaugeTrackBlock
extends TrackBlock {
    public NarrowGaugeTrackBlock(BlockBehaviour.Properties properties, TrackMaterial material) {
        super(properties, material);
    }

    public VoxelShape m_5940_(BlockState state, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return this.getFullShape(state);
    }

    public VoxelShape m_6079_(BlockState state, BlockGetter pLevel, BlockPos pPos) {
        return this.getFullShape(state);
    }

    private VoxelShape getFullShape(BlockState state) {
        switch ((TrackShape)state.m_61143_((Property)SHAPE)) {
            case AE: {
                return CRShapes.NARROW_TRACK_ASC.get(Direction.EAST);
            }
            case AW: {
                return CRShapes.NARROW_TRACK_ASC.get(Direction.WEST);
            }
            case AN: {
                return CRShapes.NARROW_TRACK_ASC.get(Direction.NORTH);
            }
            case AS: {
                return CRShapes.NARROW_TRACK_ASC.get(Direction.SOUTH);
            }
            case CR_D: {
                return CRShapes.NARROW_TRACK_CROSS_DIAG;
            }
            case CR_NDX: {
                return CRShapes.NARROW_TRACK_CROSS_ORTHO_DIAG.get(Direction.SOUTH);
            }
            case CR_NDZ: {
                return CRShapes.NARROW_TRACK_CROSS_DIAG_ORTHO.get(Direction.SOUTH);
            }
            case CR_O: {
                return CRShapes.NARROW_TRACK_CROSS;
            }
            case CR_PDX: {
                return CRShapes.NARROW_TRACK_CROSS_DIAG_ORTHO.get(Direction.EAST);
            }
            case CR_PDZ: {
                return CRShapes.NARROW_TRACK_CROSS_ORTHO_DIAG.get(Direction.EAST);
            }
            case ND: {
                return CRShapes.NARROW_TRACK_DIAG.get(Direction.SOUTH);
            }
            case PD: {
                return CRShapes.NARROW_TRACK_DIAG.get(Direction.EAST);
            }
            case XO: {
                return CRShapes.NARROW_TRACK_ORTHO.get(Direction.EAST);
            }
            case ZO: {
                return CRShapes.NARROW_TRACK_ORTHO.get(Direction.SOUTH);
            }
            case TE: {
                return CRShapes.NARROW_TRACK_ORTHO_LONG.get(Direction.EAST);
            }
            case TW: {
                return CRShapes.NARROW_TRACK_ORTHO_LONG.get(Direction.WEST);
            }
            case TS: {
                return CRShapes.NARROW_TRACK_ORTHO_LONG.get(Direction.SOUTH);
            }
            case TN: {
                return CRShapes.NARROW_TRACK_ORTHO_LONG.get(Direction.NORTH);
            }
        }
        return AllShapes.TRACK_FALLBACK;
    }

    public VoxelShape m_5939_(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        TrackBlock trackBlock = CRTrackMaterials.getBaseFromNarrow(this.getMaterial()).getBlock();
        if (trackBlock instanceof NoCollisionCustomTrackBlock) {
            NoCollisionCustomTrackBlock noCollisionBlock = (NoCollisionCustomTrackBlock)trackBlock;
            return noCollisionBlock.m_5939_(pState, pLevel, pPos, pContext);
        }
        return super.m_5939_(pState, pLevel, pPos, pContext);
    }
}

