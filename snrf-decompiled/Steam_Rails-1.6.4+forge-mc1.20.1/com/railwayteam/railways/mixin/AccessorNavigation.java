/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.content.trains.entity.Navigation
 *  com.simibubi.create.content.trains.graph.TrackNode
 *  com.simibubi.create.foundation.utility.Couple
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.railwayteam.railways.mixin;

import com.simibubi.create.content.trains.entity.Navigation;
import com.simibubi.create.content.trains.graph.TrackNode;
import com.simibubi.create.foundation.utility.Couple;
import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={Navigation.class}, remap=false)
public interface AccessorNavigation {
    @Accessor
    public List<Couple<TrackNode>> getCurrentPath();
}

