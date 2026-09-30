/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  net.minecraft.client.Minecraft
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.entity.player.PlayerEvent$PlayerLoggedInEvent
 *  net.minecraftforge.event.entity.player.PlayerEvent$PlayerLoggedOutEvent
 *  net.minecraftforge.eventbus.api.EventPriority
 *  net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
 */
package snownee.kiwi.contributor;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Calendar;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import snownee.kiwi.AbstractModule;
import snownee.kiwi.Kiwi;
import snownee.kiwi.KiwiClientConfig;
import snownee.kiwi.KiwiModule;
import snownee.kiwi.config.ConfigHandler;
import snownee.kiwi.config.KiwiConfigManager;
import snownee.kiwi.contributor.ContributorsClient;
import snownee.kiwi.contributor.ITierProvider;
import snownee.kiwi.contributor.client.CosmeticLayer;
import snownee.kiwi.contributor.impl.KiwiTierProvider;
import snownee.kiwi.contributor.network.CSetCosmeticPacket;
import snownee.kiwi.contributor.network.SSyncCosmeticPacket;
import snownee.kiwi.loader.Platform;
import snownee.kiwi.loader.event.InitEvent;
import snownee.kiwi.util.Util;

@KiwiModule(value="contributors")
@KiwiModule.Subscriber
public class Contributors
extends AbstractModule {
    public static final Map<String, ITierProvider> REWARD_PROVIDERS = Maps.newConcurrentMap();
    public static final Map<String, ResourceLocation> PLAYER_COSMETICS = Maps.newConcurrentMap();
    private static final Set<ResourceLocation> RENDERABLES = Sets.newLinkedHashSet();
    private static int DAY = Calendar.getInstance().get(5);

    public static boolean isContributor(String author, String playerName) {
        return REWARD_PROVIDERS.getOrDefault(author.toLowerCase(Locale.ENGLISH), ITierProvider.Empty.INSTANCE).isContributor(playerName);
    }

    public static boolean isContributor(String author, String playerName, String tier) {
        return REWARD_PROVIDERS.getOrDefault(author.toLowerCase(Locale.ENGLISH), ITierProvider.Empty.INSTANCE).isContributor(playerName, tier);
    }

    public static boolean isContributor(String author, Player player) {
        return Contributors.isContributor(author, player.m_36316_().getName());
    }

    public static boolean isContributor(String author, Player player, String tier) {
        return Contributors.isContributor(author, player.m_36316_().getName(), tier);
    }

    public static Set<ResourceLocation> getPlayerTiers(String playerName) {
        return REWARD_PROVIDERS.values().stream().flatMap(tp -> tp.getPlayerTiers(playerName).stream().map(s -> new ResourceLocation(tp.getAuthor().toLowerCase(Locale.ENGLISH), s))).collect(Collectors.toSet());
    }

    public static Set<ResourceLocation> getTiers() {
        return REWARD_PROVIDERS.values().stream().flatMap(tp -> tp.getTiers().stream().map(s -> new ResourceLocation(tp.getAuthor().toLowerCase(Locale.ENGLISH), s))).collect(Collectors.toSet());
    }

    public static void registerTierProvider(ITierProvider rewardProvider) {
        String namespace = rewardProvider.getAuthor().toLowerCase(Locale.ENGLISH);
        REWARD_PROVIDERS.put(namespace, rewardProvider);
        for (String tier : rewardProvider.getRenderableTiers()) {
            RENDERABLES.add(new ResourceLocation(namespace, tier));
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    public static void changeCosmetic() {
        ResourceLocation id = Util.RL(KiwiClientConfig.contributorCosmetic);
        if (id != null && id.m_135815_().isEmpty()) {
            id = null;
        }
        ResourceLocation cosmetic = id;
        Contributors.canPlayerUseCosmetic(Contributors.getPlayerName(), cosmetic).thenAccept(bl -> {
            if (!bl.booleanValue()) {
                ConfigHandler cfg = KiwiConfigManager.getHandler(KiwiClientConfig.class);
                KiwiClientConfig.contributorCosmetic = "";
                cfg.save();
                return;
            }
            CSetCosmeticPacket.send(cosmetic);
            if (cosmetic == null) {
                PLAYER_COSMETICS.remove(Contributors.getPlayerName());
            } else {
                PLAYER_COSMETICS.put(Contributors.getPlayerName(), cosmetic);
                Kiwi.LOGGER.info("Enabled contributor effect: {}", (Object)cosmetic);
            }
            CosmeticLayer.ALL_LAYERS.forEach(l -> l.getCache().invalidate((Object)Contributors.getPlayerName()));
        });
    }

    @OnlyIn(value=Dist.CLIENT)
    public static void changeCosmetic(Map<String, ResourceLocation> changes) {
        changes.forEach((k, v) -> {
            if (v == null) {
                PLAYER_COSMETICS.remove(k);
            } else {
                PLAYER_COSMETICS.put((String)k, (ResourceLocation)v);
            }
        });
        CosmeticLayer.ALL_LAYERS.forEach(l -> l.getCache().invalidateAll(changes.keySet()));
    }

    public static void changeCosmetic(ServerPlayer player, ResourceLocation cosmetic) {
        String playerName = player.m_36316_().getName();
        Contributors.canPlayerUseCosmetic(playerName, cosmetic).thenAccept(bl -> {
            if (bl.booleanValue()) {
                if (cosmetic == null) {
                    PLAYER_COSMETICS.remove(playerName);
                } else {
                    PLAYER_COSMETICS.put(playerName, cosmetic);
                }
                SSyncCosmeticPacket.send((Map<String, ResourceLocation>)ImmutableMap.of((Object)playerName, (Object)cosmetic), player, true);
            }
        });
    }

    public static boolean isRenderable(ResourceLocation id) {
        Contributors.refreshRenderables();
        return RENDERABLES.contains(id);
    }

    public static Set<ResourceLocation> getRenderableTiers() {
        Contributors.refreshRenderables();
        return Collections.unmodifiableSet(RENDERABLES);
    }

    private static void refreshRenderables() {
        int current = Calendar.getInstance().get(5);
        if (current != DAY) {
            DAY = current;
            RENDERABLES.clear();
            for (Map.Entry<String, ITierProvider> entry : REWARD_PROVIDERS.entrySet()) {
                String namespace = entry.getKey();
                for (String tier : entry.getValue().getRenderableTiers()) {
                    RENDERABLES.add(new ResourceLocation(namespace, tier));
                }
            }
        }
    }

    public static CompletableFuture<Boolean> canPlayerUseCosmetic(String playerName, ResourceLocation cosmetic) {
        if (cosmetic == null || cosmetic.m_135815_().isEmpty()) {
            return CompletableFuture.completedFuture(Boolean.TRUE);
        }
        if (!Contributors.isRenderable(cosmetic)) {
            return CompletableFuture.completedFuture(Boolean.FALSE);
        }
        ITierProvider provider = REWARD_PROVIDERS.getOrDefault(cosmetic.m_135827_().toLowerCase(Locale.ENGLISH), ITierProvider.Empty.INSTANCE);
        if (!provider.isContributor(playerName, cosmetic.m_135815_())) {
            if (!Platform.isPhysicalClient()) {
                return provider.refresh().thenApply($ -> provider.isContributor(playerName, cosmetic.m_135815_()));
            }
            return CompletableFuture.completedFuture(Boolean.FALSE);
        }
        return CompletableFuture.completedFuture(Boolean.TRUE);
    }

    @OnlyIn(value=Dist.CLIENT)
    private static String getPlayerName() {
        return Minecraft.m_91087_().m_91094_().m_92546_();
    }

    @Override
    protected void preInit() {
        if (Platform.isPhysicalClient()) {
            FMLJavaModLoadingContext.get().getModEventBus().addListener(ContributorsClient::addLayers);
            MinecraftForge.EVENT_BUS.register(ContributorsClient.class);
        } else {
            MinecraftForge.EVENT_BUS.addListener(EventPriority.NORMAL, false, PlayerEvent.PlayerLoggedOutEvent.class, event -> PLAYER_COSMETICS.remove(event.getEntity().m_36316_().getName()));
        }
        MinecraftForge.EVENT_BUS.addListener(EventPriority.NORMAL, false, PlayerEvent.PlayerLoggedInEvent.class, event -> {
            ServerLevel level;
            Level patt7689$temp = event.getEntity().m_9236_();
            if (patt7689$temp instanceof ServerLevel && !(level = (ServerLevel)patt7689$temp).m_7654_().m_7779_(event.getEntity().m_36316_())) {
                SSyncCosmeticPacket.send(PLAYER_COSMETICS, (ServerPlayer)event.getEntity(), false);
            }
        });
    }

    @Override
    protected void init(InitEvent event) {
        Contributors.registerTierProvider(new KiwiTierProvider());
    }
}

