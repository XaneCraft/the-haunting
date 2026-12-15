
package com.xanecraft.thehaunting;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class SkeletonCorpseEntity extends Entity {

    private static final EntityDataAccessor<Integer> CORPSE_POSE =
            SynchedEntityData.defineId(
                    SkeletonCorpseEntity.class,
                    EntityDataSerializers.INT
            );

    public SkeletonCorpseEntity(
            EntityType<? extends SkeletonCorpseEntity> type,
            Level level
    ) {
        super(type, level);
        this.setNoGravity(true);

        if (!level.isClientSide()) {
            this.entityData.set(
                    CORPSE_POSE,
                    this.getRandom().nextInt(4)
            );

            this.setYRot(this.getRandom().nextFloat() * 360.0F);
        }
    }

    public int getCorpsePose() {
        return this.entityData.get(CORPSE_POSE);
    }

    @Override
    public void tick() {
        super.tick();
        this.setDeltaMovement(0, 0, 0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(CORPSE_POSE, 0);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        this.entityData.set(
                CORPSE_POSE,
                input.getIntOr("CorpsePose", 0)
        );
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        output.putInt("CorpsePose", this.getCorpsePose());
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
