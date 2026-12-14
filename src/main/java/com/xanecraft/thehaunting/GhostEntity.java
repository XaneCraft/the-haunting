
package com.xanecraft.thehaunting;

import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class GhostEntity extends Entity {

    private static final double VANISH_DISTANCE = 5.0;

    public GhostEntity(EntityType<? extends GhostEntity> type, Level level) {
        super(type, level);
        this.setNoGravity(true);
    }

    @Override
    public void tick() {
        super.tick();

        if (!this.level().isClientSide()) {
            for (Player player : this.level().players()) {
                if (this.distanceToSqr(player)
                        < VANISH_DISTANCE * VANISH_DISTANCE) {
                    this.discard();
                    break;
                }
            }
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
    }

    @Override
    public boolean hurtServer(
            ServerLevel level,
            DamageSource damageSource,
            float amount
    ) {
        return false;
    }

    @Override
    public boolean isPickable() {
        return false;
    }
}
