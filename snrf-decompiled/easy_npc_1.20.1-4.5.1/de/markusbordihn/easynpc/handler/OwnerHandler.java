/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.handler;

import de.markusbordihn.easynpc.data.objective.ObjectiveDataEntry;
import de.markusbordihn.easynpc.data.objective.ObjectiveType;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.ObjectiveData;
import de.markusbordihn.easynpc.entity.easynpc.data.OwnerData;
import net.minecraft.world.entity.LivingEntity;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OwnerHandler {
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");

    private OwnerHandler() {
    }

    public static boolean setOwner(EasyNPC<?> easyNPC, LivingEntity owner) {
        ObjectiveDataEntry objectiveDataEntry;
        if (easyNPC == null || owner == null) {
            log.error("[{}] Error setting owner ", easyNPC);
            return false;
        }
        OwnerData<?> ownerData = easyNPC.getEasyNPCOwnerData();
        if (ownerData == null) {
            log.error("[{}] No owner data available for setting owner!", easyNPC);
            return false;
        }
        if (ownerData.m_269323_() != null && ownerData.isOwnedBy(owner)) {
            log.debug("[{}] Owner is already set to {}", easyNPC, (Object)owner);
            return true;
        }
        log.debug("[{}] Setting owner to {}", easyNPC, (Object)owner);
        ownerData.setOwnerUUID(owner.m_20148_());
        ObjectiveData<?> objectiveData = easyNPC.getEasyNPCObjectiveData();
        if (objectiveData != null && objectiveData.hasObjective(ObjectiveType.FOLLOW_OWNER) && ((objectiveDataEntry = objectiveData.getObjective(ObjectiveType.FOLLOW_OWNER)).getTargetOwnerUUID() == null || objectiveDataEntry.getTargetOwnerUUID() != owner.m_20148_())) {
            log.debug("[{}] Update follow owner objective to {}", easyNPC, (Object)owner);
            objectiveDataEntry.setTargetOwnerUUID(owner.m_20148_());
            objectiveData.removeObjective(ObjectiveType.FOLLOW_OWNER);
            objectiveData.addObjective(objectiveDataEntry);
        }
        return true;
    }
}

