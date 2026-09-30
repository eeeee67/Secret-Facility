/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 */
package team.creative.creativecore.common.util.mc;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;

public class NBTUtils {
    public static CompoundTag mergeNotOverwrite(CompoundTag base, CompoundTag toInsert) {
        for (String id : toInsert.m_128431_()) {
            Tag toInsertEntry = toInsert.m_128423_(id);
            if (toInsertEntry == null) continue;
            Tag entry = base.m_128423_(id);
            if (entry instanceof CompoundTag && toInsertEntry instanceof CompoundTag) {
                NBTUtils.mergeNotOverwrite((CompoundTag)entry, (CompoundTag)toInsertEntry);
                continue;
            }
            if (entry != null) continue;
            base.m_128365_(id, toInsertEntry);
        }
        return base;
    }
}

