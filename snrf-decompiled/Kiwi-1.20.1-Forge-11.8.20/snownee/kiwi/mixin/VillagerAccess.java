/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.npc.Villager
 *  net.minecraft.world.item.Item
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package snownee.kiwi.mixin;

import java.util.Map;
import java.util.Set;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={Villager.class})
public interface VillagerAccess {
    @Accessor
    public static Set<Item> getWANTED_ITEMS() {
        throw new IllegalStateException();
    }

    @Accessor
    @Mutable
    public static void setWANTED_ITEMS(Set<Item> set) {
        throw new IllegalStateException();
    }

    @Accessor
    public static Map<Item, Integer> getFOOD_POINTS() {
        throw new IllegalStateException();
    }

    @Accessor
    @Mutable
    public static void setFOOD_POINTS(Map<Item, Integer> map) {
        throw new IllegalStateException();
    }
}

