
package com.xanecraft.thehaunting;

import java.util.function.Supplier;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModParticles {

    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(
                    Registries.PARTICLE_TYPE,
                    TheHaunting.MOD_ID
            );

    public static final Supplier<SimpleParticleType> ROLLING_FOG =
            PARTICLE_TYPES.register(
                    "rolling_fog",
                    () -> new SimpleParticleType(false)
            );

    public static final Supplier<SimpleParticleType> WISPY_FOG =
            PARTICLE_TYPES.register(
                    "wispy_fog",
                    () -> new SimpleParticleType(false)
            );
}
