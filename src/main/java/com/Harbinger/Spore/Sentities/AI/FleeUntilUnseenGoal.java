package com.Harbinger.Spore.Sentities.AI;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.phys.Vec3;
import java.util.EnumSet;
public class FleeUntilUnseenGoal extends Goal {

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