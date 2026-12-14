
package com.xanecraft.thehaunting;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

@EventBusSubscriber(modid = TheHaunting.MOD_ID)
public class DistantScream {

    private static final int SPAWN_CHANCE = 12000;

    private static final int MIN_DISTANCE = 28;
    private static final int MAX_DISTANCE = 42;

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {

        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }

        if (level.dimension() != Level.OVERWORLD) {
            return;
        }

        // Screams only happen at night.
        if (!level.isDarkOutside()) {
            return;
        }

        for (Player player : level.players()) {

            if (player.getRandom().nextInt(SPAWN_CHANCE) != 0) {
                continue;
            }

            double angle = player.getRandom().nextDouble()
                    * Math.PI * 2.0;

            int distance = MIN_DISTANCE
                    + player.getRandom().nextInt(
                            MAX_DISTANCE - MIN_DISTANCE + 1
                    );

            double x = player.getX() + Math.cos(angle) * distance;
            double z = player.getZ() + Math.sin(angle) * distance;
            double y = player.getY() + 1.0;

            float pitch = 0.85F
                    + player.getRandom().nextFloat() * 0.3F;

            level.playSound(
                    null,
                    x,
                    y,
                    z,
                    ModSounds.DISTANT_SCREAM.get(),
                    SoundSource.AMBIENT,
                    3.0F,
                    pitch
            );

            // Only one scream per level tick.
            return;
        }
    }
}
