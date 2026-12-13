
package com.xanecraft.thehaunting.mixin;

import net.minecraft.world.level.biome.Biome;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Biome.class)
public class CustomBiomeColorsMixin {

    @Inject(
            method = "getWaterColor",
            at = @At("RETURN"),
            cancellable = true
    )
    private void thehaunting$changeWaterColor(
            CallbackInfoReturnable<Integer> cir
    ) {
        int original = cir.getReturnValue();

        int targetRed = 0x5F;
        int targetGreen = 0x72;
        int targetBlue = 0x77;

        int red = (original >> 16) & 255;
        int green = (original >> 8) & 255;
        int blue = original & 255;

        // Blend biome water colors toward the chosen blue-gray.
        red = (int) (red * 0.20F + targetRed * 0.80F);
        green = (int) (green * 0.20F + targetGreen * 0.80F);
        blue = (int) (blue * 0.20F + targetBlue * 0.80F);

        int result = (red << 16) | (green << 8) | blue;

        cir.setReturnValue(result);
    }
}
