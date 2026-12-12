
package com.xanecraft.thehaunting;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

@EventBusSubscriber(
        modid = TheHaunting.MOD_ID,
        bus = EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class RollingFogParticle extends SingleQuadParticle {

    protected RollingFogParticle(
            ClientLevel level,
            double x,
            double y,
            double z,
            double xd,
            double yd,
            double zd,
            net.minecraft.client.renderer.texture.TextureAtlasSprite sprite
    ) {
        super(level, x, y, z, xd, yd, zd, sprite);

        this.quadSize = 5.0F;
        this.alpha = 0.22F;

        this.rCol = 0.88F;
        this.gCol = 0.90F;
        this.bCol = 0.93F;

        this.friction = 0.98F;
        this.gravity = 0.0F;
        this.hasPhysics = false;

        this.setLifetime(180);
    }

    @Override
    public void tick() {
        super.tick();

        float progress = (float) this.age / (float) this.lifetime;

        if (progress < 0.2F) {
            this.alpha = 0.22F * (progress / 0.2F);
        } else if (progress > 0.75F) {
            this.alpha = 0.22F * ((1.0F - progress) / 0.25F);
        } else {
            this.alpha = 0.22F;
        }
    }

    @Override
    protected Layer getLayer() {
        return Layer.bySprite(this.sprite);
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(
                ModParticles.ROLLING_FOG.get(),
                Provider::new
        );
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {

        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(
                SimpleParticleType type,
                ClientLevel level,
                double x,
                double y,
                double z,
                double xd,
                double yd,
                double zd,
                RandomSource random
        ) {
            return new RollingFogParticle(
                    level,
                    x, y, z,
                    xd, yd, zd,
                    this.sprites.get(random)
            );
        }
    }
}
