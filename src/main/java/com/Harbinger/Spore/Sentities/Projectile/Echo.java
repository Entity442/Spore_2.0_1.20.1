package com.Harbinger.Spore.Sentities.Projectile;

import com.Harbinger.Spore.Sentities.EvolvedInfected.Charger;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class Echo extends Projectile {
    private BlockPos pos;
    private boolean returning = false;
    private Vec3 velocity = Vec3.ZERO;
    private static final double SPEED = 0.25;

    public Echo(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    public void shoot(Vec3 direction) {
        velocity = direction.normalize().scale(SPEED);
    }

    @Override
    public void tick() {
        super.tick();

        if (level().isClientSide)
            return;

        if (!returning) {
            flyForward();
        } else {
            returnToOwner();
        }
        if (tickCount % 200 == 0){
            discard();
        }
    }

    private void flyForward() {
        Vec3 start = position();
        Vec3 end = start.add(velocity);

        HitResult result = ProjectileUtil.getHitResultOnMoveVector(
                this,
                this::canHitEntity
        );

        if (result.getType() != HitResult.Type.MISS) {
            onHit(result);
            return;
        }

        setPos(end);
    }

    private void returnToOwner() {
        Entity owner = getOwner();

        if (owner == null || !owner.isAlive()) {
            discard();
            return;
        }

        Vec3 target = owner.getEyePosition();
        Vec3 dir = target.subtract(position());

        if (dir.lengthSqr() < 0.25) {
            if (pos != null && owner instanceof Charger charger && level() instanceof ServerLevel serverLevel){
                charger.setTargetedLocation(serverLevel,pos);
            }
            discard();
            return;
        }

        dir = dir.normalize().scale(SPEED * 1.3);

        setPos(position().add(dir));
    }

    @Override
    protected void onHit(HitResult result) {
        returning = true;
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        Entity entity = result.getEntity();
        if (entity != getOwner()) {
            pos = entity.getOnPos();
        }

        returning = true;
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        returning = true;
    }

    @Override
    protected void defineSynchedData() {}

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        returning = tag.getBoolean("Returning");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putBoolean("Returning", returning);
    }
}