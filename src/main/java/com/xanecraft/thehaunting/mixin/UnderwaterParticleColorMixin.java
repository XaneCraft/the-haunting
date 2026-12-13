
package com.xanecraft.thehaunting.mixin;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.SuspendedParticle;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SuspendedParticle.UnderwaterProvider.class)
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
