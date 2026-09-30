/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.Create
 *  com.simibubi.create.content.equipment.potatoCannon.PotatoCannonProjectileType
 *  com.simibubi.create.content.equipment.potatoCannon.PotatoCannonProjectileType$Builder
 *  net.minecraft.world.level.ItemLike
 */
package com.mrh0.createaddition.index;

import com.mrh0.createaddition.index.CABlocks;
import com.simibubi.create.Create;
import com.simibubi.create.content.equipment.potatoCannon.PotatoCannonProjectileType;
import net.minecraft.world.level.ItemLike;

public class CAPotatoCannonProjectiles {
    public static final PotatoCannonProjectileType CHOCOLATE_CAKE = CAPotatoCannonProjectiles.create("chocolate_cake").damage(8).reloadTicks(15).knockback(0.1f).velocity(1.1f).renderTumbling().sticky().soundPitch(1.0f).registerAndAssign(new ItemLike[]{(ItemLike)CABlocks.CHOCOLATE_CAKE.get()});
    public static final PotatoCannonProjectileType HONEY_CAKE = CAPotatoCannonProjectiles.create("honey_cake").damage(8).reloadTicks(15).knockback(0.1f).velocity(1.1f).renderTumbling().sticky().soundPitch(1.0f).registerAndAssign(new ItemLike[]{(ItemLike)CABlocks.HONEY_CAKE.get()});

    public static void register() {
    }

    private static PotatoCannonProjectileType.Builder create(String name) {
        return new PotatoCannonProjectileType.Builder(Create.asResource((String)name));
    }
}

