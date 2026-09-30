/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.data.server;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum ServerDataIndex {
    DATA_0,
    DATA_1,
    DATA_2,
    DATA_3,
    DATA_4,
    DATA_5,
    DATA_6,
    DATA_7,
    DATA_8,
    DATA_9,
    DATA_10,
    DATA_11,
    DATA_12,
    DATA_13,
    DATA_14,
    DATA_15,
    DATA_16,
    DATA_17,
    DATA_18,
    DATA_19,
    ACTION_EVENT_SET,
    DIALOG_DATA_SET,
    OBJECTIVE_DATA_SET,
    OBJECTIVE_PLAYER_SET,
    OBJECTIVE_ENTITY_SET,
    SPAWNER_UUID,
    UNKNOWN;

    public static final int MAX_FREE_INDEX = 20;
    private static final Logger log;

    public static ServerDataIndex getIndex(int index) {
        if (index < 0 || index > 20) {
            log.warn("Invalid data index {} is out of range (0-{})!", (Object)index, (Object)20);
            return null;
        }
        return ServerDataIndex.values()[index];
    }

    static {
        log = LogManager.getLogger((String)"Easy NPC");
    }
}

