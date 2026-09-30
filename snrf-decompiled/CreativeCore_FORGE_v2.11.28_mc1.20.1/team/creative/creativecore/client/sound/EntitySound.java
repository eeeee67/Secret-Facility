/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.resources.sounds.AbstractTickableSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package team.creative.creativecore.client.sound;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class EntitySound
extends AbstractTickableSoundInstance {
    private final Entity entity;

    public EntitySound(SoundEvent event, Entity entity, float volume, float pitch, SoundSource category) {
        super(event, category, SoundInstance.m_235150_());
        this.entity = entity;
        this.f_119573_ = volume;
        this.f_119574_ = pitch;
    }

    public void m_7788_() {
        Minecraft mc = Minecraft.m_91087_();
        Entity view = mc.f_91075_;
        float partialTicks = mc.m_91296_();
        if (view == null) {
            this.m_119609_();
            return;
        }
        Vec3 viewVec = view.m_20299_(partialTicks);
        AABB bb = this.entity.m_20191_();
        if (bb.m_82390_(viewVec)) {
            this.f_119575_ = (float)viewVec.f_82479_;
            this.f_119576_ = (float)viewVec.f_82480_;
            this.f_119577_ = (float)viewVec.f_82481_;
            return;
        }
        this.f_119575_ = viewVec.f_82479_ > bb.f_82288_ ? (viewVec.f_82479_ > bb.f_82291_ ? (double)((float)bb.f_82291_) : (double)((float)viewVec.f_82479_)) : (double)((float)bb.f_82288_);
        this.f_119576_ = viewVec.f_82480_ > bb.f_82289_ ? (viewVec.f_82480_ > bb.f_82292_ ? (double)((float)bb.f_82292_) : (double)((float)viewVec.f_82480_)) : (double)((float)bb.f_82289_);
        this.f_119577_ = viewVec.f_82481_ > bb.f_82290_ ? (viewVec.f_82481_ > bb.f_82293_ ? (double)((float)bb.f_82293_) : (double)((float)viewVec.f_82481_)) : (double)((float)bb.f_82290_);
    }
}

