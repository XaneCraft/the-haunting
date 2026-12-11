
package com.xanecraft.thehaunting;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.particles.ParticleTypes;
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

        ServerLevel level = player.level();

        long worldTime = level.getDayTime();
        long currentTime = level.getGameTime();

        // Wait until Minecraft Day 4.
        long worldDay = Math.floorDiv(worldTime, 24000L);

        if (worldDay < 3) {
            return;
        }

        // Only check once per second.
        if (currentTime % 20L != 0L) {
            return;
        }

        UUID playerId = player.getUUID();

        Long nextEvent = NEXT_EVENT.get(playerId);

        // Schedule the first event.
        if (nextEvent == null) {
            NEXT_EVENT.put(playerId,
                    currentTime + getNextInterval(player, worldDay));
            return;
        }

        if (currentTime < nextEvent) {
            return;
        }

        // Some scheduled moments remain completely quiet.
        if (player.getRandom().nextInt(100) < 65) {
            createAshWisp(player);
        }

        // Schedule another unpredictable event.
        NEXT_EVENT.put(playerId,
                currentTime + getNextInterval(player, worldDay));
    }

    private static long getNextInterval(
            ServerPlayer player, long worldDay) {

        boolean nighttime = isNight(player.level().getDayTime());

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

    private static void createAshWisp(ServerPlayer player) {

        ServerLevel level = player.level();

        double angle = player.getRandom().nextDouble()
                * Math.PI * 2.0;

        double distance = 5.0
                + player.getRandom().nextDouble() * 4.0;

        double x = player.getX() + Math.cos(angle) * distance;
        double y = player.getY() + 0.5
                + player.getRandom().nextDouble() * 1.5;
        double z = player.getZ() + Math.sin(angle) * distance;

        // A brief, unsettling wisp of ash near the player.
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
