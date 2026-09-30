/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 *  net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent
 */
package com.railwayteam.railways.util.forge;

import com.railwayteam.railways.util.RegistrationListening;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
public class RegistrationListeningImpl {
    private static final Set<RegistrationListening.Listener<?>> listeners = new HashSet();

    public static <T> void addListener(RegistrationListening.Listener<T> listener) {
        listeners.add(listener);
    }

    @SubscribeEvent
    public static void afterRegistration(InterModEnqueueEvent event) {
        event.enqueueWork(() -> listeners.forEach(RegistrationListeningImpl::handle));
    }

    private static <T> void handle(RegistrationListening.Listener<T> listener) {
        ResourceLocation id = listener.id();
        Object obj = listener.registry().m_7745_(id);
        if (obj != null) {
            listener.onRegister(obj);
        }
    }
}

