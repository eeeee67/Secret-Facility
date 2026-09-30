/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.FilePackResources
 *  net.minecraft.server.packs.PackType
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package team.creative.creativecore.mixin;

import java.util.zip.ZipFile;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.FilePackResources;
import net.minecraft.server.packs.PackType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={FilePackResources.class})
public interface FilePackResourcesAccessor {
    @Invoker
    public static String callGetPathFromLocation(PackType type, ResourceLocation location) {
        throw new UnsupportedOperationException();
    }

    @Accessor
    public ZipFile getZipFile();
}

