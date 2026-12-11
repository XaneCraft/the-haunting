package com.xanecraft.thehaunting;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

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

    private static final long TICKS_PER_MINUTE = 1200L;

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {

        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        if (player.isSpectator() || player.isSleeping()) {
            return;
        }

        if (!(player.level() instanceof ServerLevel level)) {
            return;
        }

        long worldTime = level.getOverworldClockTime();
        long currentTime = level.getGameTime();
        long worldDay = Math.floorDiv(worldTime, 24000L);

        // No supernatural events during the first three days.
        if (worldDay < 3 || currentTime % 20L != 0L) {
            return;
        }

        UUID playerId = player.getUUID();
        Long nextEvent = NEXT_EVENT.get(playerId);

        if (nextEvent == null) {
            NEXT_EVENT.put(playerId,
                    currentTime + getNextInterval(player, worldDay));
            return;
        }

        if (currentTime < nextEvent) {
            return;
        }

        // Some scheduled events remain completely silent.
        if (player.getRandom().nextInt(100) < 65) {

            if (player.getRandom().nextBoolean()) {
                playDistantFootsteps(level, player);
            } else {
                createAshWisp(level, player);
            }
        }

        NEXT_EVENT.put(playerId,
                currentTime + getNextInterval(player, worldDay));
    }

    private static long getNextInterval(
            ServerPlayer player, long worldDay) {

        long time = player.level().getOverworldClockTime();
        boolean nighttime = isNight(time);

        int minimumMinutes;
        int maximumMinutes;

        if (worldDay <= 4) {
            minimumMinutes = nighttime ? 7 : 14;
            maximumMinutes = nighttime ? 12 : 22;
        } else if (worldDay <= 9) {
            minimumMinutes = nighttime ? 5 : 12;
            maximumMinutes = nighttime ? 9 : 18;
        } else {
            minimumMinutes = nighttime ? 4 : 10;
            maximumMinutes = nighttime ? 8 : 16;
        }

        int minutes = minimumMinutes
                + player.getRandom().nextInt(
                        maximumMinutes - minimumMinutes + 1);

        return minutes * TICKS_PER_MINUTE;
    }

    private static boolean isNight(long worldTime) {
        long timeOfDay = Math.floorMod(worldTime, 24000L);
        return timeOfDay >= 13000L || timeOfDay < 1000L;
    }

    private static void playDistantFootsteps(
            ServerLevel level, ServerPlayer player) {

        float pitch = 0.9f
                + player.getRandom().nextFloat() * 0.2f;

        level.playSound(
                player,
                player.blockPosition(),
                ModSounds.DISTANT_FOOTSTEPS.get(),
                SoundSource.AMBIENT,
                0.45f,
                pitch
        );
    }

    private static void createAshWisp(
            ServerLevel level, ServerPlayer player) {

        double angle = player.getRandom().nextDouble()
                * Math.PI * 2.0;

        double distance = 5.0
                + player.getRandom().nextDouble() * 4.0;

        double x = player.getX() + Math.cos(angle) * distance;
        double y = player.getY() + 0.5
                + player.getRandom().nextDouble() * 1.5;
        double z = player.getZ() + Math.sin(angle) * distance;

        level.sendParticles(
                player,
                ParticleTypes.ASH,
                true,
                true,
                x, y, z,
                8,
                0.2, 0.3, 0.2,
                0.01
        );
    }
}
