
package com.xanecraft.thehaunting;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(
        modid = TheHaunting.MOD_ID,
        value = Dist.CLIENT
)
public class RollingFog {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {

        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        if (!(player.level() instanceof ClientLevel level)) {
            return;
        }

        if (level.getGameTime() % 5L != 0L) {
            return;
        }

        long timeOfDay = level.getDayTime() % 24000L;
        boolean night = timeOfDay >= 13000L
                && timeOfDay < 23000L;

        // Fog is more common at night.
        float spawnChance = night ? 0.65f : 0.12f;

        if (level.getRandom().nextFloat() > spawnChance) {
            return;
        }

        double angle = level.getRandom().nextDouble()
                * Math.PI * 2.0;

        double distance = 8.0
                + level.getRandom().nextDouble() * 14.0;

        double centerX = player.getX()
                + Math.cos(angle) * distance;

        double centerZ = player.getZ()
                + Math.sin(angle) * distance;

        int blockX = (int) Math.floor(centerX);
        int blockZ = (int) Math.floor(centerZ);

        double groundY = level.getHeight(
                Heightmap.Types.MOTION_BLOCKING,
                blockX,
                blockZ
        );

        double driftAngle = level.getRandom().nextDouble()
                * Math.PI * 2.0;

        double driftX = Math.cos(driftAngle) * 0.025;
        double driftZ = Math.sin(driftAngle) * 0.025;

        // Create a larger, visible fog bank.
        for (int i = 0; i < 30; i++) {

            double x = centerX
                    + (level.getRandom().nextDouble() - 0.5) * 7.0;

            double y = groundY
                    + 0.15
                    + level.getRandom().nextDouble() * 0.45;

            double z = centerZ
                    + (level.getRandom().nextDouble() - 0.5) * 7.0;

            level.addParticle(
                    ParticleTypes.CLOUD,
                    x,
                    y,
                    z,
                    driftX,
                    0.0,
                    driftZ
            );
        }
    }
}
