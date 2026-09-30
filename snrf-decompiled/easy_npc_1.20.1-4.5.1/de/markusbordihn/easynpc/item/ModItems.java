/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.Rarity
 *  net.minecraft.world.level.block.Block
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package de.markusbordihn.easynpc.item;

import de.markusbordihn.easynpc.block.ModBlocks;
import de.markusbordihn.easynpc.entity.ModEntityType;
import de.markusbordihn.easynpc.item.ModSpawnEggItem;
import de.markusbordihn.easynpc.item.attack.BulletItem;
import de.markusbordihn.easynpc.item.configuration.EasyNPCPresetEmptyItem;
import de.markusbordihn.easynpc.item.configuration.EasyNPCPresetItem;
import de.markusbordihn.easynpc.item.configuration.EasyNPCWandItem;
import de.markusbordihn.easynpc.item.configuration.MoveEasyNPCItem;
import java.util.function.Supplier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create((IForgeRegistry)ForgeRegistries.ITEMS, (String)"easy_npc");
    public static final RegistryObject<Item> EASY_NPC_WAND = ITEMS.register("easy_npc_wand", () -> new EasyNPCWandItem(new Item.Properties()));
    public static final RegistryObject<Item> MOVE_EASY_NPC = ITEMS.register("move_easy_npc", () -> new MoveEasyNPCItem(new Item.Properties()));
    public static final RegistryObject<Item> EASY_NPC_PRESET_ITEM = ITEMS.register("easy_npc_preset", () -> new EasyNPCPresetItem(new Item.Properties()));
    public static final RegistryObject<Item> EASY_NPC_PRESET_EMPTY_ITEM = ITEMS.register("easy_npc_preset_empty", () -> new EasyNPCPresetEmptyItem(new Item.Properties()));
    public static final RegistryObject<Item> EASY_NPC_SPAWNER = ITEMS.register("easy_npc_spawner", () -> new BlockItem((Block)ModBlocks.EASY_NPC_SPAWNER.get(), new Item.Properties()));
    public static final RegistryObject<Item> BULLET_ITEM = ITEMS.register("bullet", () -> new BulletItem(new Item.Properties()));
    public static final RegistryObject<Item> ALLAY_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("allay", ModEntityType.ALLAY);
    public static final RegistryObject<Item> CAT_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("cat", ModEntityType.CAT);
    public static final RegistryObject<Item> CHICKEN_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("chicken", ModEntityType.CHICKEN);
    public static final RegistryObject<Item> FAIRY_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("fairy", ModEntityType.FAIRY);
    public static final RegistryObject<Item> HUMANOID_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("humanoid", ModEntityType.HUMANOID);
    public static final RegistryObject<Item> HUMANOID_SLIM_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("humanoid_slim", ModEntityType.HUMANOID_SLIM);
    public static final RegistryObject<Item> IRON_GOLEM_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("iron_golem", ModEntityType.IRON_GOLEM);
    public static final RegistryObject<Item> SKELETON_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("skeleton", ModEntityType.SKELETON);
    public static final RegistryObject<Item> VILLAGER_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("villager", ModEntityType.VILLAGER);
    public static final RegistryObject<Item> DROWNED_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("drowned", ModEntityType.DROWNED);
    public static final RegistryObject<Item> HUSK_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("husk", ModEntityType.HUSK);
    public static final RegistryObject<Item> WITHER_SKELETON_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("wither_skeleton", ModEntityType.WITHER_SKELETON);
    public static final RegistryObject<Item> STRAY_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("stray", ModEntityType.STRAY);
    public static final RegistryObject<Item> ZOMBIE_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("zombie", ModEntityType.ZOMBIE);
    public static final RegistryObject<Item> ZOMBIE_VILLAGER_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("zombie_villager", ModEntityType.ZOMBIE_VILLAGER);
    public static final RegistryObject<Item> PIG_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("pig", ModEntityType.PIG);
    public static final RegistryObject<Item> EVOKER_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("evoker", ModEntityType.EVOKER);
    public static final RegistryObject<Item> ILLUSIONER_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("illusioner", ModEntityType.ILLUSIONER);
    public static final RegistryObject<Item> PILLAGER_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("pillager", ModEntityType.PILLAGER);
    public static final RegistryObject<Item> VINDICATOR_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("vindicator", ModEntityType.VINDICATOR);
    public static final RegistryObject<Item> ORC_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("orc", ModEntityType.ORC);
    public static final RegistryObject<Item> ORC_WARRIOR_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("orc_warrior", ModEntityType.ORC_WARRIOR);
    public static final RegistryObject<Item> WOLF_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("wolf", ModEntityType.WOLF);
    public static final RegistryObject<Item> HORSE_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("horse", ModEntityType.HORSE);
    public static final RegistryObject<Item> SKELETON_HORSE_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("skeleton_horse", ModEntityType.SKELETON_HORSE);
    public static final RegistryObject<Item> ZOMBIE_HORSE_NPC_SPAWN_EGG = ModItems.registerSpawnEgg("zombie_horse", ModEntityType.ZOMBIE_HORSE);

    protected ModItems() {
    }

    private static RegistryObject<Item> registerSpawnEgg(String id, Supplier<? extends EntityType<? extends Mob>> entityTypeSupplier) {
        return ITEMS.register(id + "_spawn_egg", () -> new ModSpawnEggItem(entityTypeSupplier, new Item.Properties().m_41497_(Rarity.EPIC)));
    }
}

