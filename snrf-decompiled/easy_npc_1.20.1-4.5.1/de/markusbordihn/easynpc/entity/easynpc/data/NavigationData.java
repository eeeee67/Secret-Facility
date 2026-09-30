/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.ai.navigation.GroundPathNavigation
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 */
package de.markusbordihn.easynpc.entity.easynpc.data;

import de.markusbordihn.easynpc.data.synched.SynchedDataIndex;
import de.markusbordihn.easynpc.data.ticker.TickerType;
import de.markusbordihn.easynpc.entity.easynpc.EasyNPC;
import de.markusbordihn.easynpc.entity.easynpc.data.AttributeData;
import de.markusbordihn.easynpc.entity.easynpc.data.ObjectiveData;
import de.markusbordihn.easynpc.entity.easynpc.data.TickerData;
import java.util.EnumMap;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public interface NavigationData<T extends PathfinderMob>
extends EasyNPC<T> {
    public static final String DATA_NAVIGATION_TAG = "Navigation";
    public static final String DATA_HOME_TAG = "Home";
    public static final int TRAVEL_EVENT_TICK = 20;

    public static void registerSyncedNavigationData(EnumMap<SynchedDataIndex, EntityDataAccessor<?>> map, Class<? extends Entity> entityClass) {
        log.info("- Registering Synched Navigation Data for {}.", (Object)entityClass.getSimpleName());
        map.put(SynchedDataIndex.NAVIGATION_HOME_POSITION, SynchedEntityData.m_135353_(entityClass, (EntityDataSerializer)EntityDataSerializers.f_135038_));
    }

    default public BlockPos getHomePosition() {
        return (BlockPos)this.getSynchedEntityData(SynchedDataIndex.NAVIGATION_HOME_POSITION);
    }

    default public void setHomePosition(BlockPos blockPos) {
        this.setSynchedEntityData(SynchedDataIndex.NAVIGATION_HOME_POSITION, blockPos);
    }

    default public boolean hasHomePosition() {
        return this.getHomePosition() != null && !this.getHomePosition().equals((Object)BlockPos.f_121853_);
    }

    default public void setPosition(Vec3 pos) {
        this.getLivingEntity().m_146884_(pos);
        this.getLivingEntity().m_20219_(pos);
    }

    default public void refreshGroundNavigation() {
        GroundPathNavigation groundPathNavigation = this.getGroundPathNavigation();
        if (groundPathNavigation != null) {
            AttributeData attributeData = this.getEasyNPCAttributeData();
            if (attributeData != null && attributeData.getAttributeDataLoaded()) {
                groundPathNavigation.m_26477_(attributeData.getAttributeCanOpenDoor());
                groundPathNavigation.m_148214_(attributeData.getAttributeCanPassDoor());
                groundPathNavigation.m_7008_(attributeData.getAttributeCanFloat());
            } else {
                groundPathNavigation.m_26477_(true);
                groundPathNavigation.m_148214_(true);
                groundPathNavigation.m_7008_(true);
            }
        }
    }

    default public GroundPathNavigation getGroundPathNavigation() {
        Mob mob;
        NavigationData navigationData = this;
        if (navigationData instanceof Mob && (navigationData = (mob = (Mob)navigationData).m_21573_()) instanceof GroundPathNavigation) {
            GroundPathNavigation groundPathNavigation = (GroundPathNavigation)navigationData;
            return groundPathNavigation;
        }
        return null;
    }

    default public void defineSynchedNavigationData() {
        this.defineSynchedEntityData(SynchedDataIndex.NAVIGATION_HOME_POSITION, BlockPos.f_121853_);
    }

    default public boolean canFly() {
        return false;
    }

    default public boolean isFlying() {
        return this.canFly() && !this.getEntity().m_20096_();
    }

    default public boolean causeFallDamage() {
        return false;
    }

    default public void addAdditionalNavigationData(CompoundTag compoundTag) {
        CompoundTag navigationTag = new CompoundTag();
        if (this.hasHomePosition()) {
            navigationTag.m_128365_(DATA_HOME_TAG, (Tag)NbtUtils.m_129224_((BlockPos)this.getHomePosition()));
        }
        compoundTag.m_128365_(DATA_NAVIGATION_TAG, (Tag)navigationTag);
    }

    default public void readAdditionalNavigationData(CompoundTag compoundTag) {
        if (!compoundTag.m_128441_(DATA_NAVIGATION_TAG)) {
            return;
        }
        CompoundTag navigationTag = compoundTag.m_128469_(DATA_NAVIGATION_TAG);
        if (navigationTag.m_128441_(DATA_HOME_TAG)) {
            this.setHomePosition(NbtUtils.m_129239_((CompoundTag)navigationTag.m_128469_(DATA_HOME_TAG)));
        }
    }

    default public void handleNavigationTravelEvent(Vec3 vec3) {
        TickerData tickerData = this.getEasyNPCTickerData();
        if (tickerData.checkAndIncreaseTicker(TickerType.TRAVEL_EVENT, 20)) {
            Mob mob = this.getMob();
            Level level = this.getLevel();
            BlockState blockState = level.m_8055_(mob.m_20097_());
            mob.m_6853_(!blockState.m_60713_(Blocks.f_50016_) && !blockState.m_60713_(Blocks.f_50034_) && !blockState.m_60713_(Blocks.f_50336_) && !blockState.m_60713_(Blocks.f_50350_));
            ObjectiveData objectiveData = this.getEasyNPCObjectiveData();
            AttributeData attributeData = this.getEasyNPCAttributeData();
            if (!objectiveData.hasTravelTargetObjectives() && attributeData.getAttributeDataLoaded() && attributeData.getAttributeFreefall() && !mob.m_20096_()) {
                mob.m_6034_(mob.m_20185_(), Math.floor(mob.m_20186_() - 0.1), mob.m_20189_());
            }
            tickerData.resetTicker(TickerType.TRAVEL_EVENT);
        }
    }
}

