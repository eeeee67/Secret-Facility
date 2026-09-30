/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.contraptions.AbstractContraptionEntity
 *  com.simibubi.create.content.contraptions.StructureTransform
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package com.railwayteam.railways.mixin;

import com.simibubi.create.content.contraptions.AbstractContraptionEntity;
import com.simibubi.create.content.contraptions.StructureTransform;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={AbstractContraptionEntity.class})
public interface AccessorAbstractContraptionEntity {
    @Accessor(value="skipActorStop", remap=false)
    public void railways$setSkipActorStop(boolean var1);

    @Invoker(value="moveCollidedEntitiesOnDisassembly", remap=false)
    public void railways$moveCollidedEntitiesOnDisassembly(StructureTransform var1);
}

