/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.Tag
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.data.objective;

import de.markusbordihn.easynpc.data.objective.ObjectiveDataEntry;
import de.markusbordihn.easynpc.data.objective.ObjectiveType;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ObjectiveDataSet {
    public static final String DATA_OBJECTIVE_DATA_SET_TAG = "ObjectiveDataSet";
    protected static final Logger log = LogManager.getLogger((String)"Easy NPC");
    private final HashMap<String, ObjectiveDataEntry> objectives = new HashMap();
    private final HashSet<String> targetedPlayerSet = new HashSet();
    private final HashSet<UUID> targetedEntitySet = new HashSet();
    private boolean hasPlayerTarget = false;
    private boolean hasTravelTarget = false;
    private boolean hasObjectives = false;
    private boolean hasEntityTarget = false;
    private boolean hasOwnerTarget = false;

    public ObjectiveDataSet() {
    }

    public ObjectiveDataSet(CompoundTag compoundTag) {
        this.load(compoundTag);
    }

    public Set<ObjectiveDataEntry> getObjectives() {
        return new HashSet<ObjectiveDataEntry>(this.objectives.values());
    }

    public ObjectiveDataEntry getOrCreateObjective(ObjectiveType objectiveType, int priority) {
        if (this.hasObjective(objectiveType)) {
            return this.getObjective(objectiveType);
        }
        return new ObjectiveDataEntry(objectiveType, priority);
    }

    public ObjectiveDataEntry getObjective(ObjectiveType objectiveType) {
        return this.getObjective(objectiveType.name());
    }

    public ObjectiveDataEntry getObjective(String objectiveId) {
        ObjectiveDataEntry objectiveDataEntry = this.objectives.get(objectiveId);
        if (objectiveDataEntry != null && objectiveDataEntry.getType() != ObjectiveType.NONE) {
            return objectiveDataEntry;
        }
        return null;
    }

    public boolean hasObjective(String objectiveId) {
        ObjectiveDataEntry objectiveDataEntry = this.objectives.get(objectiveId);
        return objectiveDataEntry != null && objectiveDataEntry.getType() != ObjectiveType.NONE;
    }

    public boolean hasObjective(ObjectiveType objectiveType) {
        return this.hasObjective(objectiveType.name());
    }

    public boolean hasObjectives() {
        return this.hasObjectives;
    }

    public void addObjective(ObjectiveDataEntry objectiveDataEntry) {
        if (objectiveDataEntry == null || objectiveDataEntry.getType() == ObjectiveType.NONE) {
            return;
        }
        this.objectives.put(objectiveDataEntry.getId(), objectiveDataEntry);
        this.updateTargetFlags();
    }

    public boolean removeObjective(ObjectiveType objectiveType) {
        return this.removeObjective(objectiveType.name());
    }

    public boolean removeObjective(ObjectiveDataEntry objectiveDataEntry) {
        return this.removeObjective(objectiveDataEntry.getId());
    }

    public boolean removeObjective(String objectiveId) {
        boolean removed;
        boolean bl = removed = this.objectives.remove(objectiveId) != null;
        if (removed) {
            this.updateTargetFlags();
        }
        return removed;
    }

    public boolean hasTravelTarget() {
        return this.hasTravelTarget;
    }

    public boolean hasPlayerTarget() {
        return this.hasPlayerTarget;
    }

    public boolean hasEntityTarget() {
        return this.hasEntityTarget;
    }

    public boolean hasOwnerTarget() {
        return this.hasOwnerTarget;
    }

    public boolean isTargetedPlayer(String playerName) {
        return playerName != null && playerName.isEmpty() && this.targetedPlayerSet.contains(playerName);
    }

    public boolean isTargetedEntity(UUID entityUUID) {
        return entityUUID != null && this.targetedEntitySet.contains(entityUUID);
    }

    public boolean hasValidTarget(EasyNPC<?> easyNPC) {
        for (ObjectiveDataEntry objectiveDataEntry : this.objectives.values()) {
            if (objectiveDataEntry == null || objectiveDataEntry.getType() == ObjectiveType.NONE || objectiveDataEntry.hasValidTarget(easyNPC)) continue;
            return false;
        }
        return true;
    }

    public void clear() {
        this.objectives.clear();
        this.hasObjectives = false;
    }

    private void updateTargetFlags() {
        this.targetedPlayerSet.clear();
        this.targetedEntitySet.clear();
        boolean hasTravelObjectives = false;
        boolean hasPlayerTargetObjective = false;
        boolean hasEntityTargetObjective = false;
        boolean hasOwnerTargetObjective = false;
        for (ObjectiveDataEntry objectiveDataEntry : this.objectives.values()) {
            if (objectiveDataEntry == null || objectiveDataEntry.getType() == ObjectiveType.NONE) continue;
            if (objectiveDataEntry.hasTravelObjective()) {
                hasTravelObjectives = true;
            }
            if (objectiveDataEntry.hasPlayerTarget()) {
                this.targetedPlayerSet.add(objectiveDataEntry.getTargetPlayerName());
                hasPlayerTargetObjective = true;
                continue;
            }
            if (objectiveDataEntry.hasEntityTarget()) {
                this.targetedEntitySet.add(objectiveDataEntry.getTargetEntityUUID());
                hasEntityTargetObjective = true;
                continue;
            }
            if (!objectiveDataEntry.hasOwnerTarget()) continue;
            hasOwnerTargetObjective = true;
        }
        this.hasTravelTarget = hasTravelObjectives;
        this.hasPlayerTarget = hasPlayerTargetObjective;
        this.hasEntityTarget = hasEntityTargetObjective;
        this.hasOwnerTarget = hasOwnerTargetObjective;
        this.hasObjectives = !this.objectives.isEmpty();
    }

    public void load(CompoundTag compoundTag) {
        if (!compoundTag.m_128441_(DATA_OBJECTIVE_DATA_SET_TAG)) {
            return;
        }
        this.clear();
        ListTag objectiveDataList = compoundTag.m_128437_(DATA_OBJECTIVE_DATA_SET_TAG, 10);
        for (int i = 0; i < objectiveDataList.size(); ++i) {
            CompoundTag objectiveDataTag = objectiveDataList.m_128728_(i);
            ObjectiveDataEntry objectiveDataEntry = new ObjectiveDataEntry(objectiveDataTag);
            this.addObjective(objectiveDataEntry);
        }
    }

    public CompoundTag save(CompoundTag compoundTag) {
        ListTag objectiveDataList = new ListTag();
        for (ObjectiveDataEntry objectiveDataEntry : this.objectives.values()) {
            if (objectiveDataEntry == null || objectiveDataEntry.getType() == ObjectiveType.NONE) continue;
            objectiveDataList.add((Object)objectiveDataEntry.createTag());
        }
        compoundTag.m_128365_(DATA_OBJECTIVE_DATA_SET_TAG, (Tag)objectiveDataList);
        return compoundTag;
    }

    public CompoundTag createTag() {
        return this.save(new CompoundTag());
    }

    public String toString() {
        return "ObjectiveDataSet [ hasObjectives=" + this.hasObjectives + ", hasTravelTarget=" + this.hasTravelTarget + ", hasOwnerTarget=" + this.hasOwnerTarget + ", hasEntityTarget=" + this.hasEntityTarget + ", hasPlayerTarget=" + this.hasPlayerTarget + ", targetedEntitySet=" + this.targetedEntitySet + ", targetedPlayerSet=" + this.targetedPlayerSet + ", data=" + this.objectives + "]";
    }
}

