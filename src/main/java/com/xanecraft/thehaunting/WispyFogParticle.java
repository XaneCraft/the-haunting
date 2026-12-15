
package com.xanecraft.thehaunting;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

public class WispyFogParticle extends SingleQuadParticle {

    private final double driftAngle;
    private final double driftSpeed;

    protected WispyFogParticle(
            ClientLevel level,
            double x,
            double y,
            double z,
            double xd,
            double yd,
            double zd,
            TextureAtlasSprite sprite,
            RandomSource random
    ) {
        super(level, x, y, z, xd, yd, zd, sprite);

        // Much smaller particles keep the fog close to the ground.
        this.quadSize = 0.8F + random.nextFloat() * 0.3F;
        this.alpha = 0.16F;

        this.rCol = 0.78F;
        this.gCol = 0.81F;
        this.bCol = 0.84F;

        this.friction = 0.96F;
        this.gravity = 0.0F;
        this.hasPhysics = false;

        this.driftAngle = random.nextDouble() * Math.PI * 2.0;
        this.driftSpeed = 0.006 + random.nextDouble() * 0.008;

        this.setLifetime(180 + random.nextInt(100));
    }

    @Override
    public void tick() {
        super.tick();

        if (this.removed) {
            return;
        }

        double curl = Math.sin(this.age * 0.035 + this.driftAngle)
                * 0.004;

        this.xd = Math.cos(this.driftAngle + curl) * this.driftSpeed;
        this.zd = Math.sin(this.driftAngle + curl) * this.driftSpeed;
        this.yd = 0.0;

        float progress = (float) this.age / (float) this.lifetime;

        if (progress < 0.2F) {
            this.alpha = 0.16F * (progress / 0.2F);
        } else if (progress > 0.75F) {
            this.alpha = 0.16F * ((1.0F - progress) / 0.25F);
        } else {
            this.alpha = 0.16F;
        }
    }

    @Override
    protected Layer getLayer() {
        return Layer.bySprite(this.sprite);
    }

    public static void registerParticleProviders(
            RegisterParticleProvidersEvent event
    ) {
        event.registerSpriteSet(
                ModParticles.WISPY_FOG.get(),
                Provider::new
        );
    }

    public static class Provider
            implements ParticleProvider<SimpleParticleType> {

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
            return new WispyFogParticle(
                    level,
                    x, y, z,
                    xd, yd, zd,
                    this.sprites.get(random),
                    random
            );
        }
    }
}
