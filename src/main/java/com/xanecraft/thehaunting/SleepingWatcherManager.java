
package com.xanecraft.thehaunting;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerWakeUpEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = TheHaunting.MOD_ID)
public class SleepingWatcherManager {

    private static final Map<UUID, Set<UUID>> SEEN_WATCHERS =
            new HashMap<>();

    private static final Set<UUID> SLEEP_CHECKED =
            new HashSet<>();

    private static final Map<UUID, SleepingWatcherEntity> ACTIVE_WATCHERS =
            new HashMap<>();

    // Track genuine sightings of the original Watcher.
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {

        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        if (!(player.level() instanceof ServerLevel level)) {
            return;
        }

        UUID playerId = player.getUUID();

        // Check for visible Watchers every 10 ticks.
        if (level.getGameTime() % 10L == 0L) {
            checkWatcherSightings(player, level);
        }

        // Detect the beginning of sleep.
        if (player.isSleeping()) {

            if (SLEEP_CHECKED.add(playerId)) {
                attemptSleepingEncounter(player, level);
            }

        } else {

            SLEEP_CHECKED.remove(playerId);

            SleepingWatcherEntity watcher =
                    ACTIVE_WATCHERS.remove(playerId);

            if (watcher != null) {
                watcher.discard();
            }
        }
    }

    private static void checkWatcherSightings(
            ServerPlayer player,
            ServerLevel level
    ) {

        UUID playerId = player.getUUID();

        Set<UUID> seen = SEEN_WATCHERS.computeIfAbsent(
                playerId,
                id -> new HashSet<>()
        );

        for (WatcherEntity watcher : level.getEntitiesOfClass(
                WatcherEntity.class,
                player.getBoundingBox().inflate(64.0)
        )) {

            Vec3 directionToWatcher = watcher.position()
                    .add(0.0, watcher.getBbHeight() * 0.5, 0.0)
                    .subtract(player.getEyePosition())
                    .normalize();

            double lookingAtWatcher =
                    player.getLookAngle().dot(directionToWatcher);

            if (lookingAtWatcher > 0.94
                    && player.hasLineOfSight(watcher)) {

                if (seen.add(watcher.getUUID())) {
                    ExposureData.get(level).addSighting(playerId);
                }
            }
        }
    }

    private static void attemptSleepingEncounter(
            ServerPlayer player,
            ServerLevel level
    ) {

        int sightings = ExposureData.get(level)
                .getSightings(player.getUUID());

        float chance;

        if (sightings <= 2) {
            chance = 0.05F;
        } else if (sightings <= 5) {
            chance = 0.15F;
        } else if (sightings <= 9) {
            chance = 0.30F;
        } else {
            chance = 0.50F;
        }

        if (level.getRandom().nextFloat() >= chance) {
            return;
        }

        BlockPos bed = player.getSleepingPos()
                .orElse(player.blockPosition());

        Direction[] directions = {
                Direction.NORTH,
                Direction.SOUTH,
                Direction.EAST,
                Direction.WEST
        };

        // Find an open space beside the bed.
        for (Direction direction : directions) {

            BlockPos spawnPos = bed.relative(direction, 2);

            if (!level.getBlockState(spawnPos).isAir()
                    || !level.getBlockState(spawnPos.above()).isAir()
                    || !level.getBlockState(spawnPos.above(2)).isAir()) {
                continue;
            }

            SleepingWatcherEntity watcher =
                    new SleepingWatcherEntity(
                            ModEntities.SLEEPING_WATCHER.get(),
                            level
                    );

            watcher.setPos(
                    spawnPos.getX() + 0.5,
                    spawnPos.getY(),
                    spawnPos.getZ() + 0.5
            );

            if (level.addFreshEntity(watcher)) {
                ACTIVE_WATCHERS.put(
                        player.getUUID(),
                        watcher
                );
            }

            return;
        }
    }

    // Remove the Sleeping Watcher when the player wakes.
    @SubscribeEvent
    public static void onPlayerWakeUp(PlayerWakeUpEvent event) {

        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        UUID playerId = player.getUUID();

        SLEEP_CHECKED.remove(playerId);

        SleepingWatcherEntity watcher =
                ACTIVE_WATCHERS.remove(playerId);

        if (watcher != null) {
            watcher.discard();
        }
    }

    // Persistent exposure data.
    public static class ExposureData extends SavedData {

        private static final Codec<Map<String, Integer>> EXPOSURE_CODEC =
                Codec.unboundedMap(Codec.STRING, Codec.INT);

        private static final Codec<ExposureData> CODEC =
                RecordCodecBuilder.create(instance ->
                        instance.group(
                                EXPOSURE_CODEC
                                        .fieldOf("players")
                                        .forGetter(data -> data.exposure)
                        ).apply(instance, ExposureData::new)
                );

        private static final SavedDataType<ExposureData> TYPE =
                new SavedDataType<>(
                        Identifier.fromNamespaceAndPath(
                                TheHaunting.MOD_ID,
                                "watcher_exposure"
                        ),
                        ExposureData::new,
                        CODEC,
                        null
                );

        private final Map<String, Integer> exposure =
                new HashMap<>();

        private ExposureData() {
        }

        private ExposureData(Map<String, Integer> savedExposure) {
            this.exposure.putAll(savedExposure);
        }

        public static ExposureData get(ServerLevel level) {
            return level.getServer()
                    .overworld()
                    .getDataStorage()
                    .computeIfAbsent(TYPE);
        }

        public int getSightings(UUID playerId) {
            return exposure.getOrDefault(
                    playerId.toString(),
                    0
            );
        }

        public void addSighting(UUID playerId) {
            String id = playerId.toString();

            exposure.put(
                    id,
                    getSightings(playerId) + 1
            );

            setDirty();
        }
    }
}
