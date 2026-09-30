/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.Level
 */
package team.creative.creativecore.common.level;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import team.creative.creativecore.common.level.IOrientatedLevel;

public interface ISubLevel
extends IOrientatedLevel {
    public Level getParent();

    public Level getRealLevel();

    default public BlockPos transformToRealWorld(BlockPos pos) {
        return this.getOrigin().transformPointToWorld(pos);
    }
}

