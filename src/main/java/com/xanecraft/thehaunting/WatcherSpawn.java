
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

    private static final int MIN_DISTANCE = 40;
    private static final int MAX_DISTANCE = 60;

    private static final double EXISTING_WATCHER_RANGE = 96.0;

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {

        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }

        if (level.dimension() != Level.OVERWORLD) {
            return;
        }

        if (!level.isDarkOutside()) {
            return;
        }

        // Gradually increase appearances as the world ages.
        long worldDay = level.getOverworldClockTime() / 24000L;

        int spawnChance;

        if (worldDay < 3) {
            spawnChance = 12000;
        } else if (worldDay < 7) {
            spawnChance = 9000;
        } else if (worldDay < 14) {
            spawnChance = 6000;
        } else if (worldDay < 25) {
            spawnChance = 4000;
        } else {
            spawnChance = 3000;
        }

        for (Player player : level.players()) {

            if (player.getRandom().nextInt(spawnChance) != 0) {
                continue;
            }

            if (!level.getEntitiesOfClass(
                    WatcherEntity.class,
                    player.getBoundingBox().inflate(
                            EXISTING_WATCHER_RANGE
                    )
            ).isEmpty()) {
                continue;
            }

            // Prefer behind and beside the player.
            double forwardAngle =
                    Math.toRadians(player.getYRot()) + Math.PI / 2.0;

            double angle = forwardAngle
                    + Math.PI
                    + (player.getRandom().nextDouble() - 0.5)
                    * Math.PI;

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

            if (!level.getBiome(spawnPos).is(BiomeTags.IS_FOREST)) {
                continue;
            }

            if (!level.getBlockState(spawnPos).isAir()
                    || !level.getBlockState(spawnPos.above()).isAir()
                    || !level.getBlockState(spawnPos.above(2)).isAir()) {
                continue;
            }

            if (!level.getFluidState(spawnPos).isEmpty()) {
                continue;
            }

            ModEntities.WATCHER.get().spawn(
                    level,
                    spawnPos,
                    EntitySpawnReason.EVENT
            );

            return;
        }
    }
}
