/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.world.item.CreativeModeTab
 */
package com.github.talrey.createdeco;

import com.github.talrey.createdeco.forge.CreativeTabsImpl;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.world.item.CreativeModeTab;

public class CreativeTabs {
    public static final String PROPS_KEY = "props_tab";
    public static final String BRICKS_KEY = "bricks_tab";

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static CreativeModeTab props() {
        return CreativeTabsImpl.props();
    }

    public static CreativeModeTab bricks() {
        throw new AssertionError();
    }
}

