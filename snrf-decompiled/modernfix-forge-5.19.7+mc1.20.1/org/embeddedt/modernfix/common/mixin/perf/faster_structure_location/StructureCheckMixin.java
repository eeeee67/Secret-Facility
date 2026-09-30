/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.injector.ModifyExpressionValue
 *  net.minecraft.core.Holder
 *  net.minecraft.core.Registry
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.chunk.ChunkGeneratorStructureState
 *  net.minecraft.world.level.levelgen.structure.Structure
 *  net.minecraft.world.level.levelgen.structure.StructureCheck
 *  net.minecraft.world.level.levelgen.structure.StructureCheckResult
 *  net.minecraft.world.level.levelgen.structure.placement.StructurePlacement
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 */
package org.embeddedt.modernfix.common.mixin.perf.faster_structure_location;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureCheck;
import net.minecraft.world.level.levelgen.structure.StructureCheckResult;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import org.embeddedt.modernfix.duck.IStructureCheck;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={StructureCheck.class})
public class StructureCheckMixin
implements IStructureCheck {
    @Shadow
    @Final
    private Registry<Structure> f_204945_;
    private ChunkGeneratorStructureState mfix$structureState;

    @Override
    public void mfix$setStructureState(ChunkGeneratorStructureState state) {
        this.mfix$structureState = state;
    }

    @ModifyExpressionValue(method={"checkStart"}, at={@At(value="INVOKE", target="Lnet/minecraft/world/level/levelgen/structure/StructureCheck;tryLoadFromStorage(Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/world/level/levelgen/structure/Structure;ZJ)Lnet/minecraft/world/level/levelgen/structure/StructureCheckResult;")})
    private StructureCheckResult mfix$checkForValidPosition(StructureCheckResult storageResult, ChunkPos chunkPos, Structure structure, boolean skipKnownStructures) {
        if (storageResult != null) {
            return storageResult;
        }
        if (this.mfix$structureState != null) {
            Holder structureHolder = this.f_204945_.m_263177_((Object)structure);
            for (StructurePlacement placement : this.mfix$structureState.m_255260_(structureHolder)) {
                if (!placement.m_255071_(this.mfix$structureState, chunkPos.f_45578_, chunkPos.f_45579_)) continue;
                return null;
            }
            return StructureCheckResult.START_NOT_PRESENT;
        }
        return null;
    }
}

