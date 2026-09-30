/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.Type
 *  org.objectweb.asm.tree.AnnotationNode
 *  org.spongepowered.asm.service.MixinService
 *  org.spongepowered.asm.util.Annotations
 */
package com.railwayteam.railways.util;

import com.railwayteam.railways.annotation.mixin.ConditionalMixin;
import com.railwayteam.railways.annotation.mixin.DevMixin;
import com.railwayteam.railways.compat.Mods;
import com.railwayteam.railways.mixin.CRMixinPlugin;
import com.railwayteam.railways.util.Utils;
import java.io.IOException;
import java.util.List;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;
import org.spongepowered.asm.service.MixinService;
import org.spongepowered.asm.util.Annotations;

public class ConditionalMixinManager {
    public static boolean shouldApply(String className) {
        try {
            List annotationNodes = MixinService.getService().getBytecodeProvider().getClassNode((String)className).visibleAnnotations;
            if (annotationNodes == null) {
                return true;
            }
            boolean shouldApply = true;
            for (AnnotationNode node : annotationNodes) {
                if (node.desc.equals(Type.getDescriptor(ConditionalMixin.class))) {
                    List mods = Annotations.getValue((AnnotationNode)node, (String)"mods", (boolean)true, Mods.class);
                    boolean applyIfPresent = (Boolean)Annotations.getValue((AnnotationNode)node, (String)"applyIfPresent", (Object)Boolean.TRUE);
                    boolean anyModsLoaded = ConditionalMixinManager.anyModsLoaded(mods);
                    shouldApply = anyModsLoaded == applyIfPresent;
                    CRMixinPlugin.LOGGER.debug("{} is{}being applied because the mod(s) {} are{}loaded", new Object[]{className, shouldApply ? " " : " not ", mods, anyModsLoaded ? " " : " not "});
                }
                if (!node.desc.equals(Type.getDescriptor(DevMixin.class))) continue;
                shouldApply &= Utils.isDevEnv();
            }
            return shouldApply;
        }
        catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private static boolean anyModsLoaded(List<Mods> mods) {
        for (Mods mod : mods) {
            if (!mod.isLoaded) continue;
            return true;
        }
        return false;
    }
}

