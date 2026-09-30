/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.AllBlocks
 *  com.simibubi.create.foundation.ponder.PonderRegistrationHelper
 *  com.tterrag.registrate.util.entry.ItemProviderEntry
 */
package com.railwayteam.railways.registry;

import com.railwayteam.railways.ponder.ConductorScenes;
import com.railwayteam.railways.ponder.DoorScenes;
import com.railwayteam.railways.ponder.TrainScenes;
import com.railwayteam.railways.registry.CRBlocks;
import com.railwayteam.railways.registry.CRItems;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.foundation.ponder.PonderRegistrationHelper;
import com.tterrag.registrate.util.entry.ItemProviderEntry;

public class CRPonderIndex {
    static final PonderRegistrationHelper HELPER = new PonderRegistrationHelper("railways");

    public static void register() {
        HELPER.forComponents(new ItemProviderEntry[]{CRBlocks.SEMAPHORE}).addStoryBoard("semaphore", TrainScenes::signaling);
        HELPER.forComponents(new ItemProviderEntry[]{CRBlocks.TRACK_COUPLER}).addStoryBoard("coupler", TrainScenes::coupling);
        HELPER.forComponents(CRItems.ITEM_CONDUCTOR_CAP.values()).addStoryBoard("conductor", ConductorScenes::constructing).addStoryBoard("conductor_redstone", ConductorScenes::redstoning).addStoryBoard("conductor", ConductorScenes::toolboxing);
        HELPER.forComponents(new ItemProviderEntry[]{AllBlocks.ANDESITE_DOOR, AllBlocks.BRASS_DOOR, AllBlocks.COPPER_DOOR, AllBlocks.TRAIN_DOOR, AllBlocks.FRAMED_GLASS_DOOR}).addStoryBoard("door_modes", DoorScenes::modes);
        HELPER.forComponents(new ItemProviderEntry[]{CRBlocks.ANDESITE_SWITCH, CRBlocks.BRASS_SWITCH}).addStoryBoard("switch", TrainScenes::trackSwitch);
    }
}

