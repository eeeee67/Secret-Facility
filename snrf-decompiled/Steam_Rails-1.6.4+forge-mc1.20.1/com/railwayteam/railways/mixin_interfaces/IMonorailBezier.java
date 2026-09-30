/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack$Pose
 *  com.simibubi.create.foundation.utility.Couple
 *  net.minecraft.core.BlockPos
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.railwayteam.railways.mixin_interfaces;

import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.foundation.utility.Couple;
import net.minecraft.core.BlockPos;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public interface IMonorailBezier {
    @OnlyIn(value=Dist.CLIENT)
    public MonorailAngles[] getBakedMonorails();

    @OnlyIn(value=Dist.CLIENT)
    public static class MonorailAngles {
        public PoseStack.Pose beam;
        public Couple<PoseStack.Pose> beamCaps;
        public BlockPos lightPosition;
    }
}

