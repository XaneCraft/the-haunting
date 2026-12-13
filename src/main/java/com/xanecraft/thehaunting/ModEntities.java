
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
}
