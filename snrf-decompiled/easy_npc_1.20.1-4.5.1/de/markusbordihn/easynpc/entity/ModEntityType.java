/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityType
 *  net.minecraftforge.event.entity.EntityAttributeCreationEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package de.markusbordihn.easynpc.entity;

import de.markusbordihn.easynpc.entity.ModEntityTypes;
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
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
public class ModEntityType {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create((IForgeRegistry)ForgeRegistries.ENTITY_TYPES, (String)"easy_npc");
    public static final RegistryObject<EntityType<CrashTestDummy>> CRASH_TEST_DUMMY = ENTITY_TYPES.register("crash_test_dummy", () -> ModEntityTypes.CRASH_TEST_DUMMY);
    public static final RegistryObject<EntityType<Humanoid>> HUMANOID = ENTITY_TYPES.register("humanoid", () -> ModEntityTypes.HUMANOID);
    public static final RegistryObject<EntityType<HumanoidSlim>> HUMANOID_SLIM = ENTITY_TYPES.register("humanoid_slim", () -> ModEntityTypes.HUMANOID_SLIM);
    public static final RegistryObject<EntityType<Allay>> ALLAY = ENTITY_TYPES.register("allay", () -> ModEntityTypes.ALLAY);
    public static final RegistryObject<EntityType<Cat>> CAT = ENTITY_TYPES.register("cat", () -> ModEntityTypes.CAT);
    public static final RegistryObject<EntityType<Chicken>> CHICKEN = ENTITY_TYPES.register("chicken", () -> ModEntityTypes.CHICKEN);
    public static final RegistryObject<EntityType<Fairy>> FAIRY = ENTITY_TYPES.register("fairy", () -> ModEntityTypes.FAIRY);
    public static final RegistryObject<EntityType<IronGolem>> IRON_GOLEM = ENTITY_TYPES.register("iron_golem", () -> ModEntityTypes.IRON_GOLEM);
    public static final RegistryObject<EntityType<Skeleton>> SKELETON = ENTITY_TYPES.register("skeleton", () -> ModEntityTypes.SKELETON);
    public static final RegistryObject<EntityType<Skeleton>> STRAY = ENTITY_TYPES.register("stray", () -> ModEntityTypes.STRAY);
    public static final RegistryObject<EntityType<Skeleton>> WITHER_SKELETON = ENTITY_TYPES.register("wither_skeleton", () -> ModEntityTypes.WITHER_SKELETON);
    public static final RegistryObject<EntityType<Villager>> VILLAGER = ENTITY_TYPES.register("villager", () -> ModEntityTypes.VILLAGER);
    public static final RegistryObject<EntityType<ZombieVillager>> ZOMBIE_VILLAGER = ENTITY_TYPES.register("zombie_villager", () -> ModEntityTypes.ZOMBIE_VILLAGER);
    public static final RegistryObject<EntityType<Zombie>> HUSK = ENTITY_TYPES.register("husk", () -> ModEntityTypes.HUSK);
    public static final RegistryObject<EntityType<Zombie>> DROWNED = ENTITY_TYPES.register("drowned", () -> ModEntityTypes.DROWNED);
    public static final RegistryObject<EntityType<Zombie>> ZOMBIE = ENTITY_TYPES.register("zombie", () -> ModEntityTypes.ZOMBIE);
    public static final RegistryObject<EntityType<Pig>> PIG = ENTITY_TYPES.register("pig", () -> ModEntityTypes.PIG);
    public static final RegistryObject<EntityType<Illager>> EVOKER = ENTITY_TYPES.register("evoker", () -> ModEntityTypes.EVOKER);
    public static final RegistryObject<EntityType<Illager>> ILLUSIONER = ENTITY_TYPES.register("illusioner", () -> ModEntityTypes.ILLUSIONER);
    public static final RegistryObject<EntityType<Illager>> PILLAGER = ENTITY_TYPES.register("pillager", () -> ModEntityTypes.PILLAGER);
    public static final RegistryObject<EntityType<Illager>> VINDICATOR = ENTITY_TYPES.register("vindicator", () -> ModEntityTypes.VINDICATOR);
    public static final RegistryObject<EntityType<Orc>> ORC = ENTITY_TYPES.register("orc", () -> ModEntityTypes.ORC);
    public static final RegistryObject<EntityType<Orc>> ORC_WARRIOR = ENTITY_TYPES.register("orc_warrior", () -> ModEntityTypes.ORC_WARRIOR);
    public static final RegistryObject<EntityType<Wolf>> WOLF = ENTITY_TYPES.register("wolf", () -> ModEntityTypes.WOLF);
    public static final RegistryObject<EntityType<Horse>> HORSE = ENTITY_TYPES.register("horse", () -> ModEntityTypes.HORSE);
    public static final RegistryObject<EntityType<Horse>> SKELETON_HORSE = ENTITY_TYPES.register("skeleton_horse", () -> ModEntityTypes.SKELETON_HORSE);
    public static final RegistryObject<EntityType<Horse>> ZOMBIE_HORSE = ENTITY_TYPES.register("zombie_horse", () -> ModEntityTypes.ZOMBIE_HORSE);

    private ModEntityType() {
    }

    @SubscribeEvent
    public static void entityAttributeCreation(EntityAttributeCreationEvent event) {
        event.put((EntityType)CRASH_TEST_DUMMY.get(), CrashTestDummy.createAttributes().m_22265_());
        event.put((EntityType)ALLAY.get(), Allay.createAttributes().m_22265_());
        event.put((EntityType)CAT.get(), Cat.createAttributes().m_22265_());
        event.put((EntityType)CHICKEN.get(), Chicken.createAttributes().m_22265_());
        event.put((EntityType)DROWNED.get(), Zombie.createAttributes().m_22265_());
        event.put((EntityType)FAIRY.get(), Fairy.createAttributes().m_22265_());
        event.put((EntityType)HUMANOID.get(), Humanoid.createAttributes().m_22265_());
        event.put((EntityType)HUMANOID_SLIM.get(), HumanoidSlim.createAttributes().m_22265_());
        event.put((EntityType)HUSK.get(), Zombie.createAttributes().m_22265_());
        event.put((EntityType)IRON_GOLEM.get(), IronGolem.createAttributes().m_22265_());
        event.put((EntityType)WITHER_SKELETON.get(), Skeleton.createAttributes().m_22265_());
        event.put((EntityType)STRAY.get(), Skeleton.createAttributes().m_22265_());
        event.put((EntityType)SKELETON.get(), Skeleton.createAttributes().m_22265_());
        event.put((EntityType)VILLAGER.get(), Villager.createAttributes().m_22265_());
        event.put((EntityType)ZOMBIE.get(), Zombie.createAttributes().m_22265_());
        event.put((EntityType)ZOMBIE_VILLAGER.get(), ZombieVillager.createAttributes().m_22265_());
        event.put((EntityType)PIG.get(), Pig.createAttributes().m_22265_());
        event.put((EntityType)EVOKER.get(), Illager.createAttributes().m_22265_());
        event.put((EntityType)ILLUSIONER.get(), Illager.createAttributes().m_22265_());
        event.put((EntityType)PILLAGER.get(), Illager.createAttributes().m_22265_());
        event.put((EntityType)VINDICATOR.get(), Illager.createAttributes().m_22265_());
        event.put((EntityType)ORC.get(), Orc.createAttributes().m_22265_());
        event.put((EntityType)ORC_WARRIOR.get(), Orc.createAttributes().m_22265_());
        event.put((EntityType)WOLF.get(), Wolf.createAttributes().m_22265_());
        event.put((EntityType)HORSE.get(), Horse.createAttributes().m_22265_());
        event.put((EntityType)SKELETON_HORSE.get(), Horse.createAttributes().m_22265_());
        event.put((EntityType)ZOMBIE_HORSE.get(), Horse.createAttributes().m_22265_());
    }
}

