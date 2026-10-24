package com.Harbinger.Spore.Sentities.AI;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class PullGoal extends Goal {
    protected final Mob mob;
    private final double range;
    private final double range_min;

    public PullGoal(Mob mob, double range, double range_min) {
        this.mob = mob;
        this.range = range;
        this.range_min = range_min;
        this.setFlags(EnumSet.of(Goal.Flag.JUMP, Goal.Flag.MOVE));
    }

    public boolean canUse() {
        LivingEntity livingEntity = this.mob.getTarget();
        if (livingEntity != null) {
            double d0 = this.mob.distanceToSqr(livingEntity);
            if (this.mob.hasLineOfSight(livingEntity)){
                return false;
            }else if (livingEntity.isBlocking()){
                return false;
            }else if ((d0 < (mob.getBbWidth() + range)) && (d0 > (mob.getBbWidth() + range_min))) {
                if (!livingEntity.onGround()) {
                    return false;
                } else {
                    return livingEntity.getRandom().nextInt(reducedTickDelay(5)) == 0;
                }
            }
        }
        return false;
    }

    public boolean canContinueToUse() {
        if (this.mob.getTarget() != null){
        return !this.mob.getTarget().onGround();
        }
        return false;
    }

    @Override
    public void tick() {
        if (this.mob.getTarget() != null){
            this.mob.getLookControl().setLookAt(this.mob.getTarget(), 10.0F, (float) this.mob.getMaxHeadXRot());}
    }



    public void start() {
        LivingEntity living = this.mob.getTarget();
        if (living != null){
        Vec3 vec3 = living.getDeltaMovement();
        Vec3 vec31 = new Vec3(this.mob.getX() - living.getX(), this.mob.getY() - living.getY(),this.mob.getZ() - living.getZ() );
        if (vec31.lengthSqr() > 1.0E-7D) {
            vec31 = vec31.normalize().scale(1.5D).add(vec3.scale(0.75D));
        }
        this.mob.swing(InteractionHand.MAIN_HAND);
            living.setDeltaMovement(vec31.x, vec31.y, vec31.z);
        if (living instanceof Player){
            living.hurtMarked = true;}}
    }
}
