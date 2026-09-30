/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerPlayer
 */
package snownee.kiwi.contributor.network;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import snownee.kiwi.contributor.Contributors;
import snownee.kiwi.network.KPacketTarget;
import snownee.kiwi.network.KiwiPacket;
import snownee.kiwi.network.PacketHandler;
import snownee.kiwi.util.Util;

@KiwiPacket(value="sync_cosmetic", dir=KiwiPacket.Direction.PLAY_TO_CLIENT)
public class SSyncCosmeticPacket
extends PacketHandler {
    public static SSyncCosmeticPacket I;

    @Override
    public CompletableFuture<FriendlyByteBuf> receive(Function<Runnable, CompletableFuture<FriendlyByteBuf>> executor, FriendlyByteBuf buf, ServerPlayer sender) {
        ImmutableMap.Builder builder = ImmutableMap.builder();
        int size = buf.m_130242_();
        for (int i = 0; i < size; ++i) {
            String k = buf.m_130277_();
            String v = buf.m_130277_();
            builder.put((Object)k, (Object)Util.RL(v));
        }
        return executor.apply(() -> Contributors.changeCosmetic((Map<String, ResourceLocation>)builder.build()));
    }

    public static void send(Map<String, ResourceLocation> map, ServerPlayer player, boolean except) {
        Consumer<FriendlyByteBuf> consumer = buf -> {
            buf.m_130130_(map.size());
            map.forEach((k, v) -> {
                buf.m_130070_(k);
                buf.m_130085_(v);
            });
        };
        if (except) {
            I.send(KPacketTarget.allExcept(player), consumer);
        } else {
            I.send(player, consumer);
        }
    }
}

