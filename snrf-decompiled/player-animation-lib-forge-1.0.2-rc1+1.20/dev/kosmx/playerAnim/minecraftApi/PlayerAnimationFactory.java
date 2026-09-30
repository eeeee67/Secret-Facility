/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.resources.ResourceLocation
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package dev.kosmx.playerAnim.minecraftApi;

import dev.kosmx.playerAnim.api.layered.AnimationStack;
import dev.kosmx.playerAnim.api.layered.IAnimation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface PlayerAnimationFactory {
    public static final FactoryHolder ANIMATION_DATA_FACTORY = new FactoryHolder();

    @Nullable
    public IAnimation invoke(@NotNull AbstractClientPlayer var1);

    public static class FactoryHolder {
        private static final List<Function<AbstractClientPlayer, DataHolder>> factories = new ArrayList<Function<AbstractClientPlayer, DataHolder>>();

        private FactoryHolder() {
        }

        public void registerFactory(@Nullable ResourceLocation id, int priority, @NotNull PlayerAnimationFactory factory) {
            factories.add(player -> Optional.ofNullable(factory.invoke((AbstractClientPlayer)player)).map(animation -> new DataHolder(id, priority, (IAnimation)animation)).orElse(null));
        }

        @ApiStatus.Internal
        public void prepareAnimations(AbstractClientPlayer player, AnimationStack playerStack, Map<ResourceLocation, IAnimation> animationMap) {
            for (Function<AbstractClientPlayer, DataHolder> factory : factories) {
                DataHolder dataHolder = factory.apply(player);
                if (dataHolder == null) continue;
                playerStack.addAnimLayer(dataHolder.priority(), dataHolder.animation());
                if (dataHolder.id() == null) continue;
                animationMap.put(dataHolder.id(), dataHolder.animation());
            }
        }

        @ApiStatus.Internal
        private record DataHolder(@Nullable ResourceLocation id, int priority, @NotNull IAnimation animation) {
        }
    }
}

