/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cpw.mods.modlauncher.api.INameMappingService$Domain
 *  net.minecraftforge.fml.util.ObfuscationReflectionHelper
 */
package malte0811.ferritecore;

import cpw.mods.modlauncher.api.INameMappingService;
import malte0811.ferritecore.IPlatformHooks;
import net.minecraftforge.fml.util.ObfuscationReflectionHelper;

public class PlatformHooks
implements IPlatformHooks {
    @Override
    public String computeBlockstateCacheFieldName() {
        return ObfuscationReflectionHelper.remapName((INameMappingService.Domain)INameMappingService.Domain.FIELD, (String)"f_60593_");
    }
}

