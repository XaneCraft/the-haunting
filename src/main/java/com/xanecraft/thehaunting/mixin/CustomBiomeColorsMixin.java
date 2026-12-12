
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
        int original = cir.getReturnValue();

        int red = (original >> 16) & 255;
        int green = (original >> 8) & 255;
        int blue = original & 255;
        int alpha = original & 0xFF000000;

        red = (int) (red * 0.10F + 35 * 0.90F);
        green = (int) (green * 0.10F + 29 * 0.90F);
        blue = (int) (blue * 0.10F + 20 * 0.90F);

        int muddyColor = alpha | (red << 16) | (green << 8) | blue;

        cir.setReturnValue(muddyColor);
    }

    @Inject(
            method = "getAverageWaterTransparency(Lnet/minecraft/client/renderer/block/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;)F",
            at = @At("RETURN"),
            cancellable = true,
            remap = false
    )
    private static void thehaunting$makeWaterOpaque(
            net.minecraft.client.renderer.block.BlockAndTintGetter level,
            net.minecraft.core.BlockPos pos,
            CallbackInfoReturnable<Float> cir
    ) {
        cir.setReturnValue(0.95F);
    }
}
