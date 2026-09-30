/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.tterrag.registrate.util.entry.RegistryEntry
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 */
package com.railwayteam.railways.registry;

import com.railwayteam.railways.Railways;
import com.tterrag.registrate.util.entry.RegistryEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class CRSounds {
    public static final RegistryEntry<SoundEvent> CONDUCTOR_WHISTLE = Railways.registrate().simple("conductor_whistle", Registries.f_256840_, () -> SoundEvent.m_262824_((ResourceLocation)Railways.asResource("conductor_whistle")));
    public static final RegistryEntry<SoundEvent> HANDCAR_COGS = Railways.registrate().simple("handcar_cogs", Registries.f_256840_, () -> SoundEvent.m_262824_((ResourceLocation)Railways.asResource("handcar_cogs")));

    public static void register() {
    }
}

