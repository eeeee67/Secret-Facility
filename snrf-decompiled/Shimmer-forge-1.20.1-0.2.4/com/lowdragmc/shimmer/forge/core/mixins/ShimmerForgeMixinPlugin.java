/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.tree.ClassNode
 *  org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin
 *  org.spongepowered.asm.mixin.extensibility.IMixinInfo
 */
package com.lowdragmc.shimmer.forge.core.mixins;

import com.lowdragmc.shimmer.core.mixins.MixinPluginShared;
import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public class ShimmerForgeMixinPlugin
implements IMixinConfigPlugin,
MixinPluginShared {
    public void onLoad(String mixinPackage) {
    }

    public String getRefMapperConfig() {
        return null;
    }

    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (IS_OPT_LOAD) {
            return false;
        }
        if (mixinClassName.contains("com.lowdragmc.shimmer.forge.core.mixins.rubidium")) {
            return IS_RUBIDIUM_LOAD;
        }
        if (mixinClassName.contains("com.lowdragmc.shimmer.forge.core.mixins.oculus")) {
            return IS_OCULUS_LOAD;
        }
        return true;
    }

    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    public List<String> getMixins() {
        return null;
    }

    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}

