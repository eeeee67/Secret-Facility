/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  mezz.jei.api.IModPlugin
 *  mezz.jei.api.JeiPlugin
 *  mezz.jei.api.runtime.IJeiRuntime
 *  mezz.jei.library.runtime.JeiRuntime
 *  net.minecraft.resources.ResourceLocation
 */
package org.embeddedt.modernfix.searchtree;

import java.util.Optional;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.runtime.IJeiRuntime;
import mezz.jei.library.runtime.JeiRuntime;
import net.minecraft.resources.ResourceLocation;

@JeiPlugin
public class JEIRuntimeCapturer
implements IModPlugin {
    private static JeiRuntime runtimeHandle = null;

    public static Optional<JeiRuntime> runtime() {
        return Optional.ofNullable(runtimeHandle);
    }

    public ResourceLocation getPluginUid() {
        return new ResourceLocation("modernfix", "capturer");
    }

    public void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
        runtimeHandle = (JeiRuntime)jeiRuntime;
    }

    public void onRuntimeUnavailable() {
        runtimeHandle = null;
    }
}

