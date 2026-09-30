/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 */
package team.creative.creativecore.common.config.premade;

import java.util.Map;
import net.minecraft.world.entity.player.Player;
import team.creative.creativecore.CreativeCore;
import team.creative.creativecore.common.config.premade.NamedList;

public class Permission<T>
extends NamedList<T> {
    private T value;

    public Permission(T defaultValue) {
        this.value = defaultValue;
        this.put("default", this.value);
    }

    public T getDefault() {
        return this.value;
    }

    public Permission<T> add(String usergroup, T value) {
        this.put(usergroup, value);
        return this;
    }

    @Override
    public T put(String key, T value) {
        if (key.equals("default")) {
            this.value = value;
        }
        return super.put(key, value);
    }

    public T get(Player player) {
        for (Map.Entry pair : this.entrySet()) {
            if (pair.getKey().equals("default") || !CreativeCore.CONFIG.is(player, pair.getKey())) continue;
            return pair.getValue();
        }
        return this.value;
    }

    @Deprecated
    public T getDirect(Object key) {
        return (T)super.get(key);
    }

    @Override
    @Deprecated
    public T get(Object key) {
        throw new UnsupportedOperationException();
    }

    @Override
    @Deprecated
    public T getOrDefault(Object key, T defaultValue) {
        throw new UnsupportedOperationException();
    }
}

