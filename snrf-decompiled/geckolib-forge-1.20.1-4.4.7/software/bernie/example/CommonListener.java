/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.monster.Monster
 *  net.minecraftforge.event.entity.EntityAttributeCreationEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 */
package software.bernie.example;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import software.bernie.example.GeckoLibMod;
import software.bernie.example.registry.EntityRegistry;

@Mod.EventBusSubscriber(modid="geckolib", bus=Mod.EventBusSubscriber.Bus.MOD)
public final class CommonListener {
    @SubscribeEvent
    public static void registerEntityAttributes(EntityAttributeCreationEvent event) {
        if (GeckoLibMod.shouldRegisterExamples()) {
            AttributeSupplier.Builder genericAttribs = PathfinderMob.m_21552_().m_22268_(Attributes.f_22277_, 16.0).m_22268_(Attributes.f_22276_, 1.0);
            AttributeSupplier.Builder genericMovingAttribs = PathfinderMob.m_21552_().m_22268_(Attributes.f_22277_, 16.0).m_22268_(Attributes.f_22276_, 1.0).m_22268_(Attributes.f_22279_, 0.25);
            AttributeSupplier.Builder genericMonsterAttribs = Monster.m_21552_().m_22268_(Attributes.f_22277_, 16.0).m_22268_(Attributes.f_22276_, 1.0).m_22268_(Attributes.f_22279_, 0.25).m_22268_(Attributes.f_22281_, 5.0).m_22268_(Attributes.f_22282_, 0.1);
            event.put((EntityType)EntityRegistry.BIKE.get(), genericAttribs.m_22265_());
            event.put((EntityType)EntityRegistry.RACE_CAR.get(), genericAttribs.m_22265_());
            event.put((EntityType)EntityRegistry.BAT.get(), genericAttribs.m_22265_());
            event.put((EntityType)EntityRegistry.MUTANT_ZOMBIE.get(), genericAttribs.m_22265_());
            event.put((EntityType)EntityRegistry.GREMLIN.get(), genericAttribs.m_22265_());
            event.put((EntityType)EntityRegistry.COOL_KID.get(), genericMovingAttribs.m_22265_());
            event.put((EntityType)EntityRegistry.FAKE_GLASS.get(), genericMovingAttribs.m_22265_());
            event.put((EntityType)EntityRegistry.PARASITE.get(), genericMonsterAttribs.m_22265_());
        }
    }
}

