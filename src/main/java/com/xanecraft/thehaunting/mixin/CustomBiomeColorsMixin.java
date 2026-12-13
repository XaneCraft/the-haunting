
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
        // Dark, muddy brown-green water.
        cir.setReturnValue(0x302F20);
    }

    @Inject(
            method = "getSkyColor",
            at = @At("RETURN"),
            cancellable = true
    )
    private void thehaunting$changeSkyColor(
            CallbackInfoReturnable<Integer> cir
    ) {
        // Muted, overcast grey sky.
        cir.setReturnValue(0x777B80);
    }
}
