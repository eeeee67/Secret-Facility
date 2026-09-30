/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.AgeableMob
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$MoveFunction
 *  net.minecraft.world.entity.EntityDimensions
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Pose
 *  net.minecraft.world.entity.animal.Animal
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 */
package software.bernie.example.entity;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.constant.DefaultAnimations;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.util.GeckoLibUtil;

public class RaceCarEntity
extends Animal
implements GeoEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public RaceCarEntity(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    public InteractionResult m_6071_(Player player, InteractionHand hand) {
        if (!this.m_20160_()) {
            player.m_20329_((Entity)this);
            return super.m_6071_(player, hand);
        }
        return super.m_6071_(player, hand);
    }

    protected void m_7355_(BlockPos pos, BlockState block) {
    }

    public void m_7023_(Vec3 pos) {
        if (this.m_6084_() && this.m_20160_()) {
            LivingEntity passenger = this.m_6688_();
            this.f_19859_ = this.m_146908_();
            this.f_19860_ = this.m_146909_();
            this.m_146922_(passenger.m_146908_());
            this.m_146926_(passenger.m_146909_() * 0.5f);
            this.m_19915_(this.m_146908_(), this.m_146909_());
            this.f_20885_ = this.f_20883_ = this.m_146908_();
            float x = passenger.f_20900_ * 0.5f;
            float z = passenger.f_20902_;
            if (z <= 0.0f) {
                z *= 0.25f;
            }
            this.m_7910_(0.3f);
            super.m_7023_(new Vec3((double)x, pos.f_82480_, (double)z));
        }
    }

    @Nullable
    public LivingEntity m_6688_() {
        LivingEntity entity;
        Entity entity2 = this.m_146895_();
        return entity2 instanceof LivingEntity ? (entity = (LivingEntity)entity2) : null;
    }

    public boolean m_6109_() {
        return true;
    }

    public void m_19956_(Entity entity, Entity.MoveFunction moveFunction) {
        if (entity instanceof LivingEntity) {
            LivingEntity passenger = (LivingEntity)entity;
            moveFunction.m_20372_(entity, this.m_20185_(), this.m_20186_() - (double)0.1f, this.m_20189_());
            this.f_19860_ = passenger.f_19860_;
        }
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<RaceCarEntity>(this, "controller", 2, state -> {
            if (state.isMoving() && this.m_6688_() != null) {
                return state.setAndContinue(DefaultAnimations.DRIVE);
            }
            return state.setAndContinue(DefaultAnimations.IDLE);
        }).setSoundKeyframeHandler(event -> {}));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    public AgeableMob m_142606_(ServerLevel world, AgeableMob entity) {
        return null;
    }

    protected float m_6431_(Pose pose, EntityDimensions dimensions) {
        return 0.5f;
    }
}

