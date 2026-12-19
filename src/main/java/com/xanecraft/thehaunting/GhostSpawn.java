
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
public class GhostSpawn {

    private static final int DISTANT_MIN = 20;
    private static final int DISTANT_MAX = 32;

    private static final int CLOSE_MIN = 6;
    private static final int CLOSE_MAX = 10;

    private static final double EXISTING_GHOST_RANGE = 48.0;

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

        long worldDay = level.getOverworldClockTime() / 24000L;

        int spawnChance;

        if (worldDay < 3) {
            spawnChance = 5000;
        } else if (worldDay < 7) {
            spawnChance = 3500;
        } else if (worldDay < 14) {
            spawnChance = 2500;
        } else if (worldDay < 25) {
            spawnChance = 1800;
        } else {
            spawnChance = 1200;
        }

        for (Player player : level.players()) {

            if (player.getRandom().nextInt(spawnChance) != 0) {
                continue;
            }

            if (!level.getEntitiesOfClass(
                    GhostEntity.class,
                    player.getBoundingBox().inflate(EXISTING_GHOST_RANGE)
            ).isEmpty()) {
                continue;
            }

            // Usually distant, occasionally close.
            boolean closeAppearance =
                    player.getRandom().nextInt(4) == 0;

            int minimumDistance = closeAppearance
                    ? CLOSE_MIN : DISTANT_MIN;

            int maximumDistance = closeAppearance
                    ? CLOSE_MAX : DISTANT_MAX;

            int distance = minimumDistance
                    + player.getRandom().nextInt(
                            maximumDistance - minimumDistance + 1
                    );

            double angle = player.getRandom().nextDouble()
                    * Math.PI * 2.0;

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

            if (!level.getBlockState(spawnPos).isAir()
                    || !level.getBlockState(spawnPos.above()).isAir()
                    || !level.getBlockState(spawnPos.above(2)).isAir()) {
                continue;
            }

            if (!level.getFluidState(spawnPos).isEmpty()) {
                continue;
            }

            ModEntities.GHOST.get().spawn(
                    level,
                    spawnPos,
                    EntitySpawnReason.EVENT
            );

            return;
        }
    }
}
