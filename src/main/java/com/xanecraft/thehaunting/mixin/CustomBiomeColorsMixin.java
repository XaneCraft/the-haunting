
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
    private static void thehaunting$makeWaterMuddy(
            Biome biome,
            double x,
            double z,
            CallbackInfoReturnable<Integer> cir
    ) {
        // Fixed dark muddy brown water color.
        cir.setReturnValue(0x30251A);
    }
}
