/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.phys.Vec3
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package software.bernie.geckolib.model;

import java.util.Optional;
import java.util.function.BiConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.ApiStatus;
import software.bernie.geckolib.GeckoLibException;
import software.bernie.geckolib.cache.GeckoLibCache;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.model.CoreGeoModel;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.Animation;
import software.bernie.geckolib.core.animation.AnimationProcessor;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.molang.MolangParser;
import software.bernie.geckolib.core.object.DataTicket;
import software.bernie.geckolib.loading.object.BakedAnimations;
import software.bernie.geckolib.util.RenderUtils;

public abstract class GeoModel<T extends GeoAnimatable>
implements CoreGeoModel<T> {
    private final AnimationProcessor<T> processor = new AnimationProcessor(this);
    private BakedGeoModel currentModel = null;
    private double animTime;
    private double lastGameTickTime;
    private long lastRenderedInstance = -1L;

    public abstract ResourceLocation getModelResource(T var1);

    public abstract ResourceLocation getTextureResource(T var1);

    public abstract ResourceLocation getAnimationResource(T var1);

    public boolean crashIfBoneMissing() {
        return false;
    }

    public RenderType getRenderType(T animatable, ResourceLocation texture) {
        return RenderType.m_110458_((ResourceLocation)texture);
    }

    @Override
    public final BakedGeoModel getBakedGeoModel(String location) {
        return this.getBakedModel(new ResourceLocation(location));
    }

    public BakedGeoModel getBakedModel(ResourceLocation location) {
        BakedGeoModel model = GeckoLibCache.getBakedModels().get(location);
        if (model == null) {
            throw new GeckoLibException(location, "Unable to find model");
        }
        if (model != this.currentModel) {
            this.processor.setActiveModel(model);
            this.currentModel = model;
        }
        return this.currentModel;
    }

    @Override
    public Optional<GeoBone> getBone(String name) {
        return Optional.ofNullable((GeoBone)this.getAnimationProcessor().getBone(name));
    }

    @Override
    public Animation getAnimation(T animatable, String name) {
        ResourceLocation location = this.getAnimationResource(animatable);
        BakedAnimations bakedAnimations = GeckoLibCache.getBakedAnimations().get(location);
        if (bakedAnimations == null) {
            throw new GeckoLibException(location, "Unable to find animation.");
        }
        return bakedAnimations.getAnimation(name);
    }

    @Override
    public AnimationProcessor<T> getAnimationProcessor() {
        return this.processor;
    }

    public void addAdditionalStateData(T animatable, long instanceId, BiConsumer<DataTicket<T>, T> dataConsumer) {
    }

    @Override
    @ApiStatus.Internal
    public void handleAnimations(T animatable, long instanceId, AnimationState<T> animationState) {
        boolean isReRender;
        Minecraft mc = Minecraft.m_91087_();
        AnimatableManager animatableManager = animatable.getAnimatableInstanceCache().getManagerForId(instanceId);
        Double currentTick = animationState.getData(DataTickets.TICK);
        if (currentTick == null) {
            double d;
            if (animatable instanceof Entity) {
                Entity entity = (Entity)animatable;
                d = entity.f_19797_;
            } else {
                d = RenderUtils.getCurrentTick();
            }
            currentTick = d;
        }
        if (animatableManager.getFirstTickTime() == -1.0) {
            animatableManager.startedAt(currentTick + (double)mc.m_91296_());
        }
        double currentFrameTime = animatable instanceof Entity ? currentTick + (double)mc.m_91296_() : currentTick - animatableManager.getFirstTickTime();
        boolean bl = isReRender = !animatableManager.isFirstTick() && currentFrameTime == animatableManager.getLastUpdateTime();
        if (isReRender && instanceId == this.lastRenderedInstance) {
            return;
        }
        if (!mc.m_91104_() || animatable.shouldPlayAnimsWhileGamePaused()) {
            animatableManager.updatedAt(currentFrameTime);
            double lastUpdateTime = animatableManager.getLastUpdateTime();
            this.animTime += lastUpdateTime - this.lastGameTickTime;
            this.lastGameTickTime = lastUpdateTime;
        }
        animationState.animationTick = this.animTime;
        this.lastRenderedInstance = instanceId;
        AnimationProcessor<T> processor = this.getAnimationProcessor();
        processor.preAnimationSetup(animationState.getAnimatable(), this.animTime);
        if (!processor.getRegisteredBones().isEmpty()) {
            processor.tickAnimation(animatable, this, animatableManager, this.animTime, animationState, this.crashIfBoneMissing());
        }
        this.setCustomAnimations(animatable, instanceId, animationState);
    }

    @Override
    public void applyMolangQueries(T animatable, double animTime) {
        MolangParser parser = MolangParser.INSTANCE;
        Minecraft mc = Minecraft.m_91087_();
        parser.setMemoizedValue("query.life_time", () -> animTime / 20.0);
        parser.setMemoizedValue("query.actor_count", () -> ((ClientLevel)mc.f_91073_).m_104813_());
        parser.setMemoizedValue("query.time_of_day", () -> (float)mc.f_91073_.m_46468_() / 24000.0f);
        parser.setMemoizedValue("query.moon_phase", () -> ((ClientLevel)mc.f_91073_).m_46941_());
        if (animatable instanceof Entity) {
            Entity entity = (Entity)animatable;
            parser.setMemoizedValue("query.distance_from_camera", () -> mc.f_91063_.m_109153_().m_90583_().m_82554_(entity.m_20182_()));
            parser.setMemoizedValue("query.is_on_ground", () -> RenderUtils.booleanToFloat(entity.m_20096_()));
            parser.setMemoizedValue("query.is_in_water", () -> RenderUtils.booleanToFloat(entity.m_20069_()));
            parser.setMemoizedValue("query.is_in_water_or_rain", () -> RenderUtils.booleanToFloat(entity.m_20071_()));
            if (entity instanceof LivingEntity) {
                LivingEntity livingEntity = (LivingEntity)entity;
                parser.setMemoizedValue("query.health", () -> ((LivingEntity)livingEntity).m_21223_());
                parser.setMemoizedValue("query.max_health", () -> ((LivingEntity)livingEntity).m_21233_());
                parser.setMemoizedValue("query.is_on_fire", () -> RenderUtils.booleanToFloat(livingEntity.m_6060_()));
                parser.setMemoizedValue("query.ground_speed", () -> {
                    Vec3 velocity = livingEntity.m_20184_();
                    return Mth.m_14116_((float)((float)(velocity.f_82479_ * velocity.f_82479_ + velocity.f_82481_ * velocity.f_82481_)));
                });
                parser.setMemoizedValue("query.yaw_speed", () -> livingEntity.m_5675_((float)animTime - livingEntity.m_5675_((float)animTime - 0.1f)));
            }
        }
    }
}

