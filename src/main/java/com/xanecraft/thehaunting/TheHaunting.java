


package com.xanecraft.thehaunting;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(TheHaunting.MOD_ID)
public class TheHaunting {

    public static final String MOD_ID = "thehaunting";

    public TheHaunting(IEventBus modEventBus) {

        ModSounds.SOUND_EVENTS.register(modEventBus);
        ModParticles.PARTICLE_TYPES.register(modEventBus);
        ModEntities.ENTITY_TYPES.register(modEventBus);

        modEventBus.addListener(
                RollingFogParticle::registerParticleProviders
        );

        modEventBus.addListener(
                WispyFogParticle::registerParticleProviders
        );

        System.out.println("[The Haunting] The darkness is waiting...");
    }
}
