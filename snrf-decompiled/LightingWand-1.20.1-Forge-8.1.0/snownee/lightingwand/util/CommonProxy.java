/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientGamePacketListener
 *  net.minecraft.world.entity.Entity
 *  net.minecraftforge.common.crafting.CraftingHelper
 *  net.minecraftforge.common.crafting.conditions.IConditionSerializer
 *  net.minecraftforge.fml.common.Mod
 *  net.minecraftforge.network.NetworkHooks
 *  snownee.kiwi.loader.Platform
 */
package snownee.lightingwand.util;

import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.conditions.IConditionSerializer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.NetworkHooks;
import snownee.kiwi.loader.Platform;
import snownee.lightingwand.LightEntity;
import snownee.lightingwand.forge.RepairRecipeCondition;
import snownee.lightingwand.util.ClientProxy;

@Mod(value="lightingwand")
public class CommonProxy {
    public static final boolean shimmerCompat = Platform.isModLoaded((String)"shimmer");

    public CommonProxy() {
        if (Platform.isPhysicalClient()) {
            ClientProxy.init();
        }
    }

    public static void postRegister() {
        CraftingHelper.register((IConditionSerializer)new RepairRecipeCondition.Serializer());
        if (Platform.isPhysicalClient()) {
            ClientProxy.postRegister();
        }
    }

    public static Packet<ClientGamePacketListener> getAddEntityPacket(LightEntity entity) {
        return NetworkHooks.getEntitySpawningPacket((Entity)entity);
    }
}

