/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  net.minecraft.commands.arguments.EntityArgument
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.nbt.TagParser
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.server.players.ServerOpListEntry
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.GameType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package team.creative.creativecore.common.util.player;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.TagParser;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.ServerOpListEntry;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import team.creative.creativecore.CreativeCore;
import team.creative.creativecore.common.config.converation.ConfigTypeConveration;
import team.creative.creativecore.common.config.gui.GuiPlayerSelectorButton;
import team.creative.creativecore.common.config.holder.ConfigKey;
import team.creative.creativecore.common.gui.GuiControl;
import team.creative.creativecore.common.gui.GuiParent;
import team.creative.creativecore.common.util.mc.PlayerUtils;
import team.creative.creativecore.common.util.registry.NamedTypeRegistry;

public abstract class PlayerSelector {
    public static final NamedTypeRegistry<PlayerSelector> REGISTRY = new NamedTypeRegistry().addConstructorPattern(new Class[0]);

    public static PlayerSelector read(CompoundTag nbt) {
        Class<PlayerSelector> clazz = REGISTRY.get(nbt.m_128461_("id"));
        if (clazz == null) {
            throw new RuntimeException("Could not find player selector for " + nbt.m_128461_("id"));
        }
        try {
            PlayerSelector selector = clazz.getConstructor(new Class[0]).newInstance(new Object[0]);
            selector.readFromNBT(nbt);
            return selector;
        }
        catch (IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
            throw new RuntimeException("PlayerSelector type " + nbt.m_128461_("id") + " does not have an empty constructor!");
        }
    }

    public abstract boolean is(Player var1);

    public abstract void readFromNBT(CompoundTag var1);

    protected abstract void write(CompoundTag var1);

    public abstract String info();

    public CompoundTag writeToNBT(CompoundTag nbt) {
        this.write(nbt);
        nbt.m_128359_("id", REGISTRY.getId(this.getClass()));
        return nbt;
    }

    static {
        REGISTRY.register("and", PlayerSelectorAnd.class);
        REGISTRY.register("or", PlayerSelectorOr.class);
        REGISTRY.register("not", PlayerSelectorNot.class);
        REGISTRY.register("level", PlayerSelectorLevel.class);
        REGISTRY.register("mode", PlayerSelectorGamemode.class);
        REGISTRY.register("selector", PlayerSelectorCommandSelector.class);
        ConfigTypeConveration.registerSpecialType(PlayerSelector.class::isAssignableFrom, new ConfigTypeConveration.SimpleConfigTypeConveration<PlayerSelector>(){

            @Override
            public PlayerSelector readElement(PlayerSelector defaultValue, boolean loadDefault, JsonElement element) {
                if (element.isJsonPrimitive() && ((JsonPrimitive)element).isString()) {
                    try {
                        return PlayerSelector.read(TagParser.m_129359_((String)element.getAsString()));
                    }
                    catch (CommandSyntaxException e) {
                        CreativeCore.LOGGER.error((Object)e);
                    }
                }
                return defaultValue;
            }

            @Override
            public JsonElement writeElement(PlayerSelector value, PlayerSelector defaultValue, boolean saveDefault) {
                return new JsonPrimitive(value.writeToNBT(new CompoundTag()).toString());
            }

            @Override
            @OnlyIn(value=Dist.CLIENT)
            public void createControls(GuiParent parent, Class clazz) {
                parent.add((GuiControl)new GuiPlayerSelectorButton("data", new PlayerSelectorLevel(0)));
            }

            @Override
            @OnlyIn(value=Dist.CLIENT)
            public void loadValue(PlayerSelector value, GuiParent parent) {
                GuiPlayerSelectorButton button = (GuiPlayerSelectorButton)parent.get("data");
                button.set(value);
            }

            @Override
            @OnlyIn(value=Dist.CLIENT)
            protected PlayerSelector saveValue(GuiParent parent, Class clazz) {
                GuiPlayerSelectorButton button = (GuiPlayerSelectorButton)parent.get("data");
                return button.get();
            }

            @Override
            public PlayerSelector set(ConfigKey.ConfigKeyField key, PlayerSelector value) {
                return value;
            }
        });
    }

    public static class PlayerSelectorAnd
    extends PlayerSelector {
        public PlayerSelector[] selectors;

        public PlayerSelectorAnd() {
        }

        public PlayerSelectorAnd(PlayerSelector ... selector) {
            this.selectors = selector;
        }

        @Override
        public boolean is(Player player) {
            for (int i = 0; i < this.selectors.length; ++i) {
                if (this.selectors[i].is(player)) continue;
                return false;
            }
            return true;
        }

        @Override
        public void readFromNBT(CompoundTag nbt) {
            ListTag list = nbt.m_128437_("selectors", 10);
            this.selectors = new PlayerSelector[list.size()];
            for (int i = 0; i < this.selectors.length; ++i) {
                this.selectors[i] = PlayerSelector.read(list.m_128728_(i));
            }
        }

        @Override
        protected void write(CompoundTag nbt) {
            ListTag list = new ListTag();
            for (int i = 0; i < this.selectors.length; ++i) {
                list.add((Object)this.selectors[i].writeToNBT(new CompoundTag()));
            }
            nbt.m_128365_("selectors", (Tag)list);
        }

        @Override
        public String info() {
            StringBuilder text = new StringBuilder("[");
            for (int i = 0; i < this.selectors.length; ++i) {
                if (i > 0) {
                    text.append("&");
                }
                text.append(this.selectors[i].info());
            }
            return text + "]";
        }
    }

    public static class PlayerSelectorOr
    extends PlayerSelector {
        public PlayerSelector[] selectors;

        public PlayerSelectorOr() {
        }

        public PlayerSelectorOr(PlayerSelector ... selector) {
            this.selectors = selector;
        }

        @Override
        public boolean is(Player player) {
            for (int i = 0; i < this.selectors.length; ++i) {
                if (!this.selectors[i].is(player)) continue;
                return true;
            }
            return false;
        }

        @Override
        public void readFromNBT(CompoundTag nbt) {
            ListTag list = nbt.m_128437_("selectors", 10);
            this.selectors = new PlayerSelector[list.size()];
            for (int i = 0; i < this.selectors.length; ++i) {
                this.selectors[i] = PlayerSelector.read(list.m_128728_(i));
            }
        }

        @Override
        protected void write(CompoundTag nbt) {
            ListTag list = new ListTag();
            for (int i = 0; i < this.selectors.length; ++i) {
                list.add((Object)this.selectors[i].writeToNBT(new CompoundTag()));
            }
            nbt.m_128365_("selectors", (Tag)list);
        }

        @Override
        public String info() {
            StringBuilder text = new StringBuilder("[");
            for (int i = 0; i < this.selectors.length; ++i) {
                if (i > 0) {
                    text.append("|");
                }
                text.append(this.selectors[i].info());
            }
            return text + "]";
        }
    }

    public static class PlayerSelectorNot
    extends PlayerSelector {
        public PlayerSelector selector;

        public PlayerSelectorNot() {
        }

        public PlayerSelectorNot(PlayerSelector selector) {
            this.selector = selector;
        }

        @Override
        public boolean is(Player player) {
            return !this.selector.is(player);
        }

        @Override
        public void readFromNBT(CompoundTag nbt) {
            this.selector = PlayerSelector.read(nbt.m_128469_("child"));
        }

        @Override
        protected void write(CompoundTag nbt) {
            nbt.m_128365_("child", (Tag)this.selector.writeToNBT(new CompoundTag()));
        }

        @Override
        public String info() {
            return "!" + this.selector.info();
        }
    }

    public static class PlayerSelectorLevel
    extends PlayerSelector {
        public int permissionLevel;

        public PlayerSelectorLevel() {
        }

        public PlayerSelectorLevel(int permissionLevel) {
            this.permissionLevel = permissionLevel;
        }

        @Override
        public boolean is(Player player) {
            if (player instanceof ServerPlayer) {
                ServerOpListEntry entry = (ServerOpListEntry)player.m_20194_().m_6846_().m_11307_().m_11388_((Object)player.m_36316_());
                if (entry != null) {
                    return entry.m_11363_() >= this.permissionLevel;
                }
                return player.m_20194_().m_7022_() >= this.permissionLevel;
            }
            return true;
        }

        @Override
        public void readFromNBT(CompoundTag nbt) {
            this.permissionLevel = nbt.m_128451_("level");
        }

        @Override
        protected void write(CompoundTag nbt) {
            nbt.m_128405_("level", this.permissionLevel);
        }

        @Override
        public String info() {
            return "level>=" + this.permissionLevel;
        }
    }

    public static class PlayerSelectorGamemode
    extends PlayerSelector {
        public GameType type;

        public PlayerSelectorGamemode() {
        }

        public PlayerSelectorGamemode(GameType type) {
            this.type = type;
        }

        @Override
        public boolean is(Player player) {
            return PlayerUtils.getGameType(player) == this.type;
        }

        @Override
        public void readFromNBT(CompoundTag nbt) {
            this.type = GameType.m_46393_((int)nbt.m_128451_("mode"));
        }

        @Override
        protected void write(CompoundTag nbt) {
            nbt.m_128405_("mode", this.type.m_46392_());
        }

        @Override
        public String info() {
            return this.type.m_46405_();
        }
    }

    public static class PlayerSelectorCommandSelector
    extends PlayerSelector {
        public String pattern;

        public PlayerSelectorCommandSelector() {
        }

        public PlayerSelectorCommandSelector(String pattern) {
            this.pattern = pattern;
        }

        @Override
        public boolean is(Player player) {
            try {
                if (player instanceof ServerPlayer) {
                    return EntityArgument.m_91470_().parse(new StringReader(this.pattern)).m_121166_(player.m_20194_().m_129893_()).contains(player);
                }
                return true;
            }
            catch (CommandSyntaxException commandSyntaxException) {
                return false;
            }
        }

        @Override
        public void readFromNBT(CompoundTag nbt) {
            this.pattern = nbt.m_128461_("pattern");
        }

        @Override
        protected void write(CompoundTag nbt) {
            nbt.m_128359_("pattern", this.pattern);
        }

        @Override
        public String info() {
            return this.pattern;
        }
    }
}

