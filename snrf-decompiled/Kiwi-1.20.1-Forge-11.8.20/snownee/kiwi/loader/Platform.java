/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.MinecraftServer
 *  net.minecraftforge.data.loading.DatagenModLoader
 *  net.minecraftforge.fml.ModContainer
 *  net.minecraftforge.fml.ModList
 *  net.minecraftforge.fml.loading.FMLEnvironment
 *  net.minecraftforge.fml.loading.FMLPaths
 *  net.minecraftforge.server.ServerLifecycleHooks
 *  org.apache.maven.artifact.versioning.ArtifactVersion
 */
package snownee.kiwi.loader;

import java.nio.file.Path;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.data.loading.DatagenModLoader;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.apache.maven.artifact.versioning.ArtifactVersion;
import snownee.kiwi.loader.StubMappingResolver;
import snownee.kiwi.util.resource.MappingResolver;

public class Platform {
    private Platform() {
    }

    public static boolean isModLoaded(String id) {
        return ModList.get().isLoaded(id);
    }

    public static boolean isPhysicalClient() {
        return FMLEnvironment.dist.isClient();
    }

    public static MinecraftServer getServer() {
        return ServerLifecycleHooks.getCurrentServer();
    }

    public static boolean isProduction() {
        return FMLEnvironment.production;
    }

    public static boolean isDataGen() {
        return DatagenModLoader.isRunningDataGen();
    }

    public static Path getConfigDir() {
        return FMLPaths.CONFIGDIR.get();
    }

    public static int getVersionNumber(String id) {
        ModContainer container = (ModContainer)ModList.get().getModContainerById(id).orElseThrow();
        ArtifactVersion version = container.getModInfo().getVersion();
        List<Integer> versions = List.of(Integer.valueOf(version.getMajorVersion()), Integer.valueOf(version.getMinorVersion()), Integer.valueOf(version.getIncrementalVersion()));
        int result = 0;
        for (int i : versions) {
            int group = Math.min(i, 99);
            result = result * 100 + group;
        }
        return result;
    }

    public static Type getPlatform() {
        return Type.Forge;
    }

    public static Type getPlatformSeries() {
        return Type.Forge;
    }

    public static MappingResolver newMappingResolver() {
        return new StubMappingResolver();
    }

    public static enum Type {
        Vanilla,
        Fabric,
        Quilt,
        Forge,
        NeoForge,
        Unknown;

    }
}

