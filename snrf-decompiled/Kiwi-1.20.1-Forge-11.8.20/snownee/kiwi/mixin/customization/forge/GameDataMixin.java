/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.registries.GameData
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package snownee.kiwi.mixin.customization.forge;

import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.GameData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import snownee.kiwi.customization.CustomizationHooks;
import snownee.kiwi.customization.CustomizationRegistries;

@Mixin(value={GameData.class}, remap=false)
public class GameDataMixin {
    @Inject(method={"postRegisterEvents"}, at={@At(value="INVOKE", target="Ljava/lang/RuntimeException;<init>()V")})
    private static void kiwi$postRegisterEvents(CallbackInfo ci, @Local(ordinal=1) Set<ResourceLocation> ordered) {
        if (!CustomizationHooks.isEnabled()) {
            return;
        }
        List<ResourceLocation> copy = List.copyOf(ordered);
        ordered.clear();
        List<ResourceLocation> prioritized = List.of(CustomizationRegistries.BLOCK_COMPONENT_KEY.m_135782_(), CustomizationRegistries.BLOCK_TEMPLATE_KEY.m_135782_(), CustomizationRegistries.ITEM_TEMPLATE_KEY.m_135782_());
        ordered.addAll(prioritized);
        ordered.addAll(copy.stream().filter($ -> !prioritized.contains($)).toList());
    }
}

