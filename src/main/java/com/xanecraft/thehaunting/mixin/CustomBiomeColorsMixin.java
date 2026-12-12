
package com.xanecraft.thehaunting.mixin;

import net.minecraft.world.level.biome.Biome;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
        targets = "fuzs.naturalwaters.common.client.renderer.CustomBiomeColors",
        remap = false
)
public class CustomBiomeColorsMixin {

    @Inject(
            method = "lambda$static$1(Lnet/minecraft/world/level/biome/Biome;DD)I",
            at = @At("RETURN"),
            cancellable = true,
            remap = false
    )
    private static void thehaunting$muteWaterColor(
            Biome biome,
            double x,
            double z,
            CallbackInfoReturnable<Integer> cir
    ) {
        int original = cir.getReturnValue();

        int red = (original >> 16) & 255;
        int green = (original >> 8) & 255;
        int blue = original & 255;
        int alpha = original & 0xFF000000;

        float gray = (red + green + blue) / 3.0F;

        float saturation = 0.35F;
        float brightness = 0.72F;

        red = (int) ((gray + (red - gray) * saturation) * brightness);
        green = (int) ((gray + (green - gray) * saturation) * brightness);
        blue = (int) ((gray + (blue - gray) * saturation) * brightness);

        red = Math.max(0, Math.min(255, red));
        green = Math.max(0, Math.min(255, green));
        blue = Math.max(0, Math.min(255, blue));

        int mutedColor = alpha | (red << 16) | (green << 8) | blue;

        cir.setReturnValue(mutedColor);
    }
}
