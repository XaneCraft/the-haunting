
package com.xanecraft.thehaunting;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class SkeletonCorpseEntity extends Entity {

    public SkeletonCorpseEntity(
            EntityType<? extends SkeletonCorpseEntity> type,
            Level level
    ) {
        super(type, level);
        this.setNoGravity(true);
    }

    public int getCorpsePose() {
        return Math.floorMod(
                this.getUUID().getLeastSignificantBits(),
                7
        );
    }

    public boolean hasHelmet() {
    return Math.floorMod(
            this.getUUID().getMostSignificantBits(),
            4L
    ) == 0L;
}

    @Override
    public void tick() {
        super.tick();
        this.setDeltaMovement(0, 0, 0);
    }

    @Override
    protected void defineSynchedData(
            net.minecraft.network.syncher.SynchedEntityData.Builder builder
    ) {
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
