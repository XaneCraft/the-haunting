
package com.xanecraft.thehaunting.mixin;

import net.minecraft.world.level.biome.Biome;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Biome.class)
public class CustomBiomeColorsMixin {

    private static final int HAUNTING_WATER_COLOR = 0x302F20;

    @Inject(
            method = "getWaterColor",
            at = @At("RETURN"),
            cancellable = true
    )
    private void thehaunting$changeWaterColor(
            CallbackInfoReturnable<Integer> cir
    ) {
        cir.setReturnValue(HAUNTING_WATER_COLOR);
    }

    @Inject(
            method = "getWaterFogColor",
            at = @At("RETURN"),
            cancellable = true
    )
    private void thehaunting$changeWaterFogColor(
            CallbackInfoReturnable<Integer> cir
    ) {
        cir.setReturnValue(HAUNTING_WATER_COLOR);
    }
}
