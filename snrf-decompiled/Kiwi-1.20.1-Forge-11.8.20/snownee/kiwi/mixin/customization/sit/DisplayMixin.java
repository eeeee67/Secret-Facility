/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Display
 *  net.minecraft.world.entity.Display$BlockDisplay
 *  net.minecraft.world.entity.Display$RenderState
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.level.Level
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package snownee.kiwi.mixin.customization.sit;

import java.util.Objects;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import snownee.kiwi.customization.block.behavior.SitManager;

@Mixin(value={Display.class})
public abstract class DisplayMixin
extends Entity {
    public DisplayMixin(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Inject(method={"tick"}, at={@At(value="HEAD")})
    private void kiwi$tick(CallbackInfo ci) {
        if (!this.m_9236_().f_46443_ && SitManager.isSeatEntity(this)) {
            SitManager.tick(Objects.requireNonNull((Display.BlockDisplay)EntityType.f_268573_.m_141992_((Entity)this)));
        }
    }

    @Inject(method={"renderState"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$renderState(CallbackInfoReturnable<Display.RenderState> cir) {
        if (this.m_9236_().f_46443_ && SitManager.isSeatEntity(this)) {
            cir.setReturnValue(null);
        }
    }
}

