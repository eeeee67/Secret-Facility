/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllSpecialTextures
 *  com.simibubi.create.CreateClient
 *  com.simibubi.create.content.contraptions.glue.SuperGlueSelectionHandler
 *  com.simibubi.create.content.contraptions.glue.SuperGlueSelectionHelper
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.Level
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin.client;

import com.simibubi.create.AllSpecialTextures;
import com.simibubi.create.CreateClient;
import com.simibubi.create.content.contraptions.glue.SuperGlueSelectionHandler;
import com.simibubi.create.content.contraptions.glue.SuperGlueSelectionHelper;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={SuperGlueSelectionHandler.class}, remap=false)
public class MixinSuperGlueSelectionHandler {
    @Shadow
    private BlockPos hoveredPos;
    @Shadow
    private Object clusterOutlineSlot;
    @Shadow
    private int clusterCooldown;
    private static final int CONTROL_HIGHLIGHT = 4308422;

    @Inject(method={"tick"}, at={@At(value="RETURN", ordinal=4)})
    private void controlHighlightsGlueReturn(CallbackInfo ci) {
        this.controlHighlightsGlue();
    }

    @Inject(method={"tick"}, at={@At(value="TAIL")})
    private void controlHighlightsGlueTail(CallbackInfo ci) {
        this.controlHighlightsGlue();
    }

    private void controlHighlightsGlue() {
        Set cluster;
        Minecraft mc = Minecraft.m_91087_();
        if (mc.f_91066_.f_92091_.m_90857_() && (cluster = SuperGlueSelectionHelper.searchGlueGroup((Level)mc.f_91073_, (BlockPos)this.hoveredPos, (BlockPos)this.hoveredPos, (boolean)true)) != null) {
            CreateClient.OUTLINER.showCluster(this.clusterOutlineSlot, (Iterable)cluster).colored(4308422).withFaceTextures(AllSpecialTextures.GLUE, AllSpecialTextures.HIGHLIGHT_CHECKERED).disableLineNormals().lineWidth(0.041666668f);
            this.clusterCooldown = 10;
        }
    }
}

