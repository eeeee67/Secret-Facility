/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  com.llamalad7.mixinextras.injector.wrapoperation.Operation
 *  com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.simibubi.create.content.trains.graph.TrackEdge
 *  com.simibubi.create.content.trains.graph.TrackGraph
 *  com.simibubi.create.content.trains.graph.TrackGraphVisualizer
 *  com.simibubi.create.foundation.outliner.Outline$OutlineParams
 *  com.simibubi.create.foundation.outliner.Outliner
 *  com.simibubi.create.foundation.utility.Color
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.railwayteam.railways.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.railwayteam.railways.config.CRConfigs;
import com.railwayteam.railways.mixin_interfaces.ISwitchDisabledEdge;
import com.railwayteam.railways.registry.CRTrackMaterials;
import com.simibubi.create.content.trains.graph.TrackEdge;
import com.simibubi.create.content.trains.graph.TrackGraph;
import com.simibubi.create.content.trains.graph.TrackGraphVisualizer;
import com.simibubi.create.foundation.outliner.Outline;
import com.simibubi.create.foundation.outliner.Outliner;
import com.simibubi.create.foundation.utility.Color;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={TrackGraphVisualizer.class}, remap=false)
public class MixinTrackGraphVisualizer {
    @Unique
    private static boolean railways$isEnabled = false;

    @ModifyExpressionValue(method={"visualiseSignalEdgeGroups"}, at={@At(value="CONSTANT", args={"floatValue=64f"})})
    private static float fixYOffsetForMonorailTracks(float original, @Local TrackEdge edge) {
        return edge.getTrackMaterial() == CRTrackMaterials.MONORAIL ? 5.1f : original;
    }

    @Inject(method={"debugViewGraph"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/phys/Vec3;<init>(DDD)V", ordinal=1, remap=true)})
    private static void saveEdge(TrackGraph graph, boolean extended, CallbackInfo ci, @Local TrackEdge edge) {
        railways$isEnabled = ((ISwitchDisabledEdge)edge.getEdgeData()).isEnabled();
    }

    @Redirect(method={"debugViewGraph"}, at=@At(value="FIELD", opcode=180, target="Lcom/simibubi/create/content/trains/graph/TrackGraph;color:Lcom/simibubi/create/foundation/utility/Color;"))
    private static Color railways$replaceColor(TrackGraph instance) {
        if (!railways$isEnabled) {
            return Color.RED;
        }
        return instance.color;
    }

    @WrapOperation(method={"visualiseSignalEdgeGroups", "debugViewGraph"}, at={@At(value="INVOKE", target="Lcom/simibubi/create/foundation/outliner/Outliner;showLine(Ljava/lang/Object;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Lcom/simibubi/create/foundation/outliner/Outline$OutlineParams;", remap=true)}, require=0, remap=true)
    private static Outline.OutlineParams railways$offsetLineVisualization(Outliner instance, Object slot, Vec3 start, Vec3 end, Operation<Outline.OutlineParams> original) {
        double offset = (Double)CRConfigs.client().trackOverlayOffset.get();
        return (Outline.OutlineParams)original.call(new Object[]{instance, slot, start.m_82520_(0.0, offset, 0.0), end.m_82520_(0.0, offset, 0.0)});
    }

    @WrapOperation(method={"visualiseSignalEdgeGroups", "debugViewGraph"}, at={@At(value="INVOKE", target="Lcom/simibubi/create/foundation/outliner/Outliner;showAABB(Ljava/lang/Object;Lnet/minecraft/world/phys/AABB;)Lcom/simibubi/create/foundation/outliner/Outline$OutlineParams;", remap=true)}, require=0, remap=true)
    private static Outline.OutlineParams railways$offsetAABBVisualization(Outliner instance, Object slot, AABB aabb, Operation<Outline.OutlineParams> original) {
        double offset = (Double)CRConfigs.client().trackOverlayOffset.get();
        return (Outline.OutlineParams)original.call(new Object[]{instance, slot, aabb.m_82386_(0.0, offset, 0.0)});
    }

    @WrapOperation(method={"visualiseSignalEdgeGroups", "debugViewGraph"}, at={@At(value="INVOKE", target="Lcom/simibubi/create/foundation/outliner/Outliner;showItem(Ljava/lang/Object;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/item/ItemStack;)Lcom/simibubi/create/foundation/outliner/Outline$OutlineParams;", remap=true)}, require=0, remap=true)
    private static Outline.OutlineParams railways$offsetAABBVisualization(Outliner instance, Object slot, Vec3 pos, ItemStack itemStack, Operation<Outline.OutlineParams> original) {
        double offset = (Double)CRConfigs.client().trackOverlayOffset.get();
        return (Outline.OutlineParams)original.call(new Object[]{instance, slot, pos.m_82520_(0.0, offset, 0.0), itemStack});
    }
}

