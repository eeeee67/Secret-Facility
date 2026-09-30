/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen
 *  net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen$ItemPickerMenu
 *  net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.item.CreativeModeTab
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package snownee.kiwi.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={CreativeModeInventoryScreen.class})
public abstract class CreativeModeInventoryScreenMixin
extends EffectRenderingInventoryScreen<CreativeModeInventoryScreen.ItemPickerMenu> {
    @Shadow
    private float f_98508_;
    @Unique
    private static float persistentScrollOffs = 0.0f;
    @Unique
    private CreativeModeTab clickedTab;

    @Shadow
    protected abstract boolean m_98562_(CreativeModeTab var1, double var2, double var4);

    public CreativeModeInventoryScreenMixin(CreativeModeInventoryScreen.ItemPickerMenu menu, Inventory inventory, Component component) {
        super((AbstractContainerMenu)menu, inventory, component);
    }

    @Inject(method={"removed"}, at={@At(value="HEAD")})
    private void kiwi$saveScrollOffs(CallbackInfo ci) {
        persistentScrollOffs = this.f_98508_;
    }

    @Inject(method={"init"}, at={@At(value="TAIL")})
    private void kiwi$restoreScrollOffs(CallbackInfo ci) {
        this.f_98508_ = persistentScrollOffs;
        ((CreativeModeInventoryScreen.ItemPickerMenu)this.f_97732_).m_98642_(this.f_98508_);
    }

    @Inject(method={"mouseClicked"}, at={@At(value="HEAD")})
    private void kiwi$mouseClicked(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
        if (button == 0) {
            this.clickedTab = null;
            double x = mouseX - (double)this.f_97735_;
            double y = mouseY - (double)this.f_97736_;
            CreativeModeInventoryScreen self = (CreativeModeInventoryScreen)this;
            for (CreativeModeTab tab : self.getCurrentPage().getVisibleTabs()) {
                if (!this.m_98562_(tab, x, y)) continue;
                this.clickedTab = tab;
            }
        }
    }

    @Inject(method={"mouseReleased"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screens/inventory/CreativeModeInventoryScreen;selectTab(Lnet/minecraft/world/item/CreativeModeTab;)V")}, cancellable=true)
    private void kiwi$mouseReleased(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> ci, @Local CreativeModeTab tab) {
        if (this.clickedTab != tab) {
            ci.setReturnValue((Object)true);
        }
    }
}

