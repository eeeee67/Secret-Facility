/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.color.block.BlockColor
 *  net.minecraft.client.color.item.ItemColor
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Block
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.TickEvent$Phase
 *  net.minecraftforge.eventbus.api.IEventBus
 *  org.jetbrains.annotations.Nullable
 */
package snownee.kiwi.util;

import com.google.common.base.Preconditions;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import org.jetbrains.annotations.Nullable;
import snownee.kiwi.util.SmartKey;

public class ClientProxy {
    public static void registerColors(Context context, List<Pair<Block, BlockColor>> blocksToAdd, List<Pair<Item, ItemColor>> itemsToAdd) {
        IEventBus modEventBus = context.modEventBus();
        if (!blocksToAdd.isEmpty()) {
            modEventBus.addListener(event -> {
                for (Pair pair : blocksToAdd) {
                    event.register((BlockColor)pair.getSecond(), new Block[]{(Block)pair.getFirst()});
                }
            });
        }
        if (!itemsToAdd.isEmpty()) {
            modEventBus.addListener(event -> {
                for (Pair pair : itemsToAdd) {
                    event.register((ItemColor)pair.getSecond(), new ItemLike[]{(ItemLike)pair.getFirst()});
                }
            });
        }
    }

    public static void pushScreen(Minecraft mc, Screen screen) {
        mc.pushGuiLayer(screen);
    }

    @Nullable
    public static Slot getSlotUnderMouse(AbstractContainerScreen<?> containerScreen) {
        return containerScreen.getSlotUnderMouse();
    }

    public static void afterRegisterSmartKey(SmartKey smartKey) {
        Preconditions.checkNotNull((Object)((Object)smartKey));
        IEventBus forgeEventBus = MinecraftForge.EVENT_BUS;
        forgeEventBus.addListener(event -> {
            if (event.phase == TickEvent.Phase.END) {
                smartKey.tick();
            }
        });
        forgeEventBus.addListener(event -> {
            if (smartKey.m_90830_(event.getButton()) && smartKey.setDownWithResult(true)) {
                event.setCanceled(true);
            }
        });
        forgeEventBus.addListener(event -> {
            if (smartKey.m_90830_(event.getButton()) && smartKey.setDownWithResult(false)) {
                event.setCanceled(true);
            }
        });
        forgeEventBus.addListener(event -> {
            if (smartKey.m_90832_(event.getKeyCode(), event.getScanCode()) && smartKey.setDownWithResult(true)) {
                event.setCanceled(true);
            }
        });
        forgeEventBus.addListener(event -> {
            if (smartKey.m_90832_(event.getKeyCode(), event.getScanCode()) && smartKey.setDownWithResult(false)) {
                event.setCanceled(true);
            }
        });
    }

    public record Context(boolean loading, IEventBus modEventBus) {
    }
}

