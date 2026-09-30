/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.FloatTag
 *  net.minecraft.nbt.ListTag
 */
package de.markusbordihn.easynpc.data.position;

import net.minecraft.nbt.FloatTag;
import net.minecraft.nbt.ListTag;

public class CustomPosition {
    protected final float x;
    protected final float y;
    protected final float z;

    public CustomPosition(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public CustomPosition(ListTag listTag) {
        this(listTag.m_128775_(0), listTag.m_128775_(1), listTag.m_128775_(2));
    }

    public ListTag save() {
        ListTag listTag = new ListTag();
        listTag.add((Object)FloatTag.m_128566_((float)this.x));
        listTag.add((Object)FloatTag.m_128566_((float)this.y));
        listTag.add((Object)FloatTag.m_128566_((float)this.z));
        return listTag;
    }

    public float x() {
        return this.x;
    }

    public float y() {
        return this.y;
    }

    public float z() {
        return this.z;
    }

    public boolean hasChanged() {
        return this.hasChanged(0.0f, 0.0f, 0.0f);
    }

    public boolean hasChanged(float x, float y, float z) {
        return this.x != x || this.y != y || this.z != z;
    }
}

