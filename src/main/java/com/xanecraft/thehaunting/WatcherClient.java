
package com.xanecraft.thehaunting;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(
        modid = TheHaunting.MOD_ID,
        value = Dist.CLIENT
)
public class WatcherClient {

    @SubscribeEvent
    public static void registerLayerDefinitions(
            EntityRenderersEvent.RegisterLayerDefinitions event
    ) {
        event.registerLayerDefinition(
                WatcherModel.LAYER_LOCATION,
                WatcherModel::createBodyLayer
        );

        event.registerLayerDefinition(
                CorpseSkeletonModel.LAYER_LOCATION,
                CorpseSkeletonModel::createLayer
        );

        event.registerLayerDefinition(
                CorpseHelmetModel.LAYER_LOCATION,
                CorpseHelmetModel::createLayer
        );
    }

    @SubscribeEvent
    public static void registerRenderers(
            EntityRenderersEvent.RegisterRenderers event
    ) {
        event.registerEntityRenderer(
                ModEntities.WATCHER.get(),
                WatcherRenderer::new
        );

        event.registerEntityRenderer(
                ModEntities.SLEEPING_WATCHER.get(),
                SleepingWatcherRenderer::new
        );

        event.registerEntityRenderer(
                ModEntities.GHOST.get(),
                GhostRenderer::new
        );

        event.registerEntityRenderer(
                ModEntities.SKELETON_CORPSE.get(),
                SkeletonCorpseRenderer::new
        );
    }
}
