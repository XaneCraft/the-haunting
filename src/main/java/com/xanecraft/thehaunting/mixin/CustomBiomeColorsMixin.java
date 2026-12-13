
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

        int red = (original >> 16) & 255;
        int green = (original >> 8) & 255;
        int blue = original & 255;

        // Blend toward a deep, natural blue-green.
        red = (int) (red * 0.88F + 65 * 0.12F);
        green = (int) (green * 0.88F + 105 * 0.12F);
        blue = (int) (blue * 0.88F + 85 * 0.12F);

        // Gently deepen the water without making it muddy.
        red = (int) (red * 0.96F);
        green = (int) (green * 0.96F);
        blue = (int) (blue * 0.96F);

        int result = (red << 16) | (green << 8) | blue;

        cir.setReturnValue(result);
    }
}
