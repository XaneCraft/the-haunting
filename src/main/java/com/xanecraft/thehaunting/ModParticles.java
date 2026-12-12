
package com.xanecraft.thehaunting;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModParticles {

    public static final DeferredRegister<SimpleParticleType> PARTICLE_TYPES =
            DeferredRegister.create(
                    Registries.PARTICLE_TYPE,
                    TheHaunting.MOD_ID
            );

    public static final Supplier<SimpleParticleType> ROLLING_FOG =
            PARTICLE_TYPES.register(
                    "rolling_fog",
                    () -> new SimpleParticleType(false)
            );
}
