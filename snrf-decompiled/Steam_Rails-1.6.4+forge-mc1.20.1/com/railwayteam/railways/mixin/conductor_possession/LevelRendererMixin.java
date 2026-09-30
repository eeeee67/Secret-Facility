/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.client.renderer.LevelRenderer
 *  net.minecraft.world.entity.Entity
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package com.railwayteam.railways.mixin.conductor_possession;

import com.railwayteam.railways.content.conductor.ConductorEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value={LevelRenderer.class}, priority=1200)
public class LevelRendererMixin {
    @Shadow
    @Final
    private Minecraft f_109461_;

    @Redirect(method={"setupRender"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;getX()D"), require=0)
    private double railways$getX(LocalPlayer instance) {
        double d;
        Entity entity = this.f_109461_.m_91288_();
        if (entity instanceof ConductorEntity) {
            ConductorEntity conductor = (ConductorEntity)entity;
            d = conductor.m_20185_();
        } else {
            d = instance.m_20185_();
        }
        return d;
    }

    @Redirect(method={"setupRender"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;getY()D"), require=0)
    private double railways$getY(LocalPlayer instance) {
        double d;
        Entity entity = this.f_109461_.m_91288_();
        if (entity instanceof ConductorEntity) {
            ConductorEntity conductor = (ConductorEntity)entity;
            d = conductor.m_20186_();
        } else {
            d = instance.m_20186_();
        }
        return d;
    }

    @Redirect(method={"setupRender"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/player/LocalPlayer;getZ()D"), require=0)
    private double railways$getZ(LocalPlayer instance) {
        double d;
        Entity entity = this.f_109461_.m_91288_();
        if (entity instanceof ConductorEntity) {
            ConductorEntity conductor = (ConductorEntity)entity;
            d = conductor.m_20189_();
        } else {
            d = instance.m_20189_();
        }
        return d;
    }
}

