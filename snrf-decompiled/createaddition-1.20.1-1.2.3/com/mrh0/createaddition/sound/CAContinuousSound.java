/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.sounds.AbstractTickableSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 */
package com.mrh0.createaddition.sound;

import com.mrh0.createaddition.sound.CASoundScape;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;

public class CAContinuousSound
extends AbstractTickableSoundInstance {
    private final float sharedPitch;
    private final CASoundScape soundScape;
    private final float relativeVolume;

    protected CAContinuousSound(SoundEvent event, CASoundScape soundScape, float sharedPitch, float relativeVolume) {
        super(event, SoundSource.AMBIENT, SoundInstance.m_235150_());
        this.soundScape = soundScape;
        this.sharedPitch = sharedPitch;
        this.relativeVolume = relativeVolume;
        this.f_119578_ = true;
        this.f_119579_ = 0;
        this.f_119582_ = false;
    }

    public void remove() {
        this.m_119609_();
    }

    public float m_7769_() {
        return this.soundScape.getVolume() * this.relativeVolume;
    }

    public float m_7783_() {
        return this.sharedPitch;
    }

    public double m_7772_() {
        return this.soundScape.getMeanPos().f_82479_;
    }

    public double m_7780_() {
        return this.soundScape.getMeanPos().f_82480_;
    }

    public double m_7778_() {
        return this.soundScape.getMeanPos().f_82481_;
    }

    public void m_7788_() {
    }
}

