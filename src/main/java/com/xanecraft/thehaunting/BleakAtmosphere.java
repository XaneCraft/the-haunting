package com.xanecraft.thehaunting;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ViewportEvent;

@EventBusSubscriber(modid = TheHaunting.MOD_ID, value = Dist.CLIENT)
public class BleakAtmosphere {

    @SubscribeEvent
    public static void onFogColor(ViewportEvent.ComputeFogColor event) {

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.level == null || minecraft.player == null) {
            return;
        }

        ClientLevel level = minecraft.level;
        long time = level.getOverworldClockTime() % 24000L;

        boolean night = time >= 13000L && time < 23000L;

        float strength = night ? 0.35F : 0.18F;

        event.setRed(event.getRed() * (1.0F - strength) + 0.38F * strength);
        event.setGreen(event.getGreen() * (1.0F - strength) + 0.40F * strength);
        event.setBlue(event.getBlue() * (1.0F - strength) + 0.44F * strength);
    }
}
