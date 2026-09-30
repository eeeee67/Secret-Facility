/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Rotations
 *  net.minecraft.nbt.ListTag
 */
package de.markusbordihn.easynpc.data.rotation;

import net.minecraft.core.Rotations;
import net.minecraft.nbt.ListTag;

public class CustomRotation
extends Rotations {
    public CustomRotation(float x, float y, float z) {
        super(x, y, z);
    }

    public CustomRotation(ListTag listTag) {
        this(listTag.m_128775_(0), listTag.m_128775_(1), listTag.m_128775_(2));
    }

    public float x() {
        return this.f_123146_;
    }

    public float y() {
        return this.f_123147_;
    }

    public float z() {
        return this.f_123148_;
    }

    public boolean hasChanged() {
        return this.hasChanged(0.0f, 0.0f, 0.0f);
    }

    public boolean hasChanged(float x, float y, float z) {
        return this.f_123146_ != x || this.f_123147_ != y || this.f_123148_ != z;
    }
}

