package com.Harbinger.Spore.Sentities.Projectile;

import com.Harbinger.Spore.Sentities.EvolvedInfected.Charger;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.NotNull;

public class Echo extends Projectile {
    private BlockPos pos;
    private boolean returning = false;
    private final Vec3 velocity = Vec3.ZERO;
    private static final double SPEED = 0.25;

    public Echo(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    public void shoot(Vec3 direction) {
        setDeltaMovement(direction.normalize().scale(SPEED));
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
            this.remove(RemovalReason.DISCARDED);
        }
    }

    private void flyForward() {
        HitResult hit = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);

        if (hit.getType() != HitResult.Type.MISS) {
            onHit(hit);
            return;
        }

        move(MoverType.SELF, getDeltaMovement());
    }

    private void returnToOwner() {
        Entity owner = getOwner();

        if (owner == null || !owner.isAlive()) {
            discard();
            return;
        }
        Vec3 dir = owner.getEyePosition()
                .subtract(position())
                .normalize();

        setDeltaMovement(dir.scale(SPEED));

        move(MoverType.SELF, getDeltaMovement());

        if (dir.lengthSqr() < 0.25) {
            if (pos != null && owner instanceof Charger charger && level() instanceof ServerLevel serverLevel){
                charger.setTargetedLocation(serverLevel,pos);
            }
            discard();
        }

    }

    @Override
    protected void onHit(HitResult result) {
        returning = true;
        pos = BlockPos.containing(result.getLocation());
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
    public @NotNull Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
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