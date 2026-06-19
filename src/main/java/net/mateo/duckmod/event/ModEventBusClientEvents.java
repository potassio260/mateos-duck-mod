package net.mateo.duckmod.event;

import net.mateo.duckmod.DuckMod;
import net.mateo.duckmod.entity.ModEntities;
import net.mateo.duckmod.entity.client.*;
import net.mateo.duckmod.entity.client.model.*;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = DuckMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvents {

    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.MALLARD_DUCK, MallardDuckModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.CALL_DUCK, CallDuckModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.WOOD_DUCK, WoodDuckModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.CRESTED_DUCK, CrestedDuckModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.RUNNER_DUCK, RunnerDuckModel::createBodyLayer);

        event.registerLayerDefinition(ModModelLayers.GOOSE, GooseModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.MALE_GOOSE, MaleGooseModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.BABY_GOOSE, BabyGooseModel::createBodyLayer);

        event.registerLayerDefinition(ModModelLayers.DONALD_DUCK, DonaldDuckModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.DUCK.get(), DuckRenderer::new);
        event.registerEntityRenderer(ModEntities.GOOSE.get(), GooseRenderer::new);
        event.registerEntityRenderer(ModEntities.DUCK_EGG_PROJECTILE.get(), ThrownItemRenderer::new);
    }
}
