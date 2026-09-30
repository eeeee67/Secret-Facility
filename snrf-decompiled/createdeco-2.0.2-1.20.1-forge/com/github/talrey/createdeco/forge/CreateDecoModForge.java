/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.eventbus.api.IEventBus
 *  net.minecraftforge.fml.common.Mod
 *  net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
 */
package com.github.talrey.createdeco.forge;

import com.github.talrey.createdeco.CreateDecoMod;
import com.github.talrey.createdeco.forge.CreativeTabsImpl;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(value="createdeco")
public class CreateDecoModForge {
    public CreateDecoModForge() {
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
        CreativeTabsImpl.register(eventBus);
        CreateDecoMod.REGISTRATE.registerEventListeners(eventBus);
        MinecraftForge.EVENT_BUS.register((Object)this);
        CreateDecoMod.init();
    }
}

