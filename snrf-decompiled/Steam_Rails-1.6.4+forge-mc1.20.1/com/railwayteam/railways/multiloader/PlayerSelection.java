/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.architectury.injectables.annotations.ExpectPlatform
 *  dev.architectury.injectables.annotations.ExpectPlatform$Transformed
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.block.entity.BlockEntity
 */
package com.railwayteam.railways.multiloader;

import com.railwayteam.railways.multiloader.forge.PlayerSelectionImpl;
import dev.architectury.injectables.annotations.ExpectPlatform;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;

public abstract class PlayerSelection {
    public abstract void accept(ResourceLocation var1, FriendlyByteBuf var2);

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static PlayerSelection all() {
        return PlayerSelectionImpl.all();
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static PlayerSelection allWith(Predicate<ServerPlayer> condition) {
        return PlayerSelectionImpl.allWith(condition);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static PlayerSelection of(ServerPlayer player) {
        return PlayerSelectionImpl.of(player);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static PlayerSelection tracking(Entity entity) {
        return PlayerSelectionImpl.tracking(entity);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static PlayerSelection trackingWith(Entity entity, Predicate<ServerPlayer> condition) {
        void var1_1;
        return PlayerSelectionImpl.trackingWith(entity, (Predicate<ServerPlayer>)var1_1);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static PlayerSelection tracking(BlockEntity be) {
        return PlayerSelectionImpl.tracking(be);
    }

    /*
     * WARNING - void declaration
     */
    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static PlayerSelection tracking(ServerLevel level, BlockPos pos) {
        void var1_1;
        return PlayerSelectionImpl.tracking(level, (BlockPos)var1_1);
    }

    @ExpectPlatform
    @ExpectPlatform.Transformed
    public static PlayerSelection trackingAndSelf(ServerPlayer player) {
        return PlayerSelectionImpl.trackingAndSelf(player);
    }
}

