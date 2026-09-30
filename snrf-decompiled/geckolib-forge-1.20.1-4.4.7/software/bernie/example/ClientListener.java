/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.ItemBlockRenderTypes
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.client.event.EntityRenderersEvent$RegisterRenderers
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 *  net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent
 */
package software.bernie.example;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import software.bernie.example.GeckoLibMod;
import software.bernie.example.client.renderer.block.FertilizerBlockRenderer;
import software.bernie.example.client.renderer.block.GeckoHabitatBlockRenderer;
import software.bernie.example.client.renderer.entity.BatRenderer;
import software.bernie.example.client.renderer.entity.BikeRenderer;
import software.bernie.example.client.renderer.entity.CoolKidRenderer;
import software.bernie.example.client.renderer.entity.FakeGlassRenderer;
import software.bernie.example.client.renderer.entity.GremlinRenderer;
import software.bernie.example.client.renderer.entity.MutantZombieRenderer;
import software.bernie.example.client.renderer.entity.ParasiteRenderer;
import software.bernie.example.client.renderer.entity.RaceCarRenderer;
import software.bernie.example.client.renderer.entity.ReplacedCreeperRenderer;
import software.bernie.example.registry.BlockEntityRegistry;
import software.bernie.example.registry.BlockRegistry;
import software.bernie.example.registry.EntityRegistry;

@Mod.EventBusSubscriber(modid="geckolib", bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public final class ClientListener {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        if (GeckoLibMod.shouldRegisterExamples()) {
            event.registerEntityRenderer((EntityType)EntityRegistry.BAT.get(), BatRenderer::new);
            event.registerEntityRenderer((EntityType)EntityRegistry.BIKE.get(), BikeRenderer::new);
            event.registerEntityRenderer((EntityType)EntityRegistry.RACE_CAR.get(), RaceCarRenderer::new);
            event.registerEntityRenderer((EntityType)EntityRegistry.PARASITE.get(), ParasiteRenderer::new);
            event.registerEntityRenderer((EntityType)EntityRegistry.COOL_KID.get(), CoolKidRenderer::new);
            event.registerEntityRenderer((EntityType)EntityRegistry.MUTANT_ZOMBIE.get(), MutantZombieRenderer::new);
            event.registerEntityRenderer((EntityType)EntityRegistry.GREMLIN.get(), GremlinRenderer::new);
            event.registerEntityRenderer((EntityType)EntityRegistry.FAKE_GLASS.get(), FakeGlassRenderer::new);
            event.registerEntityRenderer(EntityType.f_20558_, ReplacedCreeperRenderer::new);
            event.registerBlockEntityRenderer((BlockEntityType)BlockEntityRegistry.GECKO_HABITAT.get(), context -> new GeckoHabitatBlockRenderer());
            event.registerBlockEntityRenderer((BlockEntityType)BlockEntityRegistry.FERTILIZER_BLOCK.get(), context -> new FertilizerBlockRenderer());
        }
    }

    @SubscribeEvent
    public static void registerRenderers(FMLClientSetupEvent event) {
        if (GeckoLibMod.shouldRegisterExamples()) {
            ItemBlockRenderTypes.setRenderLayer((Block)((Block)BlockRegistry.GECKO_HABITAT.get()), (RenderType)RenderType.m_110466_());
        }
    }
}

