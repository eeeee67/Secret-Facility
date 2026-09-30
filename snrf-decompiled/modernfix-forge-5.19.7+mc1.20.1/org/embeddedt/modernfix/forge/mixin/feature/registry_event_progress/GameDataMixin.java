/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.fml.ModList
 *  net.minecraftforge.fml.ModLoader
 *  net.minecraftforge.fml.ModLoadingContext
 *  net.minecraftforge.fml.StartupMessageManager
 *  net.minecraftforge.fml.loading.progress.ProgressMeter
 *  net.minecraftforge.registries.GameData
 *  net.minecraftforge.registries.RegisterEvent
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.embeddedt.modernfix.forge.mixin.feature.registry_event_progress;

import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoader;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.StartupMessageManager;
import net.minecraftforge.fml.loading.progress.ProgressMeter;
import net.minecraftforge.registries.GameData;
import net.minecraftforge.registries.RegisterEvent;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.embeddedt.modernfix.forge.util.AsyncLoadingScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={GameData.class}, remap=false)
@ClientOnlyMixin
public class GameDataMixin {
    private static AsyncLoadingScreen mfix$asyncScreen;

    @Inject(method={"postRegisterEvents"}, at={@At(value="INVOKE", target="Ljava/util/Set;iterator()Ljava/util/Iterator;", ordinal=0)})
    private static void createAsyncScreen(CallbackInfo ci) {
        mfix$asyncScreen = new AsyncLoadingScreen();
    }

    @Inject(method={"postRegisterEvents"}, at={@At(value="INVOKE", target="Ljava/lang/RuntimeException;getSuppressed()[Ljava/lang/Throwable;", ordinal=0)})
    private static void closeAsyncScreen(CallbackInfo ci) {
        mfix$asyncScreen.close();
        mfix$asyncScreen = null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Redirect(method={"postRegisterEvents"}, at=@At(value="INVOKE", target="Lnet/minecraftforge/fml/ModLoader;postEventWrapContainerInModOrder(Lnet/minecraftforge/eventbus/api/Event;)V"))
    private static <T extends Event> void swapThreadAndPost(ModLoader loader, T event) {
        RegisterEvent registryEvent = (RegisterEvent)event;
        ProgressMeter pb = StartupMessageManager.addProgressBar((String)registryEvent.getRegistryKey().m_135782_().toString(), (int)ModList.get().size());
        try {
            loader.postEventWithWrapInModOrder(event, (mc, e) -> {
                ModLoadingContext.get().setActiveContainer(mc);
                pb.label(pb.name() + " - " + mc.getModInfo().getDisplayName());
                pb.increment();
            }, (mc, e) -> ModLoadingContext.get().setActiveContainer(null));
        }
        finally {
            pb.complete();
        }
    }
}

