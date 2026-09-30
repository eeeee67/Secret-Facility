/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.foundation.utility.AnimationTickHolder
 *  com.simibubi.create.foundation.utility.RaycastHelper
 *  com.simibubi.create.foundation.utility.VecHelper
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 */
package com.railwayteam.railways.content.palettes.boiler;

import com.railwayteam.railways.content.palettes.boiler.BoilerBlock;
import com.railwayteam.railways.content.palettes.boiler.forge.BoilerBigOutlinesImpl;
import com.simibubi.create.foundation.utility.AnimationTickHolder;
import com.simibubi.create.foundation.utility.RaycastHelper;
import com.simibubi.create.foundation.utility.VecHelper;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

@Deprecated
public class BoilerBigOutlines {
    static BlockHitResult result = null;

    public static void pick() {
        Minecraft mc = Minecraft.m_91087_();
        Entity entity = mc.f_91075_;
        if (!(entity instanceof LocalPlayer)) {
            return;
        }
        LocalPlayer player = (LocalPlayer)entity;
        if (mc.f_91073_ == null) {
            return;
        }
        result = null;
        Vec3 origin = player.m_20299_(AnimationTickHolder.getPartialTicks((LevelAccessor)mc.f_91073_));
        double maxRange = mc.f_91077_ == null ? Double.MAX_VALUE : mc.f_91077_.m_82450_().m_82557_(origin);
        double range = BoilerBigOutlines.getRange((Player)player);
        Vec3 target = RaycastHelper.getTraceTarget((Player)player, (double)(Math.min(maxRange, range) + 1.0), (Vec3)origin);
        RaycastHelper.rayTraceUntil((Vec3)origin, (Vec3)target, pos -> {
            BlockPos.MutableBlockPos p = BlockPos.f_121853_.m_122032_();
            for (int x = -1; x <= 1; ++x) {
                for (int y = -1; y <= 1; ++y) {
                    for (int z = -1; z <= 1; ++z) {
                        Vec3 vec;
                        double interactionDist;
                        BlockHitResult hit;
                        p.m_122178_(pos.m_123341_() + x, pos.m_123342_() + y, pos.m_123343_() + z);
                        BlockState blockState = mc.f_91073_.m_8055_((BlockPos)p);
                        if (!(blockState.m_60734_() instanceof BoilerBlock) || (hit = blockState.m_60820_((BlockGetter)mc.f_91073_, (BlockPos)p).m_83220_(origin, target, p.m_7949_())) == null || result != null && Vec3.m_82512_((Vec3i)p).m_82557_(origin) >= Vec3.m_82512_((Vec3i)result.m_82425_()).m_82557_(origin) || (interactionDist = (vec = hit.m_82450_()).m_82557_(origin)) >= maxRange) continue;
                        BlockPos hitPos = hit.m_82425_();
                        vec = vec.m_82546_(Vec3.m_82512_((Vec3i)hitPos));
                        vec = VecHelper.clampComponentWise((Vec3)vec, (float)1.0f);
                        vec = vec.m_82549_(Vec3.m_82512_((Vec3i)hitPos));
                        result = new BlockHitResult(vec, hit.m_82434_(), hitPos, hit.m_82436_());
                    }
                }
            }
            return result != null;
        });
        if (result != null) {
            mc.f_91077_ = result;
        }
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static double getRange(Player player) {
        return BoilerBigOutlinesImpl.getRange(player);
    }
}

