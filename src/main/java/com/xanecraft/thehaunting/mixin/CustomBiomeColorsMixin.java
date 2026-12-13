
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

        // Gently blend the original biome color with earthy olive.
        red = (int) (red * 0.85F + 102 * 0.15F);
        green = (int) (green * 0.85F + 112 * 0.15F);
        blue = (int) (blue * 0.85F + 75 * 0.15F);

        // Slightly darken the final color.
        red = (int) (red * 0.94F);
        green = (int) (green * 0.94F);
        blue = (int) (blue * 0.94F);

        int result = (red << 16) | (green << 8) | blue;

        cir.setReturnValue(result);
    }
}
