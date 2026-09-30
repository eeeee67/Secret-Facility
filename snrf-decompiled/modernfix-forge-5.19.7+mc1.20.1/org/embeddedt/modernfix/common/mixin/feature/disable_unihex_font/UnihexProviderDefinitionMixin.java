/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.font.GlyphProvider
 *  com.mojang.datafixers.util.Either
 *  net.minecraft.client.gui.font.CodepointMap
 *  net.minecraft.client.gui.font.providers.GlyphProviderDefinition$Loader
 *  net.minecraft.client.gui.font.providers.GlyphProviderDefinition$Reference
 *  net.minecraft.client.gui.font.providers.UnihexProvider
 *  net.minecraft.client.gui.font.providers.UnihexProvider$Definition
 *  net.minecraft.server.packs.resources.ResourceManager
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.embeddedt.modernfix.common.mixin.feature.disable_unihex_font;

import com.mojang.blaze3d.font.GlyphProvider;
import com.mojang.datafixers.util.Either;
import java.io.IOException;
import java.lang.reflect.Constructor;
import net.minecraft.client.gui.font.CodepointMap;
import net.minecraft.client.gui.font.providers.GlyphProviderDefinition;
import net.minecraft.client.gui.font.providers.UnihexProvider;
import net.minecraft.server.packs.resources.ResourceManager;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={UnihexProvider.Definition.class})
@ClientOnlyMixin
public class UnihexProviderDefinitionMixin {
    @Inject(method={"unpack"}, at={@At(value="HEAD")}, cancellable=true)
    private void disableProvider(CallbackInfoReturnable<Either<GlyphProviderDefinition.Loader, GlyphProviderDefinition.Reference>> cir) {
        cir.setReturnValue((Object)Either.left(this::mfix$loadEmpty));
    }

    private GlyphProvider mfix$loadEmpty(ResourceManager resourceManager) throws IOException {
        try {
            ModernFix.LOGGER.warn("Unihex provider is disabled, a number of Unicode characters will likely not render");
            Constructor constructor = UnihexProvider.class.getDeclaredConstructor(CodepointMap.class);
            constructor.setAccessible(true);
            return (GlyphProvider)constructor.newInstance(new CodepointMap(Object[]::new, x$0 -> new Object[x$0][]));
        }
        catch (ReflectiveOperationException e) {
            throw new IOException("Failed to create empty loader", e);
        }
    }
}

