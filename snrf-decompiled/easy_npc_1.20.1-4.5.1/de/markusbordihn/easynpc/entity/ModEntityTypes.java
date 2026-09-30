/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityType$Builder
 *  net.minecraft.world.entity.MobCategory
 *  net.minecraft.world.entity.PathfinderMob
 */
package de.markusbordihn.easynpc.entity;

import de.markusbordihn.easynpc.entity.easynpc.npc.Allay;
import de.markusbordihn.easynpc.entity.easynpc.npc.Cat;
import de.markusbordihn.easynpc.entity.easynpc.npc.Chicken;
import de.markusbordihn.easynpc.entity.easynpc.npc.CrashTestDummy;
import de.markusbordihn.easynpc.entity.easynpc.npc.Fairy;
import de.markusbordihn.easynpc.entity.easynpc.npc.Horse;
import de.markusbordihn.easynpc.entity.easynpc.npc.Humanoid;
import de.markusbordihn.easynpc.entity.easynpc.npc.HumanoidSlim;
import de.markusbordihn.easynpc.entity.easynpc.npc.Illager;
import de.markusbordihn.easynpc.entity.easynpc.npc.IronGolem;
import de.markusbordihn.easynpc.entity.easynpc.npc.Orc;
import de.markusbordihn.easynpc.entity.easynpc.npc.Pig;
import de.markusbordihn.easynpc.entity.easynpc.npc.Skeleton;
import de.markusbordihn.easynpc.entity.easynpc.npc.Villager;
import de.markusbordihn.easynpc.entity.easynpc.npc.Wolf;
import de.markusbordihn.easynpc.entity.easynpc.npc.Zombie;
import de.markusbordihn.easynpc.entity.easynpc.npc.ZombieVillager;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.PathfinderMob;

public class ModEntityTypes {
    public static final int CLIENT_TRACKING_RANGE = 12;
    public static final float HUMANOID_SIZE_WIDTH = 0.6f;
    public static final float HUMANOID_SIZE_HEIGHT = 1.96f;
    public static final MobCategory CATEGORY = MobCategory.MISC;
    public static final EntityType<CrashTestDummy> CRASH_TEST_DUMMY = EntityType.Builder.m_20704_(CrashTestDummy::new, (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("crash_test_dummy");
    public static final EntityType<Allay> ALLAY = EntityType.Builder.m_20704_(Allay::new, (MobCategory)CATEGORY).m_20699_(0.6f, 0.9f).m_20702_(12).m_20712_("allay");
    public static final EntityType<Humanoid> HUMANOID = EntityType.Builder.m_20704_(Humanoid::new, (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("humanoid");
    public static final EntityType<HumanoidSlim> HUMANOID_SLIM = EntityType.Builder.m_20704_(HumanoidSlim::new, (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("humanoid_slim");
    public static final EntityType<Cat> CAT = EntityType.Builder.m_20704_(Cat::new, (MobCategory)CATEGORY).m_20699_(0.6f, 0.6f).m_20702_(12).m_20712_("cat");
    public static final EntityType<Chicken> CHICKEN = EntityType.Builder.m_20704_(Chicken::new, (MobCategory)CATEGORY).m_20699_(0.6f, 0.9f).m_20702_(12).m_20712_("chicken");
    public static final EntityType<Fairy> FAIRY = EntityType.Builder.m_20704_(Fairy::new, (MobCategory)CATEGORY).m_20699_(0.6f, 2.0f).m_20702_(12).m_20712_("fairy");
    public static final EntityType<IronGolem> IRON_GOLEM = EntityType.Builder.m_20704_(IronGolem::new, (MobCategory)CATEGORY).m_20699_(1.4f, 2.7f).m_20702_(12).m_20712_("iron_golem");
    public static final EntityType<Skeleton> SKELETON = EntityType.Builder.m_20704_(Skeleton::new, (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("skeleton");
    public static final EntityType<Skeleton> STRAY = EntityType.Builder.m_20704_((entityType, level) -> new Skeleton((EntityType<? extends PathfinderMob>)entityType, level, Skeleton.Variant.STRAY), (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("stray");
    public static final EntityType<Skeleton> WITHER_SKELETON = EntityType.Builder.m_20704_((entityType, level) -> new Skeleton((EntityType<? extends PathfinderMob>)entityType, level, Skeleton.Variant.WITHER_SKELETON), (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("wither_skeleton");
    public static final EntityType<Villager> VILLAGER = EntityType.Builder.m_20704_(Villager::new, (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("villager");
    public static final EntityType<ZombieVillager> ZOMBIE_VILLAGER = EntityType.Builder.m_20704_(ZombieVillager::new, (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("zombie_villager");
    public static final EntityType<Zombie> DROWNED = EntityType.Builder.m_20704_((entityType, level) -> new Zombie((EntityType<? extends PathfinderMob>)entityType, level, Zombie.Variant.DROWNED), (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("drowned");
    public static final EntityType<Zombie> HUSK = EntityType.Builder.m_20704_((entityType, level) -> new Zombie((EntityType<? extends PathfinderMob>)entityType, level, Zombie.Variant.HUSK), (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("husk");
    public static final EntityType<Zombie> ZOMBIE = EntityType.Builder.m_20704_(Zombie::new, (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("zombie");
    public static final EntityType<Pig> PIG = EntityType.Builder.m_20704_(Pig::new, (MobCategory)CATEGORY).m_20699_(0.9f, 0.9f).m_20702_(12).m_20712_("pig");
    public static final EntityType<Illager> EVOKER = EntityType.Builder.m_20704_((entityType, level) -> new Illager((EntityType<? extends PathfinderMob>)entityType, level, Illager.Variant.EVOKER_CROSSED_ARMS), (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("evoker");
    public static final EntityType<Illager> ILLUSIONER = EntityType.Builder.m_20704_((entityType, level) -> new Illager((EntityType<? extends PathfinderMob>)entityType, level, Illager.Variant.ILLUSIONER_CROSSED_ARMS), (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("illusioner");
    public static final EntityType<Illager> PILLAGER = EntityType.Builder.m_20704_((entityType, level) -> new Illager((EntityType<? extends PathfinderMob>)entityType, level, Illager.Variant.PILLAGER), (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("pillager");
    public static final EntityType<Illager> VINDICATOR = EntityType.Builder.m_20704_((entityType, level) -> new Illager((EntityType<? extends PathfinderMob>)entityType, level, Illager.Variant.VINDICATOR_CROSSED_ARMS), (MobCategory)CATEGORY).m_20699_(0.6f, 1.96f).m_20702_(12).m_20712_("vindicator");
    public static final EntityType<Orc> ORC = EntityType.Builder.m_20704_(Orc::new, (MobCategory)CATEGORY).m_20699_(0.6f, 1.9f).m_20702_(12).m_20712_("orc");
    public static final EntityType<Orc> ORC_WARRIOR = EntityType.Builder.m_20704_((entityType, level) -> new Orc((EntityType<? extends PathfinderMob>)entityType, level, Orc.Variant.WARRIOR), (MobCategory)CATEGORY).m_20699_(0.6f, 1.9f).m_20702_(12).m_20712_("orc_warrior");
    public static final EntityType<Wolf> WOLF = EntityType.Builder.m_20704_(Wolf::new, (MobCategory)CATEGORY).m_20699_(0.6f, 0.85f).m_20702_(12).m_20712_("wolf");
    public static final EntityType<Horse> HORSE = EntityType.Builder.m_20704_(Horse::new, (MobCategory)CATEGORY).m_20699_(1.4f, 1.6f).m_20702_(12).m_20712_("horse");
    public static final EntityType<Horse> SKELETON_HORSE = EntityType.Builder.m_20704_((entityType, level) -> new Horse((EntityType<? extends PathfinderMob>)entityType, level, Horse.Variant.SKELETON), (MobCategory)CATEGORY).m_20699_(1.4f, 1.6f).m_20702_(12).m_20712_("skeleton_horse");
    public static final EntityType<Horse> ZOMBIE_HORSE = EntityType.Builder.m_20704_((entityType, level) -> new Horse((EntityType<? extends PathfinderMob>)entityType, level, Horse.Variant.ZOMBIE), (MobCategory)CATEGORY).m_20699_(1.4f, 1.6f).m_20702_(12).m_20712_("zombie_horse");

    private ModEntityTypes() {
    }
}

