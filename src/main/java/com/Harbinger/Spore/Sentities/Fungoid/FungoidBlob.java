package com.Harbinger.Spore.Sentities.Fungoid;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Sentities.AI.HybridPathNavigation;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import com.Harbinger.Spore.Sentities.MovementControls.WaterXlandMovement;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fluids.FluidType;

import java.util.EnumSet;

public class FungoidBlob extends UtilityEntity {
    public static final EntityDataAccessor<Integer> UNWIND = SynchedEntityData.defineId(FungoidBlob.class, EntityDataSerializers.INT);
    public FungoidBlob(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.moveControl = new WaterXlandMovement(this);
        this.navigation = new HybridPathNavigation(this,this.level());
    }
    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(UNWIND,20);
    }

    public void tickUnwind(){
        int i = entityData.get(UNWIND);
        if (i > 0){
            entityData.set(UNWIND,i-1);
        }
    }
    public boolean unWound(){return entityData.get(UNWIND) <= 0;}
    public int getWound(){return entityData.get(UNWIND);}
    @Override
    public void tick() {
        super.tick();
        tickUnwind();
        if (tickCount % 40 == 0 && getHealth() < getMaxHealth()){
            this.heal(1f);
        }
    }

    @Override
    public boolean canDrownInFluidType(FluidType type) {
        return false;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MatriarchConfig.SERVER.blobHp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.ARMOR, MatriarchConfig.SERVER.blobArmor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.addTargettingGoals();
        this.goalSelector.addGoal(1,new FleeUntilUnseenGoal(this));
        this.goalSelector.addGoal(3,new RandomStrollGoal(this,1));
    }

    private static class FleeUntilUnseenGoal extends Goal {

        private final PathfinderMob mob;
        private final double speedModifier;
        private final int maxFleeTicks;
        private final double fleeDistance;

        private LivingEntity target;
        private Vec3 fleePos;
        private int fleeTicks;

        public FleeUntilUnseenGoal(PathfinderMob mob, double speedModifier, int maxFleeTicks, double fleeDistance) {
            this.mob = mob;
            this.speedModifier = speedModifier;
            this.maxFleeTicks = maxFleeTicks;
            this.fleeDistance = fleeDistance;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        public FleeUntilUnseenGoal(PathfinderMob mob) {
            this(mob, 1.4D, 100, 16.0D);
        }

        @Override
        public boolean canUse() {
            LivingEntity t = this.mob.getTarget();
            if (t == null || !t.isAlive()) return false;
            if (!t.hasLineOfSight(this.mob)) return false;

            Vec3 away = DefaultRandomPos.getPosAway(this.mob, 16, 7, t.position());
            if (away == null) return false;

            this.target = t;
            this.fleePos = away;
            return true;
        }

        @Override
        public boolean canContinueToUse() {
            if (this.target == null || !this.target.isAlive()) return false;
            if (this.mob.getTarget() != this.target) return false;
            if (!this.target.hasLineOfSight(this.mob)) return false;
            if (this.fleeTicks >= this.maxFleeTicks) return false;

            return !this.mob.getNavigation().isDone();
        }

        @Override
        public void start() {
            this.fleeTicks = 0;
            if (this.target != null) {
                Vec3 away = this.mob.position().subtract(this.target.position()).normalize();
                this.fleePos = this.mob.position().add(away.scale(this.fleeDistance));
            }
            this.mob.getNavigation().moveTo(this.fleePos.x, this.fleePos.y, this.fleePos.z, this.speedModifier);
        }

        @Override
        public void tick() {
            this.fleeTicks++;
            if (this.target != null) {
                this.mob.getLookControl().setLookAt(
                        this.mob.getX() + (this.mob.getX() - this.target.getX()),
                        this.mob.getEyeY(),
                        this.mob.getZ() + (this.mob.getZ() - this.target.getZ())
                );
            }
            if (this.fleeTicks % 20 == 0) {
                this.mob.getNavigation().moveTo(this.fleePos.x, this.fleePos.y, this.fleePos.z, this.speedModifier);
            }
        }

        @Override
        public void stop() {
            this.target = null;
            this.fleePos = null;
            this.mob.getNavigation().stop();
        }
    }
}
