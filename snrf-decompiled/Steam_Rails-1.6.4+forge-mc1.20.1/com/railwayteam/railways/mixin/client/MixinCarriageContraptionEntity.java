/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.entity.CarriageContraptionEntity
 *  org.spongepowered.asm.mixin.Mixin
 */
package com.railwayteam.railways.mixin.client;

import com.railwayteam.railways.mixin_interfaces.IUpdateCount;
import com.simibubi.create.content.trains.entity.CarriageContraptionEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value={CarriageContraptionEntity.class})
public class MixinCarriageContraptionEntity
implements IUpdateCount {
    private int updateCount = 0;

    @Override
    public int railways$getUpdateCount() {
        return this.updateCount;
    }

    @Override
    public void railways$fromParent(IUpdateCount parent) {
        this.updateCount = parent.railways$getUpdateCount();
    }

    @Override
    public void railways$markUpdate() {
        ++this.updateCount;
    }
}

