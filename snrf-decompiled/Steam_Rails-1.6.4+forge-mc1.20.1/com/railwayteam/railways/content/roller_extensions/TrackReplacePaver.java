/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.actors.roller.PaveTask
 *  com.simibubi.create.content.contraptions.behaviour.MovementContext
 *  com.simibubi.create.content.logistics.filter.FilterItemStack
 *  com.simibubi.create.content.trains.track.BezierConnection
 *  com.simibubi.create.content.trains.track.ITrackBlock
 *  com.simibubi.create.content.trains.track.TrackBlock
 *  com.simibubi.create.content.trains.track.TrackBlockEntity
 *  com.simibubi.create.foundation.utility.Couple
 *  com.simibubi.create.foundation.utility.Pair
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.SlabBlock
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.Nullable
 */
package com.railwayteam.railways.content.roller_extensions;

import com.railwayteam.railways.content.roller_extensions.forge.TrackReplacePaverImpl;
import com.railwayteam.railways.mixin_interfaces.IHasTrackCasing;
import com.simibubi.create.content.contraptions.actors.roller.PaveTask;
import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import com.simibubi.create.content.logistics.filter.FilterItemStack;
import com.simibubi.create.content.trains.track.BezierConnection;
import com.simibubi.create.content.trains.track.ITrackBlock;
import com.simibubi.create.content.trains.track.TrackBlock;
import com.simibubi.create.content.trains.track.TrackBlockEntity;
import com.simibubi.create.foundation.utility.Couple;
import com.simibubi.create.foundation.utility.Pair;
import dev.architectury.injectables.annotations.ExpectPlatform;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

public class TrackReplacePaver {
    @ApiStatus.Internal
    public static boolean tickInstantly;

    public static void pave(MovementContext context, BlockPos pos, BlockState stateToPaveWith, @Nullable PaveTask trackProfile) {
        Block height22;
        BlockState replacedState;
        BlockPos trackPos = pos.m_7494_();
        if (trackProfile != null) {
            Couple key = Couple.create((Object)trackPos.m_123341_(), (Object)trackPos.m_123343_());
            if (trackProfile.keys().contains(key)) {
                int height22 = (int)trackProfile.get(key);
                trackPos = new BlockPos(trackPos.m_123341_(), height22 + 1, trackPos.m_123343_());
            }
        }
        if ((replacedState = context.world.m_8055_(trackPos)).m_60734_() instanceof ITrackBlock && (height22 = stateToPaveWith.m_60734_()) instanceof ITrackBlock) {
            BlockEntity blockEntity;
            BlockEntity casingData;
            ITrackBlock newTrackBlock = (ITrackBlock)height22;
            FilterItemStack filter = FilterItemStack.of((CompoundTag)context.blockEntityData.m_128469_("Filter"));
            if (replacedState.m_60734_() != stateToPaveWith.m_60734_()) {
                Object key22;
                Object object;
                boolean restoreBE = false;
                casingData = null;
                HashMap connections = new HashMap();
                if (replacedState.m_61145_((Property)TrackBlock.HAS_BE).orElse(false).booleanValue() && (object = context.world.m_7702_(trackPos)) instanceof TrackBlockEntity) {
                    TrackBlockEntity trackBE = (TrackBlockEntity)object;
                    restoreBE = true;
                    casingData = Pair.of((Object)((IHasTrackCasing)trackBE).getTrackCasing(), (Object)((IHasTrackCasing)trackBE).isAlternate());
                    connections.putAll(trackBE.getConnections());
                    trackBE.getConnections().clear();
                    for (Object key22 : connections.keySet()) {
                        blockEntity = context.world.m_7702_((BlockPos)key22);
                        if (!(blockEntity instanceof TrackBlockEntity)) continue;
                        TrackBlockEntity trackBlockEntity = (TrackBlockEntity)blockEntity;
                        trackBlockEntity.getConnections().remove(trackPos);
                    }
                    trackBE.invalidate();
                }
                for (Property property : replacedState.m_61147_()) {
                    if (!stateToPaveWith.m_61138_(property)) continue;
                    stateToPaveWith = (BlockState)stateToPaveWith.m_61124_(property, replacedState.m_61143_(property));
                }
                ItemStack held = TrackReplacePaver.extract(filter, context);
                if (!held.m_41619_()) {
                    tickInstantly = true;
                    context.world.m_7731_(trackPos, stateToPaveWith, 3);
                    tickInstantly = false;
                }
                if (restoreBE && (key22 = context.world.m_7702_(trackPos)) instanceof TrackBlockEntity) {
                    TrackBlockEntity trackBE = (TrackBlockEntity)key22;
                    for (Map.Entry entry : connections.entrySet()) {
                        BlockEntity blockEntity2 = context.world.m_7702_((BlockPos)entry.getKey());
                        if (!(blockEntity2 instanceof TrackBlockEntity)) continue;
                        TrackBlockEntity otherBE = (TrackBlockEntity)blockEntity2;
                        trackBE.getConnections().put((BlockPos)entry.getKey(), (BezierConnection)entry.getValue());
                        otherBE.getConnections().put(trackPos, ((BezierConnection)entry.getValue()).secondary());
                    }
                    if (casingData != null) {
                        ((IHasTrackCasing)trackBE).setTrackCasing((SlabBlock)casingData.getFirst());
                        ((IHasTrackCasing)trackBE).setAlternate((Boolean)casingData.getSecond());
                    }
                }
            }
            if ((casingData = context.world.m_7702_(trackPos)) instanceof TrackBlockEntity) {
                TrackBlockEntity trackBE = (TrackBlockEntity)casingData;
                boolean changed = false;
                for (Map.Entry entry : trackBE.getConnections().entrySet()) {
                    TrackBlockEntity trackBlockEntity;
                    BezierConnection connection = (BezierConnection)entry.getValue();
                    int requiredTracksForTurn = (connection.getSegmentCount() + 1) / 2;
                    if (connection.getMaterial() == newTrackBlock.getMaterial() || TrackReplacePaver.extract(filter, context, requiredTracksForTurn).m_41619_()) continue;
                    connection.setMaterial(newTrackBlock.getMaterial());
                    blockEntity = context.world.m_7702_((BlockPos)entry.getKey());
                    if (blockEntity instanceof TrackBlockEntity && (trackBlockEntity = (TrackBlockEntity)blockEntity).getConnections().containsKey(trackPos)) {
                        ((BezierConnection)trackBlockEntity.getConnections().get(trackPos)).setMaterial(newTrackBlock.getMaterial());
                        trackBlockEntity.notifyUpdate();
                    }
                    changed = true;
                }
                if (changed) {
                    trackBE.notifyUpdate();
                }
            }
        }
    }

    public static ItemStack extract(FilterItemStack filter, MovementContext context) {
        return TrackReplacePaver.extract(filter, context, 1);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static ItemStack extract(FilterItemStack filter, MovementContext context, int amt) {
        void var2_2;
        void var1_1;
        return TrackReplacePaverImpl.extract(filter, (MovementContext)var1_1, (int)var2_2);
    }
}

