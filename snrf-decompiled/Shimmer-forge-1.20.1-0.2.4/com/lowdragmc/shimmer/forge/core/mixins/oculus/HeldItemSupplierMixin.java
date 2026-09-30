/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.player.Player
 *  org.joml.Vector3f
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.lowdragmc.shimmer.forge.core.mixins.oculus;

import com.lowdragmc.shimmer.client.light.ColorPointLight;
import com.lowdragmc.shimmer.client.light.LightManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets={"net.irisshaders.iris.uniforms.IdMapUniforms.HeldItemSupplier"}, remap=false)
public abstract class HeldItemSupplierMixin {
    @Shadow
    private int lightValue;
    @Shadow
    private Vector3f lightColor;
    @Shadow
    @Final
    private InteractionHand hand;

    @Inject(method={"update"}, at={@At(value="TAIL")})
    private void injectColoredLight(CallbackInfo ci) {
        if (this.hand != InteractionHand.MAIN_HAND) {
            return;
        }
        LocalPlayer player = Minecraft.m_91087_().f_91074_;
        if (player == null) {
            return;
        }
        ColorPointLight light = LightManager.INSTANCE.getPlayerHeldItemLight((Player)player);
        if (light != null) {
            this.lightValue = (int)light.radius;
            this.lightColor = new Vector3f(light.r, light.g, light.b);
            LightManager.INSTANCE.removePlayerLight(player.m_20148_());
        }
    }
}

