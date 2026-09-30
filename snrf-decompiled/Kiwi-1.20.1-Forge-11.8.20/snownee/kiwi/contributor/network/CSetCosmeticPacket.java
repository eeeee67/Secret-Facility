/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerPlayer
 */
package snownee.kiwi.contributor.network;

import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import snownee.kiwi.contributor.Contributors;
import snownee.kiwi.network.KiwiPacket;
import snownee.kiwi.network.PacketHandler;
import snownee.kiwi.util.Util;

@KiwiPacket(value="set_cosmetic")
public class CSetCosmeticPacket
extends PacketHandler {
    public static CSetCosmeticPacket I;

    @Override
    public CompletableFuture<FriendlyByteBuf> receive(Function<Runnable, CompletableFuture<FriendlyByteBuf>> executor, FriendlyByteBuf buf, ServerPlayer sender) {
        ResourceLocation id = Util.RL(buf.m_130136_(Short.MAX_VALUE));
        Contributors.changeCosmetic(sender, id);
        return CompletableFuture.completedFuture(null);
    }

    public static void send(ResourceLocation cosmetic) {
        String id = cosmetic == null ? "" : cosmetic.toString();
        I.sendToServer($ -> $.m_130070_(id));
    }
}

