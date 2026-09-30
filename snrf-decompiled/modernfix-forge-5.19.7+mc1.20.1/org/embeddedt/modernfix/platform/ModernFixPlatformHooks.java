/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  com.mojang.brigadier.CommandDispatcher
 *  net.minecraft.client.searchtree.SearchRegistry
 *  net.minecraft.client.searchtree.SearchRegistry$Key
 *  net.minecraft.client.searchtree.SearchRegistry$TreeBuilderSupplier
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.item.ItemStack
 *  org.objectweb.asm.tree.ClassNode
 */
package org.embeddedt.modernfix.platform;

import com.google.common.collect.Multimap;
import com.mojang.brigadier.CommandDispatcher;
import java.nio.file.Path;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.client.searchtree.SearchRegistry;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.embeddedt.modernfix.platform.PlatformHookLoader;
import org.objectweb.asm.tree.ClassNode;

public interface ModernFixPlatformHooks {
    public static final ModernFixPlatformHooks INSTANCE = PlatformHookLoader.findInstance();

    public boolean isClient();

    public boolean isDedicatedServer();

    public String getVersionString();

    public boolean modPresent(String var1);

    public boolean isDevEnv();

    public void injectPlatformSpecificHacks();

    public void applyASMTransformers(String var1, ClassNode var2);

    public MinecraftServer getCurrentServer();

    public boolean isEarlyLoadingNormally();

    public boolean isLoadingNormally();

    public Path getGameDirectory();

    public void sendPacket(ServerPlayer var1, Object var2);

    public Multimap<String, String> getCustomModOptions();

    public void onServerCommandRegister(Consumer<CommandDispatcher<CommandSourceStack>> var1);

    public void onLaunchComplete();

    public void registerCreativeSearchTrees(SearchRegistry var1, SearchRegistry.TreeBuilderSupplier<ItemStack> var2, SearchRegistry.TreeBuilderSupplier<ItemStack> var3, BiConsumer<SearchRegistry.Key<ItemStack>, List<ItemStack>> var4);

    public String getPlatformName();
}

