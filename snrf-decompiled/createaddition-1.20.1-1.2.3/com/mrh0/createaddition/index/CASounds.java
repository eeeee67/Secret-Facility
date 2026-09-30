/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraftforge.eventbus.api.IEventBus
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package com.mrh0.createaddition.index;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class CASounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create((IForgeRegistry)ForgeRegistries.SOUND_EVENTS, (String)"createaddition");
    public static final RegistryObject<SoundEvent> ELECTRIC_MOTOR_BUZZ = CASounds.registerSoundEvent("electric_motor_buzz");
    public static final RegistryObject<SoundEvent> TESLA_COIL = CASounds.registerSoundEvent("tesla_coil");
    public static final RegistryObject<SoundEvent> ELECTRIC_CHARGE = CASounds.registerSoundEvent("electric_charge");
    public static final RegistryObject<SoundEvent> LOUD_ZAP = CASounds.registerSoundEvent("loud_zap");
    public static final RegistryObject<SoundEvent> LITTLE_ZAP = CASounds.registerSoundEvent("little_zap");

    private static RegistryObject<SoundEvent> registerSoundEvent(String name) {
        ResourceLocation id = new ResourceLocation("createaddition", name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.m_262824_((ResourceLocation)id));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}

