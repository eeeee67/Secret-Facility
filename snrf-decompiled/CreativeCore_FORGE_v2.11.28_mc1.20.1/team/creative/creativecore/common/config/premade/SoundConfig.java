/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.Level
 */
package team.creative.creativecore.common.config.premade;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

public class SoundConfig {
    public ResourceLocation event;
    public float volume;
    public float pitch;

    public SoundConfig(ResourceLocation location, float volume, float pitch) {
        this.event = location;
        this.volume = volume;
        this.pitch = pitch;
    }

    public SoundConfig(ResourceLocation location) {
        this(location, 1.0f, 1.0f);
    }

    public void play(Entity entity, SoundSource category) {
        entity.m_9236_().m_6269_(null, entity, (SoundEvent)BuiltInRegistries.f_256894_.m_7745_(this.event), category, this.volume, this.pitch);
    }

    public void play(Level level, double x, double y, double z, SoundSource category) {
        level.m_6263_(null, x, y, z, (SoundEvent)BuiltInRegistries.f_256894_.m_7745_(this.event), category, this.volume, this.pitch);
    }

    public boolean equals(Object obj) {
        if (obj instanceof SoundConfig) {
            SoundConfig sound = (SoundConfig)obj;
            return sound.event.equals((Object)this.event) && sound.volume == this.volume && sound.pitch == this.pitch;
        }
        return super.equals(obj);
    }
}

