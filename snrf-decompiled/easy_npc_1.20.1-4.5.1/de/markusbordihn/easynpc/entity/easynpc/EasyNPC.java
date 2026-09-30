/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.util.profiling.ProfilerFiller
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.ai.control.LookControl
 *  net.minecraft.world.entity.ai.goal.GoalSelector
 *  net.minecraft.world.entity.monster.CrossbowAttackMob
 *  net.minecraft.world.entity.monster.RangedAttackMob
 *  net.minecraft.world.entity.npc.Npc
 *  net.minecraft.world.item.trading.Merchant
 *  net.minecraft.world.level.Level
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.entity.easynpc;

import de.markusbordihn.easynpc.data.server.ServerDataAccessor;
import de.markusbordihn.easynpc.data.synched.SynchedDataIndex;
import de.markusbordihn.easynpc.entity.EasyNPCBaseEntity;
import de.markusbordihn.easynpc.entity.easynpc.data.ActionEventData;
import de.markusbordihn.easynpc.entity.easynpc.data.AttackData;
import de.markusbordihn.easynpc.entity.easynpc.data.AttributeData;
import de.markusbordihn.easynpc.entity.easynpc.data.ConfigData;
import de.markusbordihn.easynpc.entity.easynpc.data.ConfigurationData;
import de.markusbordihn.easynpc.entity.easynpc.data.DialogData;
import de.markusbordihn.easynpc.entity.easynpc.data.GuiData;
import de.markusbordihn.easynpc.entity.easynpc.data.ModelData;
import de.markusbordihn.easynpc.entity.easynpc.data.NavigationData;
import de.markusbordihn.easynpc.entity.easynpc.data.ObjectiveData;
import de.markusbordihn.easynpc.entity.easynpc.data.OwnerData;
import de.markusbordihn.easynpc.entity.easynpc.data.PresetData;
import de.markusbordihn.easynpc.entity.easynpc.data.ProfessionData;
import de.markusbordihn.easynpc.entity.easynpc.data.RenderData;
import de.markusbordihn.easynpc.entity.easynpc.data.ScaleData;
import de.markusbordihn.easynpc.entity.easynpc.data.SkinData;
import de.markusbordihn.easynpc.entity.easynpc.data.SoundData;
import de.markusbordihn.easynpc.entity.easynpc.data.SpawnData;
import de.markusbordihn.easynpc.entity.easynpc.data.SpawnerData;
import de.markusbordihn.easynpc.entity.easynpc.data.TickerData;
import de.markusbordihn.easynpc.entity.easynpc.data.TradingData;
import de.markusbordihn.easynpc.entity.easynpc.data.VariantData;
import de.markusbordihn.easynpc.entity.easynpc.handlers.ActionHandler;
import java.util.Random;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.monster.CrossbowAttackMob;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.npc.Npc;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.level.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public interface EasyNPC<E extends PathfinderMob>
extends Npc {
    public static final Logger log = LogManager.getLogger((String)"Easy NPC");
    public static final Random randomNumber = new Random();
    public static final Class<? extends Entity> synchedEntityDataClass = EasyNPCBaseEntity.class;

    public static Class<? extends Entity> getSynchedEntityDataClass() {
        return synchedEntityDataClass;
    }

    public int getNPCDataVersion();

    public void setNPCDataVersion(int var1);

    default public LookControl getLookControl() {
        LookControl lookControl;
        EasyNPC easyNPC = this;
        if (easyNPC instanceof Mob) {
            Mob mob = (Mob)easyNPC;
            lookControl = mob.m_21563_();
        } else {
            lookControl = null;
        }
        return lookControl;
    }

    default public ActionEventData<E> getEasyNPCActionEventData() {
        ActionEventData actionEventData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof ActionEventData ? (actionEventData = (ActionEventData)easyNPC) : null;
    }

    default public AttackData<E> getEasyNPCAttackData() {
        AttackData attackData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof AttackData ? (attackData = (AttackData)easyNPC) : null;
    }

    default public AttributeData<E> getEasyNPCAttributeData() {
        AttributeData attributeData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof AttributeData ? (attributeData = (AttributeData)easyNPC) : null;
    }

    default public ConfigData<E> getEasyNPCConfigData() {
        ConfigData configData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof ConfigData ? (configData = (ConfigData)easyNPC) : null;
    }

    default public ConfigurationData<E> getEasyNPCConfigurationData() {
        ConfigurationData configurationData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof ConfigurationData ? (configurationData = (ConfigurationData)easyNPC) : null;
    }

    default public DialogData<E> getEasyNPCDialogData() {
        DialogData dialogData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof DialogData ? (dialogData = (DialogData)easyNPC) : null;
    }

    default public GuiData<E> getEasyNPCGuiData() {
        GuiData guiData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof GuiData ? (guiData = (GuiData)easyNPC) : null;
    }

    default public SkinData<E> getEasyNPCSkinData() {
        SkinData skinData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof SkinData ? (skinData = (SkinData)easyNPC) : null;
    }

    default public ModelData<E> getEasyNPCModelData() {
        ModelData modelData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof ModelData ? (modelData = (ModelData)easyNPC) : null;
    }

    default public NavigationData<E> getEasyNPCNavigationData() {
        NavigationData navigationData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof NavigationData ? (navigationData = (NavigationData)easyNPC) : null;
    }

    default public ObjectiveData<E> getEasyNPCObjectiveData() {
        ObjectiveData objectiveData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof ObjectiveData ? (objectiveData = (ObjectiveData)easyNPC) : null;
    }

    default public OwnerData<E> getEasyNPCOwnerData() {
        OwnerData ownerData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof OwnerData ? (ownerData = (OwnerData)easyNPC) : null;
    }

    default public PresetData<E> getEasyNPCPresetData() {
        PresetData presetData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof PresetData ? (presetData = (PresetData)easyNPC) : null;
    }

    default public ProfessionData<E> getEasyNPCProfessionData() {
        ProfessionData professionData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof ProfessionData ? (professionData = (ProfessionData)easyNPC) : null;
    }

    default public RenderData<E> getEasyNPCRenderData() {
        RenderData renderData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof RenderData ? (renderData = (RenderData)easyNPC) : null;
    }

    default public ScaleData<E> getEasyNPCScaleData() {
        ScaleData scaleData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof ScaleData ? (scaleData = (ScaleData)easyNPC) : null;
    }

    default public SpawnData<E> getEasyNPCSpawnData() {
        SpawnData spawnData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof SpawnData ? (spawnData = (SpawnData)easyNPC) : null;
    }

    default public SpawnerData<E> getEasyNPCSpawnerData() {
        SpawnerData spawnerData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof SpawnerData ? (spawnerData = (SpawnerData)easyNPC) : null;
    }

    default public TickerData<E> getEasyNPCTickerData() {
        TickerData tickerData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof TickerData ? (tickerData = (TickerData)easyNPC) : null;
    }

    default public TradingData<E> getEasyNPCTradingData() {
        TradingData tradingData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof TradingData ? (tradingData = (TradingData)easyNPC) : null;
    }

    default public SoundData<E> getEasyNPCSoundData() {
        SoundData soundData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof SoundData ? (soundData = (SoundData)easyNPC) : null;
    }

    default public VariantData<E> getEasyNPCVariantData() {
        VariantData variantData;
        EasyNPC easyNPC = this;
        return easyNPC instanceof VariantData ? (variantData = (VariantData)easyNPC) : null;
    }

    default public ActionHandler<E> getEasyNPCActionHandler() {
        ActionHandler actionHandler;
        EasyNPC easyNPC = this;
        return easyNPC instanceof ActionHandler ? (actionHandler = (ActionHandler)easyNPC) : null;
    }

    default public PathfinderMob getPathfinderMob() {
        PathfinderMob pathfinderMob;
        EasyNPC easyNPC = this;
        return easyNPC instanceof PathfinderMob ? (pathfinderMob = (PathfinderMob)easyNPC) : null;
    }

    default public Level getLevel() {
        Level level;
        EasyNPC easyNPC = this;
        if (easyNPC instanceof Mob) {
            Mob mob = (Mob)easyNPC;
            level = mob.m_9236_();
        } else {
            level = null;
        }
        return level;
    }

    default public ServerLevel getServerLevel() {
        ServerLevel serverLevel;
        Mob mob;
        EasyNPC easyNPC = this;
        return easyNPC instanceof Mob && (easyNPC = (mob = (Mob)easyNPC).m_9236_()) instanceof ServerLevel ? (serverLevel = (ServerLevel)easyNPC) : null;
    }

    default public boolean isClientSide() {
        return this.getLevel() != null && this.getLevel().m_5776_();
    }

    default public boolean isServerSide() {
        return !this.isClientSide();
    }

    default public LivingEntity getLivingEntity() {
        LivingEntity livingEntity;
        EasyNPC easyNPC = this;
        return easyNPC instanceof LivingEntity ? (livingEntity = (LivingEntity)easyNPC) : null;
    }

    default public Merchant getMerchant() {
        Merchant merchant;
        EasyNPC easyNPC = this;
        return easyNPC instanceof Merchant ? (merchant = (Merchant)easyNPC) : null;
    }

    default public RangedAttackMob getRangedAttackMob() {
        RangedAttackMob rangedAttackMob;
        EasyNPC easyNPC = this;
        return easyNPC instanceof RangedAttackMob ? (rangedAttackMob = (RangedAttackMob)easyNPC) : null;
    }

    default public ProfilerFiller getProfiler() {
        ProfilerFiller profilerFiller;
        EasyNPC easyNPC = this;
        if (easyNPC instanceof Mob) {
            Mob mob = (Mob)easyNPC;
            profilerFiller = mob.m_9236_().m_46473_();
        } else {
            profilerFiller = null;
        }
        return profilerFiller;
    }

    default public Entity getEntity() {
        Entity entity;
        EasyNPC easyNPC = this;
        return easyNPC instanceof Entity ? (entity = (Entity)easyNPC) : null;
    }

    default public Mob getMob() {
        Mob mob;
        EasyNPC easyNPC = this;
        return easyNPC instanceof Mob ? (mob = (Mob)easyNPC) : null;
    }

    default public UUID getUUID() {
        UUID uUID;
        EasyNPC easyNPC = this;
        if (easyNPC instanceof Entity) {
            Entity entity = (Entity)easyNPC;
            uUID = entity.m_20148_();
        } else {
            uUID = null;
        }
        return uUID;
    }

    public GoalSelector getEntityGoalSelector();

    public GoalSelector getEntityTargetSelector();

    default public CrossbowAttackMob getCrossbowAttackMob() {
        CrossbowAttackMob crossbowAttackMob;
        EasyNPC easyNPC = this;
        return easyNPC instanceof CrossbowAttackMob ? (crossbowAttackMob = (CrossbowAttackMob)easyNPC) : null;
    }

    default public Component getEasyNPCTypeName() {
        return this.getEntity().m_6095_().m_20676_();
    }

    default public String getEntityTypeId() {
        if (this.getEntity() == null) {
            return null;
        }
        EntityType entitytype = this.getEntity().m_6095_();
        ResourceLocation resourcelocation = EntityType.m_20613_((EntityType)entitytype);
        return entitytype.m_20584_() ? resourcelocation.toString() : null;
    }

    default public void handlePlayerJoin(ServerPlayer serverPlayer) {
        ObjectiveData<E> objectiveData = this.getEasyNPCObjectiveData();
        if (objectiveData != null) {
            objectiveData.onPlayerJoinUpdateObjective(serverPlayer);
        }
    }

    default public void handlePlayerLeave(ServerPlayer serverPlayer) {
        ObjectiveData<E> objectiveData = this.getEasyNPCObjectiveData();
        if (objectiveData != null) {
            objectiveData.onPlayerLeaveUpdateObjective(serverPlayer);
        }
    }

    default public void handleLivingEntityJoin(LivingEntity livingEntity) {
        ObjectiveData<E> objectiveData = this.getEasyNPCObjectiveData();
        if (objectiveData != null) {
            objectiveData.onLivingEntityJoinUpdateObjective(livingEntity);
        }
    }

    default public void handleLivingEntityLeave(LivingEntity livingEntity) {
        ObjectiveData<E> objectiveData = this.getEasyNPCObjectiveData();
        if (objectiveData != null) {
            objectiveData.onLivingEntityLeaveUpdateObjective(livingEntity);
        }
    }

    default public void handleEasyNPCJoin(EasyNPC<?> entity) {
        ObjectiveData<E> objectiveData = this.getEasyNPCObjectiveData();
        if (objectiveData != null && entity != null) {
            objectiveData.onEasyNPCJoinUpdateObjective(entity);
        }
    }

    default public void handleEasyNPCLeave(EasyNPC<?> entity) {
        ObjectiveData<E> objectiveData = this.getEasyNPCObjectiveData();
        if (objectiveData != null && entity != null) {
            objectiveData.onEasyNPCLeaveUpdateObjective(entity);
        }
    }

    default public void handleDieEvent(DamageSource damageSource) {
        ActionEventData<E> actionEventData;
        TradingData<E> tradingData = this.getEasyNPCTradingData();
        if (tradingData != null) {
            tradingData.stopTrading();
        }
        if ((actionEventData = this.getEasyNPCActionEventData()) != null) {
            actionEventData.handleActionDieEvent(damageSource);
        }
    }

    default public void handleChangeDimensionEvent(ServerLevel serverLevel) {
        TradingData<E> tradingData = this.getEasyNPCTradingData();
        if (tradingData != null) {
            tradingData.stopTrading();
        }
    }

    default public void handleHurtEvent(DamageSource damageSource, float damage) {
        ActionEventData<E> actionEventData = this.getEasyNPCActionEventData();
        if (actionEventData != null) {
            actionEventData.handleActionHurtEvent(damageSource, damage);
        }
    }

    public <T> void defineSynchedEntityData(SynchedDataIndex var1, T var2);

    public <T> void setSynchedEntityData(SynchedDataIndex var1, T var2);

    public <T> T getSynchedEntityData(SynchedDataIndex var1);

    public <T> void setServerEntityData(ServerDataAccessor<T> var1, T var2);

    public <T> T getServerEntityData(ServerDataAccessor<T> var1);

    public <T> void defineServerEntityData(ServerDataAccessor<T> var1, T var2);
}

