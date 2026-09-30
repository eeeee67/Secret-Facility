/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.PlayerModel
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package snownee.kiwi.contributor;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import snownee.kiwi.contributor.client.CosmeticLayer;

public interface ITierProvider {
    public String getAuthor();

    public Set<String> getTiers();

    public List<String> getRenderableTiers();

    public Set<String> getPlayerTiers(String var1);

    default public CompletableFuture<Void> refresh() {
        return CompletableFuture.completedFuture(null);
    }

    @OnlyIn(value=Dist.CLIENT)
    public CosmeticLayer createRenderer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> var1, String var2);

    default public boolean isContributor(String playerName) {
        return !this.getPlayerTiers(playerName).isEmpty();
    }

    default public boolean isContributor(String playerName, String tier) {
        return this.getPlayerTiers(playerName).contains(tier);
    }

    public static enum Empty implements ITierProvider
    {
        INSTANCE;


        @Override
        public String getAuthor() {
            return "";
        }

        @Override
        public Set<String> getTiers() {
            return Collections.EMPTY_SET;
        }

        @Override
        public Set<String> getPlayerTiers(String playerName) {
            return Collections.EMPTY_SET;
        }

        @Override
        public List<String> getRenderableTiers() {
            return Collections.EMPTY_LIST;
        }

        @Override
        @OnlyIn(value=Dist.CLIENT)
        public CosmeticLayer createRenderer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> entityRenderer, String tier) {
            return null;
        }
    }
}

