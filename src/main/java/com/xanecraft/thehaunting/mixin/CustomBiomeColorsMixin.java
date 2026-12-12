
package com.xanecraft.thehaunting.mixin;

import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
        targets = "fuzs.naturalwaters.common.client.renderer.CustomBiomeColors",
        remap = false
)
public class CustomBiomeColorsMixin {

    // Force the final water color to dark muddy brown.
    @Inject(
            method = "getAverageWaterColor(Lnet/minecraft/client/renderer/block/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;)I",
            at = @At("RETURN"),
            cancellable = true,
            remap = false
    )
    private void thehaunting$forceMuddyWaterColor(
            BlockAndTintGetter level,
            BlockPos pos,
            CallbackInfoReturnable<Integer> cir
    ) {
        cir.setReturnValue(0x30251A);
    }

    // Make the water almost completely opaque.
    @Inject(
            method = "getAverageWaterTransparency(Lnet/minecraft/client/renderer/block/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;)F",
            at = @At("RETURN"),
            cancellable = true,
            remap = false
    )
    private void thehaunting$makeWaterOpaque(
            BlockAndTintGetter level,
            BlockPos pos,
            CallbackInfoReturnable<Float> cir
    ) {
        cir.setReturnValue(0.95F);
    }
}
