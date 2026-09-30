/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.track.BezierConnection
 *  com.simibubi.create.content.trains.track.BezierTrackPointLocation
 *  com.simibubi.create.content.trains.track.CurvedTrackInteraction
 *  com.simibubi.create.content.trains.track.TrackBlockEntity
 *  com.simibubi.create.content.trains.track.TrackBlockOutline
 *  com.simibubi.create.content.trains.track.TrackBlockOutline$BezierPointSelection
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.SlabBlock
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.railwayteam.railways.mixin.client;

import com.railwayteam.railways.content.custom_tracks.casing.SlabUseOnCurvePacket;
import com.railwayteam.railways.content.handcar.HandcarItem;
import com.railwayteam.railways.registry.CRPackets;
import com.railwayteam.railways.registry.CRTags;
import com.railwayteam.railways.registry.CRTrackMaterials;
import com.railwayteam.railways.util.AdventureUtils;
import com.simibubi.create.content.trains.track.BezierConnection;
import com.simibubi.create.content.trains.track.BezierTrackPointLocation;
import com.simibubi.create.content.trains.track.CurvedTrackInteraction;
import com.simibubi.create.content.trains.track.TrackBlockEntity;
import com.simibubi.create.content.trains.track.TrackBlockOutline;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={CurvedTrackInteraction.class}, remap=false)
public abstract class MixinCurvedTrackInteraction {
    @Inject(method={"onClickInput"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;getMainHandItem()Lnet/minecraft/world/item/ItemStack;", remap=true)}, cancellable=true)
    private static void railways$encaseCurve(CallbackInfoReturnable<Boolean> cir) {
        HandcarItem handcar;
        LocalPlayer player = Minecraft.m_91087_().f_91074_;
        if (AdventureUtils.isAdventure((Player)player)) {
            return;
        }
        ItemStack held = player.m_21205_();
        TrackBlockOutline.BezierPointSelection result = TrackBlockOutline.result;
        TrackBlockEntity track = result.blockEntity();
        BezierTrackPointLocation location = result.loc();
        BlockPos curveTarget = location.curveTarget();
        Map connections = track.getConnections();
        BezierConnection connection = connections == null ? null : (BezierConnection)connections.get(curveTarget);
        Item item = held.m_41720_();
        if (item instanceof HandcarItem && (handcar = (HandcarItem)item).useOnCurve(result, held)) {
            player.m_6674_(InteractionHand.MAIN_HAND);
            cir.setReturnValue((Object)true);
            return;
        }
        if (connection == null || connection.getMaterial().trackType != CRTrackMaterials.CRTrackType.MONORAIL) {
            if (!held.m_41619_()) {
                item = held.m_41720_();
                if (!(item instanceof BlockItem)) {
                    return;
                }
                BlockItem block = (BlockItem)item;
                Block block2 = block.m_40614_();
                if (!(block2 instanceof SlabBlock)) {
                    return;
                }
                SlabBlock slab = (SlabBlock)block2;
                if (CRTags.AllBlockTags.TRACK_CASING_BLACKLIST.matches((Block)slab)) {
                    return;
                }
            }
            CRPackets.PACKETS.send(new SlabUseOnCurvePacket(track.m_58899_(), curveTarget, BlockPos.m_274446_((Position)result.vec())));
            player.m_6674_(InteractionHand.MAIN_HAND);
            cir.setReturnValue((Object)true);
        }
    }
}

