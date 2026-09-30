/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.behavior.WorkAtComposter
 *  net.minecraft.world.item.Item
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package snownee.kiwi.mixin;

import java.util.List;
import net.minecraft.world.entity.ai.behavior.WorkAtComposter;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={WorkAtComposter.class})
public interface WorkAtComposterAccess {
    @Accessor
    public static List<Item> getCOMPOSTABLE_ITEMS() {
        throw new IllegalStateException();
    }

    @Accessor
    @Mutable
    public static void setCOMPOSTABLE_ITEMS(List<Item> list) {
        throw new IllegalStateException();
    }
}

