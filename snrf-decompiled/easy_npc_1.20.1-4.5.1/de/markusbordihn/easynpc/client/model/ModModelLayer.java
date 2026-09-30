/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.client.event.EntityRenderersEvent$RegisterLayerDefinitions
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.client.model;

import de.markusbordihn.easynpc.client.model.ModModelLayers;
import de.markusbordihn.easynpc.client.model.custom.FairyModel;
import de.markusbordihn.easynpc.client.model.custom.OrcModel;
import de.markusbordihn.easynpc.client.model.standard.StandardAllayModel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@OnlyIn(value=Dist.CLIENT)
public class ModModelLayer {
    private static final Logger log = LogManager.getLogger((String)"Easy NPC");

    private ModModelLayer() {
    }

    public static void registerEntityLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        log.info("{} Entity Layer Definitions ...", (Object)"\ud83d\udde3 Register Easy NPC");
        event.registerLayerDefinition(ModModelLayers.ALLAY, StandardAllayModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.FAIRY, FairyModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.ORC, OrcModel::createBodyLayer);
    }
}

