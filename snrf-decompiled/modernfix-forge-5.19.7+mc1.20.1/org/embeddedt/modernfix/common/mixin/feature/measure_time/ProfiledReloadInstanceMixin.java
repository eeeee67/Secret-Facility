/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.packs.resources.PreparableReloadListener
 *  net.minecraft.server.packs.resources.ProfiledReloadInstance
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyVariable
 */
package org.embeddedt.modernfix.common.mixin.feature.measure_time;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.ProfiledReloadInstance;
import org.embeddedt.modernfix.util.NamedPreparableResourceListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value={ProfiledReloadInstance.class})
public class ProfiledReloadInstanceMixin {
    @ModifyVariable(method={"<init>"}, at=@At(value="HEAD"), argsOnly=true, ordinal=0)
    private static List<PreparableReloadListener> getWrappedListeners(List<PreparableReloadListener> listeners) {
        ArrayList<PreparableReloadListener> newList = new ArrayList<PreparableReloadListener>(listeners.size());
        for (PreparableReloadListener listener : listeners) {
            newList.add(new NamedPreparableResourceListener(listener));
        }
        return newList;
    }
}

