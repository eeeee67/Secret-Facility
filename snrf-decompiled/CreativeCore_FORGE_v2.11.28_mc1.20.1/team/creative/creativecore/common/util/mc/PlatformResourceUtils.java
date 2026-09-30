/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.PackResources
 *  net.minecraft.server.packs.PackType
 *  net.minecraftforge.resource.PathPackResources
 */
package team.creative.creativecore.common.util.mc;

import java.nio.file.Path;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraftforge.resource.PathPackResources;
import team.creative.creativecore.common.util.mc.ResourceUtils;
import team.creative.creativecore.mixin.DelegatingPackResourcesAccessor;

public class PlatformResourceUtils {
    public static long length(PackType type, PackResources source, ResourceLocation location) {
        if (source instanceof DelegatingPackResourcesAccessor) {
            DelegatingPackResourcesAccessor dele = (DelegatingPackResourcesAccessor)source;
            for (PackResources pack : dele.callGetCandidatePacks(type, location)) {
                long length = ResourceUtils.length(type, pack, location);
                if (length <= 0L) continue;
                return length;
            }
        }
        return 0L;
    }

    public static Path resolvePath(PackType type, PackResources source, ResourceLocation location, List<String> parts) {
        if (source instanceof PathPackResources) {
            PathPackResources forge = (PathPackResources)source;
            Path path = forge.getSource().resolve(type.m_10305_()).resolve(location.m_135827_());
            for (String name : parts) {
                path = path.resolve(name);
            }
            return path;
        }
        return null;
    }
}

