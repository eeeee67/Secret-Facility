/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.telemetry.ClientTelemetryManager
 *  net.minecraft.client.telemetry.TelemetryEventSender
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package snownee.kiwi.mixin.client;

import net.minecraft.client.telemetry.ClientTelemetryManager;
import net.minecraft.client.telemetry.TelemetryEventSender;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import snownee.kiwi.Kiwi;
import snownee.kiwi.KiwiClientConfig;

@Mixin(value={ClientTelemetryManager.class}, priority=-114514)
public class ClientTelemetryManagerMixin {
    @Inject(method={"createEventSender"}, at={@At(value="HEAD")}, cancellable=true)
    private void kiwi$createEventSender(CallbackInfoReturnable<TelemetryEventSender> ci) {
        if (KiwiClientConfig.noMicrosoftTelemetry) {
            Kiwi.LOGGER.info("Canceling Microsoft telemetry");
            ci.setReturnValue((Object)TelemetryEventSender.f_260501_);
        }
    }
}

