/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 */
package snownee.kiwi.mixin.customization.placement;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import snownee.kiwi.customization.duck.KPlayer;

@Mixin(value={Player.class})
public class PlayerMixin
implements KPlayer {
    @Unique
    private int placeCount;

    @Override
    public void kiwi$setPlaceCount(int i) {
        this.placeCount = i;
    }

    @Override
    public int kiwi$getPlaceCount() {
        return this.placeCount;
    }
}

