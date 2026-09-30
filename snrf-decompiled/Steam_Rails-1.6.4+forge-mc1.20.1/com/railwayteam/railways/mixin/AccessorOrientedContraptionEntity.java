/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.OrientedContraptionEntity
 *  com.simibubi.create.content.contraptions.StructureTransform
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package com.railwayteam.railways.mixin;

import com.simibubi.create.content.contraptions.OrientedContraptionEntity;
import com.simibubi.create.content.contraptions.StructureTransform;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={OrientedContraptionEntity.class})
public interface AccessorOrientedContraptionEntity {
    @Invoker(value="makeStructureTransform", remap=false)
    public StructureTransform railways$makeStructureTransform();
}

