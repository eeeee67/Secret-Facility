/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.handler;

import de.markusbordihn.easynpc.data.render.RenderType;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.RenderData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RenderHandler {
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");

    private RenderHandler() {
    }

    public static boolean setRenderType(EasyNPC<?> easyNPC, RenderType renderType) {
        if (easyNPC == null || renderType == null) {
            log.error("[{}] Error setting render type to {}", easyNPC, (Object)renderType);
            return false;
        }
        RenderData<?> renderData = easyNPC.getEasyNPCRenderData();
        if (renderData == null) {
            log.error("[{}] No render data available for setting render type {}!", easyNPC, (Object)renderType);
            return false;
        }
        log.debug("[{}] Setting render type to {}", easyNPC, (Object)renderType);
        renderData.getRenderData().setRenderType(renderType);
        renderData.updateRenderData();
        return true;
    }

    public static boolean setRenderEntity(EasyNPC<?> easyNPC, String renderEntity) {
        if (easyNPC == null || renderEntity == null || renderEntity.isEmpty()) {
            log.error("[{}] Error setting render entity to {}", easyNPC, (Object)renderEntity);
            return false;
        }
        RenderData<?> renderData = easyNPC.getEasyNPCRenderData();
        if (renderData == null) {
            log.error("[{}] No render data available for setting render entity {}!", easyNPC, (Object)renderEntity);
            return false;
        }
        log.debug("[{}] Setting render entity to {}", easyNPC, (Object)renderEntity);
        renderData.getRenderData().setRenderEntityType(renderEntity);
        renderData.updateRenderData();
        return true;
    }
}

