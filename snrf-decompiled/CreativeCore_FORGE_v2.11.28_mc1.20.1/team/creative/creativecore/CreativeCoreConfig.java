/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.GameType
 */
package team.creative.creativecore;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import team.creative.creativecore.common.config.api.CreativeConfig;
import team.creative.creativecore.common.config.group.Usergroup;
import team.creative.creativecore.common.config.premade.NamedList;
import team.creative.creativecore.common.config.sync.ConfigSynchronization;
import team.creative.creativecore.common.util.player.PlayerSelector;

public class CreativeCoreConfig {
    @CreativeConfig(name="use-stencil", type=ConfigSynchronization.CLIENT)
    public boolean useStencil = true;
    @CreativeConfig(name="use-optifine-compat", type=ConfigSynchronization.CLIENT)
    public boolean useOptifineCompat = true;
    @CreativeConfig(type=ConfigSynchronization.CLIENT)
    public List<ColorPalette> palette = List.of(new ColorPalette("basic", -1, -16777216, -65536, -16711936, -16776961));
    @CreativeConfig
    public NamedList<Usergroup> usergroups = new NamedList();

    public CreativeCoreConfig() {
        this.usergroups.put("creative", new Usergroup(new PlayerSelector.PlayerSelectorGamemode(GameType.CREATIVE)));
        this.usergroups.put("survival", new Usergroup(new PlayerSelector.PlayerSelectorGamemode(GameType.SURVIVAL)));
        this.usergroups.put("adventure", new Usergroup(new PlayerSelector.PlayerSelectorGamemode(GameType.ADVENTURE)));
    }

    public boolean is(Player player, String usergroup) {
        if (player == null) {
            return false;
        }
        Usergroup group = (Usergroup)this.usergroups.get(usergroup);
        if (group != null) {
            return group.is(player);
        }
        return false;
    }

    public static class ColorPalette {
        @CreativeConfig
        public String name = "";
        @CreativeConfig
        public List<Integer> colors = new ArrayList<Integer>();

        public ColorPalette() {
        }

        public ColorPalette(String name, int ... colors) {
            this.name = name;
            for (int i = 0; i < colors.length; ++i) {
                this.colors.add(colors[i]);
            }
        }
    }
}

