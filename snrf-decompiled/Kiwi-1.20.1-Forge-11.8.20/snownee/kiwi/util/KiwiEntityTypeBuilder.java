/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.google.common.collect.ImmutableSet
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityDimensions
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityType$EntityFactory
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MobCategory
 *  net.minecraft.world.entity.SpawnPlacements$SpawnPredicate
 *  net.minecraft.world.entity.SpawnPlacements$Type
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.flag.FeatureFlag
 *  net.minecraft.world.flag.FeatureFlagSet
 *  net.minecraft.world.flag.FeatureFlags
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.levelgen.Heightmap$Types
 *  org.jetbrains.annotations.Nullable
 */
package snownee.kiwi.util;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.Heightmap;
import org.jetbrains.annotations.Nullable;

public class KiwiEntityTypeBuilder<T extends Entity> {
    private final Class<?> type;
    private EntityType.EntityFactory<T> factory;
    private MobCategory category = MobCategory.MISC;
    private ImmutableSet<Block> immuneTo = ImmutableSet.of();
    private boolean serialize = true;
    private boolean summon = true;
    private boolean fireImmune;
    private boolean canSpawnFarFromPlayer;
    private int clientTrackingRange = 5;
    private int updateInterval = 3;
    private EntityDimensions dimensions = EntityDimensions.m_20395_((float)-1.0f, (float)-1.0f);
    private FeatureFlagSet requiredFeatures = FeatureFlags.f_244377_;
    private Boolean forceTrackedVelocityUpdates;
    @Nullable
    private Supplier<AttributeSupplier.Builder> defaultAttributeBuilder;
    private SpawnPlacements.Type restrictionLocation;
    private Heightmap.Types restrictionHeightmap;
    private SpawnPlacements.SpawnPredicate<T> spawnPredicate;

    private KiwiEntityTypeBuilder(Class<?> type) {
        this.type = type;
    }

    public static <T extends Entity> KiwiEntityTypeBuilder<T> create() {
        return new KiwiEntityTypeBuilder<T>(Entity.class);
    }

    public static <T extends LivingEntity> KiwiEntityTypeBuilder<T> createLiving() {
        return new KiwiEntityTypeBuilder<T>(LivingEntity.class);
    }

    public static <T extends Entity> KiwiEntityTypeBuilder<T> createMob() {
        return new KiwiEntityTypeBuilder<T>(Mob.class);
    }

    public KiwiEntityTypeBuilder<T> spawnGroup(MobCategory group) {
        Objects.requireNonNull(group, "Spawn group cannot be null");
        this.category = group;
        return this;
    }

    public <N extends T> KiwiEntityTypeBuilder<N> entityFactory(EntityType.EntityFactory<N> factory) {
        Objects.requireNonNull(factory, "Entity Factory cannot be null");
        this.factory = factory;
        return this;
    }

    public KiwiEntityTypeBuilder<T> dimensions(EntityDimensions dimensions) {
        Objects.requireNonNull(dimensions, "Cannot set null dimensions");
        this.dimensions = dimensions;
        return this;
    }

    public KiwiEntityTypeBuilder<T> disableSummon() {
        this.summon = false;
        return this;
    }

    public KiwiEntityTypeBuilder<T> disableSaving() {
        this.serialize = false;
        return this;
    }

    public KiwiEntityTypeBuilder<T> fireImmune() {
        this.fireImmune = true;
        return this;
    }

    public KiwiEntityTypeBuilder<T> specificSpawnBlocks(Block ... blocks) {
        this.immuneTo = ImmutableSet.copyOf((Object[])blocks);
        return this;
    }

    public KiwiEntityTypeBuilder<T> spawnableFarFromPlayer() {
        this.canSpawnFarFromPlayer = true;
        return this;
    }

    public KiwiEntityTypeBuilder<T> trackRangeChunks(int i) {
        this.clientTrackingRange = i;
        return this;
    }

    public KiwiEntityTypeBuilder<T> trackedUpdateRate(int i) {
        this.updateInterval = i;
        return this;
    }

    public KiwiEntityTypeBuilder<T> requiredFeatures(FeatureFlag ... featureFlags) {
        this.requiredFeatures = FeatureFlags.f_244280_.m_245769_(featureFlags);
        return this;
    }

    public KiwiEntityTypeBuilder<T> forceTrackedVelocityUpdates(boolean forceTrackedVelocityUpdates) {
        this.forceTrackedVelocityUpdates = forceTrackedVelocityUpdates;
        return this;
    }

    public KiwiEntityTypeBuilder<T> defaultAttributes(Supplier<AttributeSupplier.Builder> defaultAttributeBuilder) {
        Objects.requireNonNull(defaultAttributeBuilder, "Cannot set null attribute builder");
        Preconditions.checkState((this.type == LivingEntity.class || this.type == Mob.class ? 1 : 0) != 0, (Object)"Only living entities can have default attributes.");
        this.defaultAttributeBuilder = defaultAttributeBuilder;
        return this;
    }

    public KiwiEntityTypeBuilder<T> spawnRestriction(SpawnPlacements.Type location, Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> spawnPredicate) {
        Preconditions.checkState((this.type == Mob.class ? 1 : 0) != 0, (Object)"Only mobs can have spawn restrictions.");
        this.restrictionLocation = Objects.requireNonNull(location, "Location cannot be null.");
        this.restrictionHeightmap = Objects.requireNonNull(heightmap, "Heightmap type cannot be null.");
        this.spawnPredicate = Objects.requireNonNull(spawnPredicate, "Spawn predicate cannot be null.");
        return this;
    }

    public EntityType<T> build() {
        return new EntityType(this.factory, this.category, this.serialize, this.summon, this.fireImmune, this.canSpawnFarFromPlayer, this.immuneTo, this.dimensions, this.clientTrackingRange, this.updateInterval, this.requiredFeatures);
    }
}

