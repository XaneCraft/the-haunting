
package com.xanecraft.thehaunting;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {

    public static final DeferredRegister.Entities ENTITY_TYPES =
            DeferredRegister.createEntities(TheHaunting.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<WatcherEntity>> WATCHER =
            ENTITY_TYPES.registerEntityType(
                    "watcher",
                    WatcherEntity::new,
                    MobCategory.MISC,
                    builder -> builder
                            .sized(0.45F, 2.5F)
                            .clientTrackingRange(64)
                            .updateInterval(2)
            );

    public static final DeferredHolder<EntityType<?>, EntityType<SleepingWatcherEntity>> SLEEPING_WATCHER =
            ENTITY_TYPES.registerEntityType(
                    "sleeping_watcher",
                    SleepingWatcherEntity::new,
                    MobCategory.MISC,
                    builder -> builder
                            .sized(0.45F, 2.5F)
                            .clientTrackingRange(64)
                            .updateInterval(2)
            );

    public static final DeferredHolder<EntityType<?>, EntityType<GhostEntity>> GHOST =
            ENTITY_TYPES.registerEntityType(
                    "ghost",
                    GhostEntity::new,
                    MobCategory.MISC,
                    builder -> builder
                            .sized(0.6F, 1.9F)
                            .clientTrackingRange(64)
                            .updateInterval(2)
            );

    public static final DeferredHolder<EntityType<?>, EntityType<SkeletonCorpseEntity>> SKELETON_CORPSE =
            ENTITY_TYPES.registerEntityType(
                    "skeleton_corpse",
                    SkeletonCorpseEntity::new,
                    MobCategory.MISC,
                    builder -> builder
                            .sized(1.8F, 0.5F)
                            .clientTrackingRange(64)
                            .updateInterval(2)
            );
}
