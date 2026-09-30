/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.phys.Vec3
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package snownee.kiwi.mixin.customization.sit;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import snownee.kiwi.customization.block.behavior.SitManager;

@Mixin(value={Entity.class})
public class EntityMixin {
    @Inject(method={"getDismountLocationForPassenger"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$getDismountLocationForPassenger(LivingEntity pPassenger, CallbackInfoReturnable<Vec3> cir) {
        Entity self = (Entity)this;
        if (SitManager.isSeatEntity(self)) {
            cir.setReturnValue((Object)SitManager.dismount(self, pPassenger));
        }
    }
}

