/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Direction
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.level.block.Block
 *  snownee.jade.api.BlockAccessor
 *  snownee.jade.api.IBlockComponentProvider
 *  snownee.jade.api.ITooltip
 *  snownee.jade.api.IWailaClientRegistration
 *  snownee.jade.api.IWailaPlugin
 *  snownee.jade.api.WailaPlugin
 *  snownee.jade.api.config.IPluginConfig
 */
package snownee.kiwi.customization.compat.jade;

import java.util.List;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;
import snownee.jade.api.config.IPluginConfig;
import snownee.kiwi.Kiwi;
import snownee.kiwi.customization.placement.PlaceSlot;
import snownee.kiwi.loader.Platform;

@WailaPlugin
public class JadeCompat
implements IWailaPlugin {
    public void registerClient(IWailaClientRegistration registration) {
        if (!Platform.isProduction()) {
            Kiwi.LOGGER.info("Registering debug Jade plugin");
            registration.registerBlockComponent((IBlockComponentProvider)new DebugProvider(), Block.class);
        }
    }

    public static class DebugProvider
    implements IBlockComponentProvider {
        public static final ResourceLocation ID = Kiwi.id("debug_placement_system");

        public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
            Direction side = accessor.getSide();
            List<List> slots = PlaceSlot.find(accessor.getBlockState(), side).stream().map(PlaceSlot::tagList).toList();
            if (slots.isEmpty()) {
                return;
            }
            for (List slot : slots) {
                tooltip.add((Component)Component.m_237113_((String)String.join((CharSequence)", ", slot)));
            }
        }

        public ResourceLocation getUid() {
            return ID;
        }

        public boolean isRequired() {
            return true;
        }
    }
}

