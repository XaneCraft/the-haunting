
package com.xanecraft.thehaunting;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = TheHaunting.MOD_ID)
public class HauntingEventManager {

    private static final Map<UUID, Long> NEXT_EVENT =
            new ConcurrentHashMap<>();

    private static final Map<UUID, KnockSequence> KNOCK_SEQUENCES =
            new ConcurrentHashMap<>();

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {

        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        if (!(player.level() instanceof ServerLevel level)) {
            return;
        }

        long currentTime = level.getServer()
                .overworld()
                .getDayTime();

        if (currentTime % 20L != 0L) {
            return;
        }

        long worldDay = Math.floorDiv(currentTime, 24000L);

        // The Haunting begins on Minecraft Day 2.
        if (worldDay < 1) {
            return;
        }

        UUID playerId = player.getUUID();

        // Continue any existing knocking sequence.
        KnockSequence sequence = KNOCK_SEQUENCES.get(playerId);

        if (sequence != null && currentTime >= sequence.nextTick) {

            level.playSound(
                    null,
                    sequence.position,
                    ModSounds.KNOCKING.get(),
                    SoundSource.AMBIENT,
                    0.8f,
                    0.9f + level.getRandom().nextFloat() * 0.2f
            );

            sequence.remaining--;

            if (sequence.remaining <= 0) {
                KNOCK_SEQUENCES.remove(playerId);
            } else {
                sequence.nextTick = currentTime
                        + 20L
                        + level.getRandom().nextInt(41);
            }
        }

        // Schedule the next event if needed.
        if (!NEXT_EVENT.containsKey(playerId)) {
            NEXT_EVENT.put(
                    playerId,
                    currentTime + getNextInterval(worldDay, level)
            );
            return;
        }

        if (currentTime < NEXT_EVENT.get(playerId)) {
            return;
        }

        NEXT_EVENT.put(
                playerId,
                currentTime + getNextInterval(worldDay, level)
        );

        // Sometimes nothing happens.
        if (level.getRandom().nextFloat() > 0.65f) {
            return;
        }

        int choice = level.getRandom().nextInt(4);

        switch (choice) {

            case 0 -> playFootsteps(player, level);

            case 1 -> createAshWisp(player, level);

            case 2 -> startKnocking(player, level, currentTime);

            case 3 -> playWhispers(player, level);
        }
    }

    private static long getNextInterval(
            long worldDay,
            ServerLevel level
    ) {

        boolean night = level.getDayTime() % 24000L >= 13000L
                && level.getDayTime() % 24000L < 23000L;

        int minimumMinutes;
        int maximumMinutes;

        if (worldDay <= 5) {

            minimumMinutes = night ? 7 : 14;
            maximumMinutes = night ? 12 : 22;

        } else if (worldDay <= 10) {

            minimumMinutes = night ? 5 : 12;
            maximumMinutes = night ? 9 : 18;

        } else {

            minimumMinutes = night ? 4 : 10;
            maximumMinutes = night ? 8 : 16;
        }

        int minutes = minimumMinutes
                + level.getRandom().nextInt(
                        maximumMinutes - minimumMinutes + 1
                );

        return minutes * 60L * 20L;
    }

    private static void playFootsteps(
            ServerPlayer player,
            ServerLevel level
    ) {

        level.playSound(
                player,
                player.blockPosition(),
                ModSounds.DISTANT_FOOTSTEPS.get(),
                SoundSource.AMBIENT,
                0.45f,
                0.85f + level.getRandom().nextFloat() * 0.3f
        );
    }

    private static void createAshWisp(
            ServerPlayer player,
            ServerLevel level
    ) {

        double x = player.getX()
                + level.getRandom().nextDouble() * 10 - 5;

        double y = player.getY()
                + level.getRandom().nextDouble() * 3;

        double z = player.getZ()
                + level.getRandom().nextDouble() * 10 - 5;

        level.sendParticles(
                ParticleTypes.ASH,
                x,
                y,
                z,
                8,
                0.4,
                0.6,
                0.4,
                0.01
        );
    }

    private static void startKnocking(
            ServerPlayer player,
            ServerLevel level,
            long currentTime
    ) {

        BlockPos position = player.blockPosition().offset(
                level.getRandom().nextInt(13) - 6,
                0,
                level.getRandom().nextInt(13) - 6
        );

        int knocks = 2 + level.getRandom().nextInt(3);

        KNOCK_SEQUENCES.put(
                player.getUUID(),
                new KnockSequence(
                        position,
                        knocks,
                        currentTime
                )
        );
    }

    private static void playWhispers(
            ServerPlayer player,
            ServerLevel level
    ) {

        BlockPos position = player.blockPosition().offset(
                level.getRandom().nextInt(13) - 6,
                0,
                level.getRandom().nextInt(13) - 6
        );

        level.playSound(
                null,
                position,
                ModSounds.WHISPERS.get(),
                SoundSource.AMBIENT,
                0.3f,
                0.9f + level.getRandom().nextFloat() * 0.2f
        );
    }

    private static class KnockSequence {

        private final BlockPos position;
        private int remaining;
        private long nextTick;

        private KnockSequence(
                BlockPos position,
                int remaining,
                long nextTick
        ) {

            this.position = position;
            this.remaining = remaining;
            this.nextTick = nextTick;
        }
    }
}
