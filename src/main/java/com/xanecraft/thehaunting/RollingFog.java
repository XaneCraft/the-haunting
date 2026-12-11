
package com.xanecraft.thehaunting;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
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

        // Only create fog occasionally.
        if (level.getGameTime() % 10L != 0L) {
            return;
        }

        RandomSource random = level.getRandom();

        // Randomly decide whether to create another fog bank.
        if (random.nextFloat() > 0.30f) {
            return;
        }

        // Choose a location around the player.
        double angle = random.nextDouble() * Math.PI * 2.0;
        double distance = 7.0 + random.nextDouble() * 12.0;

        double centerX = player.getX()
                + Math.cos(angle) * distance;

        double centerZ = player.getZ()
                + Math.sin(angle) * distance;

        double centerY = player.getY() + 0.15;

        // Give this fog bank its own drifting direction.
        double driftAngle = random.nextDouble() * Math.PI * 2.0;

        double driftX = Math.cos(driftAngle) * 0.012;
        double driftZ = Math.sin(driftAngle) * 0.012;

        // Create a small cloud of drifting mist.
        for (int i = 0; i < 18; i++) {

            double x = centerX
                    + (random.nextDouble() - 0.5) * 5.0;

            double y = centerY
                    + random.nextDouble() * 0.35;

            double z = centerZ
                    + (random.nextDouble() - 0.5) * 5.0;

            double individualDrift = 0.5
                    + random.nextDouble();

            level.addParticle(
                    ParticleTypes.WHITE_ASH,
                    x,
                    y,
                    z,
                    driftX * individualDrift,
                    0.001,
                    driftZ * individualDrift
            );
        }
    }
}

