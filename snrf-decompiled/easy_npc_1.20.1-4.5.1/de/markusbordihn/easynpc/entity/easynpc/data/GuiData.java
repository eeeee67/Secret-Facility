/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.PathfinderMob
 */
package de.markusbordihn.easynpc.entity.easynpc.data;

import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import net.minecraft.world.entity.PathfinderMob;

public interface GuiData<E extends PathfinderMob>
extends EasyNPC<E> {
    default public int getEntityGuiScaling() {
        return 45;
    }

    default public int getEntityGuiTop() {
        return 0;
    }

    default public int getEntityGuiLeft() {
        return 0;
    }
}

