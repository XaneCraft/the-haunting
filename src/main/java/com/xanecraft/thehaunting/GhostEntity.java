package com.xanecraft.thehaunting;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

public class GhostEntity extends Mob {

    public GhostEntity(EntityType<? extends Mob> entityType, Level level) {
        super(entityType, level);
        this.setNoGravity(true);
        this.setSilent(true);
    }

    @Override
    public void tick() {
        super.tick();

        // Ghosts vanish when someone gets too close.
        if (!level().isClientSide()) {
            for (var player : level().players()) {
                if (distanceTo(player) < 5.0F) {
                    discard();
                    break;
                }
            }
        }
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean hurtServer(
            net.minecraft.server.level.ServerLevel level,
            net.minecraft.world.damagesource.DamageSource source,
            float amount
    ) {
        return false;
    }
}
