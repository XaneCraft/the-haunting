
package com.xanecraft.thehaunting.mixin;

import net.minecraft.client.particle.Particle;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.client.particle.SuspendedParticle$UnderwaterProvider")
public class UnderwaterParticleColorMixin {

    @Inject(
            method = "createParticle",
            at = @At("RETURN")
    )
    private void thehaunting$changeUnderwaterParticleColor(
            CallbackInfoReturnable<Particle> cir
    ) {
        cir.getReturnValue().setColor(
                0.34F,
                0.32F,
                0.16F
        );
    }
}
