/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.storage.LevelStorageSource
 */
package org.embeddedt.modernfix.duck;

import net.minecraft.world.level.storage.LevelStorageSource;

public interface ILevelSave {
    public void runWorldPersistenceHooks(LevelStorageSource var1);
}

