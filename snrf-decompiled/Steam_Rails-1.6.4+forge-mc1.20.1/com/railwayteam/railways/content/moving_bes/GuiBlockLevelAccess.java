/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.AbstractContraptionEntity
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.inventory.ContainerLevelAccess
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.Vec3
 *  org.jetbrains.annotations.NotNull
 */
package com.railwayteam.railways.content.moving_bes;

import com.simibubi.create.content.contraptions.AbstractContraptionEntity;
import java.util.Optional;
import java.util.function.BiFunction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.core.Vec3i;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class GuiBlockLevelAccess
implements ContainerLevelAccess {
    private final Level level;
    private final AbstractContraptionEntity abstractContraptionEntity;
    private final BlockPos blockPos;

    public GuiBlockLevelAccess(Level level, AbstractContraptionEntity abstractContraptionEntity, BlockPos blockPos) {
        this.level = level;
        this.abstractContraptionEntity = abstractContraptionEntity;
        this.blockPos = blockPos;
    }

    @NotNull
    public <T> Optional<T> m_6721_(BiFunction<Level, BlockPos, T> levelPosConsumer) {
        return Optional.of(levelPosConsumer.apply(this.level, BlockPos.m_274446_((Position)this.abstractContraptionEntity.toGlobalVector(Vec3.m_82512_((Vec3i)this.blockPos), 1.0f))));
    }
}

