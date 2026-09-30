/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package com.railwayteam.railways.multiloader;

import com.railwayteam.railways.multiloader.forge.LoaderImpl;
import dev.architectury.injectables.annotations.ExpectPlatform;
import java.util.function.Supplier;
import org.jetbrains.annotations.ApiStatus;

public enum Loader {
    FORGE,
    FABRIC;

    public static final Loader CURRENT;

    public boolean isCurrent() {
        return this == CURRENT;
    }

    public void runIfCurrent(Supplier<Runnable> run) {
        if (this.isCurrent()) {
            run.get().run();
        }
    }

    @ApiStatus.Internal
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static Loader getCurrent() {
        return LoaderImpl.getCurrent();
    }

    static {
        CURRENT = Loader.getCurrent();
    }
}

