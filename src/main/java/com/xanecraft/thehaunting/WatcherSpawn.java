
package com.xanecraft.thehaunting;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

@EventBusSubscriber(modid = TheHaunting.MOD_ID)
public class WatcherSpawn {

    private static final int SPAWN_CHANCE = 6000;
    private static final int MIN_DISTANCE = 24;
    private static final int MAX_DISTANCE = 36;
    private static final double EXISTING_WATCHER_RANGE = 96.0;

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {

        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }

        // Only spawn in the Overworld.
        if (level.dimension() != Level.OVERWORLD) {
            return;
        }

        // The Watcher only appears at night.
        if (level.getDayTime() % 24000L < 13000L) {
            return;
        }

        for (Player player : level.players()) {

            // Keep appearances rare.
            if (player.getRandom().nextInt(SPAWN_CHANCE) != 0) {
                continue;
            }

            // Avoid having multiple Watchers nearby.
            if (!level.getEntitiesOfClass(
                    WatcherEntity.class,
                    player.getBoundingBox().inflate(
                            EXISTING_WATCHER_RANGE
                    )
            ).isEmpty()) {
                continue;
            }

            double angle =
                    player.getRandom().nextDouble() * Math.PI * 2.0;

            int distance = MIN_DISTANCE +
                    player.getRandom().nextInt(
                            MAX_DISTANCE - MIN_DISTANCE + 1
                    );

            int x = (int) Math.floor(
                    player.getX() + Math.cos(angle) * distance
            );

            int z = (int) Math.floor(
                    player.getZ() + Math.sin(angle) * distance
            );

            int y = level.getHeight(
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    x,
                    z
            );

            BlockPos spawnPos = new BlockPos(x, y, z);

            // Only use forest biomes.
            if (!level.getBiome(spawnPos).is(BiomeTags.IS_FOREST)) {
                continue;
            }

            // Make sure there is room for his tall model.
            if (!level.getBlockState(spawnPos).isAir()
                    || !level.getBlockState(spawnPos.above()).isAir()
                    || !level.getBlockState(spawnPos.above(2)).isAir()) {
                continue;
            }

            // Don't spawn in water.
            if (!level.getFluidState(spawnPos).isEmpty()) {
                continue;
            }

            // Spawn The Watcher.
            ModEntities.WATCHER.get().spawn(
                    level,
                    spawnPos,
                    EntitySpawnReason.EVENT
            );

            return;
        }
    }
}
