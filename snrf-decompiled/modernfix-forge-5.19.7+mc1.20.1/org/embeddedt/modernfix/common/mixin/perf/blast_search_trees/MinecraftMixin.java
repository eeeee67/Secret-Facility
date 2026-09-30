/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.recipebook.RecipeCollection
 *  net.minecraft.client.searchtree.SearchRegistry
 *  net.minecraft.client.searchtree.SearchRegistry$Key
 *  net.minecraft.client.searchtree.SearchRegistry$TreeBuilderSupplier
 *  net.minecraft.client.searchtree.SearchTree
 *  net.minecraft.world.item.ItemStack
 *  org.lwjgl.glfw.GLFW
 *  org.lwjgl.glfw.GLFWErrorCallback
 *  org.lwjgl.glfw.GLFWErrorCallbackI
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package org.embeddedt.modernfix.common.mixin.perf.blast_search_trees;

import java.util.List;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.minecraft.client.searchtree.SearchRegistry;
import net.minecraft.client.searchtree.SearchTree;
import net.minecraft.world.item.ItemStack;
import org.embeddedt.modernfix.ModernFix;
import org.embeddedt.modernfix.annotation.ClientOnlyMixin;
import org.embeddedt.modernfix.platform.ModernFixPlatformHooks;
import org.embeddedt.modernfix.searchtree.RecipeBookSearchTree;
import org.embeddedt.modernfix.searchtree.SearchTreeProviderRegistry;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWErrorCallbackI;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Minecraft.class})
@ClientOnlyMixin
public abstract class MinecraftMixin {
    @Shadow
    @Final
    private SearchRegistry f_90997_;

    @Shadow
    public abstract <T> void m_231374_(SearchRegistry.Key<T> var1, List<T> var2);

    @Inject(method={"createSearchTrees"}, at={@At(value="HEAD")}, cancellable=true)
    private void replaceSearchTrees(CallbackInfo ci) {
        SearchTreeProviderRegistry.Provider provider = SearchTreeProviderRegistry.getSearchTreeProvider();
        if (provider == null) {
            return;
        }
        ModernFix.LOGGER.info("Replacing search trees with '{}' provider", (Object)provider.getName());
        SearchRegistry.TreeBuilderSupplier nameSupplier = list -> provider.getSearchTree(false);
        SearchRegistry.TreeBuilderSupplier tagSupplier = list -> provider.getSearchTree(true);
        this.f_90997_.m_235232_(SearchRegistry.f_119941_, nameSupplier);
        this.f_90997_.m_235232_(SearchRegistry.f_119942_, tagSupplier);
        this.f_90997_.m_235232_(SearchRegistry.f_119943_, list -> new RecipeBookSearchTree((SearchTree<ItemStack>)provider.getSearchTree(false), (List<RecipeCollection>)list));
        ModernFixPlatformHooks.INSTANCE.registerCreativeSearchTrees(this.f_90997_, (SearchRegistry.TreeBuilderSupplier<ItemStack>)nameSupplier, (SearchRegistry.TreeBuilderSupplier<ItemStack>)tagSupplier, this::m_231374_);
        GLFWErrorCallback oldCb = GLFW.glfwSetErrorCallback(null);
        for (KeyMapping mapping : KeyMapping.f_90809_.values()) {
            mapping.m_90863_();
        }
        GLFW.glfwSetErrorCallback((GLFWErrorCallbackI)oldCb);
        ci.cancel();
    }
}

