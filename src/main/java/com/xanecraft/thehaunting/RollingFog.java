
package com.xanecraft.thehaunting;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.tags.FluidTags;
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

        long timeOfDay = level.getOverworldClockTime() % 24000L;

        // No fog during the day.
        if (timeOfDay < 13000L || timeOfDay >= 23000L) {
            return;
        }

        if (level.getGameTime() % 5L != 0L) {
            return;
        }

        if (level.getRandom().nextFloat() > 0.15F) {
            return;
        }

        double angle = level.getRandom().nextDouble()
                * Math.PI * 2.0;

        double distance = 5.0
                + level.getRandom().nextDouble() * 9.0;

        double centerX = player.getX()
                + Math.cos(angle) * distance;

        double centerZ = player.getZ()
                + Math.sin(angle) * distance;

        double driftAngle = level.getRandom().nextDouble()
                * Math.PI * 2.0;

        double driftX = Math.cos(driftAngle) * 0.018;
        double driftZ = Math.sin(driftAngle) * 0.018;

        SimpleParticleType fog = ModParticles.ROLLING_FOG.get();

        for (int i = 0; i < 40; i++) {

            double x = centerX
                    + (level.getRandom().nextDouble() - 0.5) * 12.0;

            double z = centerZ
                    + (level.getRandom().nextDouble() - 0.5) * 12.0;

            int blockX = (int) Math.floor(x);
            int blockZ = (int) Math.floor(z);

            double surfaceY = level.getHeight(
                    Heightmap.Types.MOTION_BLOCKING,
                    blockX,
                    blockZ
            );

            BlockPos surfacePos = new BlockPos(
                    blockX,
                    (int) surfaceY - 1,
                    blockZ
            );

            boolean overWater = level.getFluidState(surfacePos)
                    .is(FluidTags.WATER);

            // Float just above water, or close to the ground.
            double y = surfaceY + (overWater ? 0.035 : 0.08);

            level.addParticle(
                    fog,
                    x, y, z,
                    driftX,
                    0.0,
                    driftZ
            );
        }
    }
}
