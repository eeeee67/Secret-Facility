/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  org.jetbrains.annotations.Nullable
 */
package snownee.kiwi.customization.network;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;
import snownee.kiwi.customization.duck.KPlayer;
import snownee.kiwi.network.KiwiPacket;
import snownee.kiwi.network.PacketHandler;

@KiwiPacket(value="sync_place_count", dir=KiwiPacket.Direction.PLAY_TO_CLIENT)
public class SSyncPlaceCountPacket
extends PacketHandler {
    public static SSyncPlaceCountPacket I;

    @Override
    public CompletableFuture<FriendlyByteBuf> receive(Function<Runnable, CompletableFuture<FriendlyByteBuf>> executor, FriendlyByteBuf friendlyByteBuf, @Nullable ServerPlayer serverPlayer) {
        int count = friendlyByteBuf.m_130242_();
        return executor.apply(() -> Objects.requireNonNull((KPlayer)Minecraft.m_91087_().f_91074_).kiwi$setPlaceCount(count));
    }

    public static void sync(ServerPlayer player) {
        I.send(player, (FriendlyByteBuf buf) -> buf.m_130130_(((KPlayer)player).kiwi$getPlaceCount()));
    }
}

