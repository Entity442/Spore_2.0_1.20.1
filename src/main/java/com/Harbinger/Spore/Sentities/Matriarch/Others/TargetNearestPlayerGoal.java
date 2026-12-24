package com.Harbinger.Spore.Sentities.Matriarch.Others;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;

import java.util.EnumSet;


public class TargetNearestPlayerGoal extends Goal {

    private final Mob mob;
    private final double rangeSq;
    private final int recheckInterval;

    private int cooldown = 0;
    private ServerPlayer target;

    public TargetNearestPlayerGoal(Mob mob, double range, int recheckInterval) {
        this.mob = mob;
        this.rangeSq = range * range;
        this.recheckInterval = recheckInterval;
        this.setFlags(EnumSet.of(Flag.TARGET));
    }

    @Override
    public boolean canUse() {
        if (cooldown > 0) {
            cooldown--;
            return false;
        }
        cooldown = recheckInterval;

        if (!(mob.level() instanceof ServerLevel serverLevel)) return false;

        ServerPlayer best = null;
        double bestDistSq = rangeSq;

        for (ServerPlayer player : serverLevel.players()) {
            if (!isValidTarget(player)) continue;
            double d = mob.distanceToSqr(player);
            if (d < bestDistSq) {
                bestDistSq = d;
                best = player;
            }
        }

        this.target = best;
        return best != null;
    }

    @Override
    public boolean canContinueToUse() {
        if (target == null || !target.isAlive()) return false;
        if (!isValidTarget(target)) return false;
        return !(mob.distanceToSqr(target) > rangeSq);
    }

    @Override
    public void start() {
        mob.setTarget(target);
    }

    @Override
    public void tick() {
        // Keep the target if it's still valid; the goal re-evaluates in canUse via cooldown.
        if (target != null && target.isAlive() && isValidTarget(target)
                && mob.distanceToSqr(target) <= rangeSq) {
            mob.setTarget(target);
        } else {
            mob.setTarget(null);
        }
    }

    @Override
    public void stop() {
        // Don't necessarily clear the target here — other goals may want it.
        target = null;
    }

    private boolean isValidTarget(Player player) {
        if (player.isSpectator()) return false;
        if (player.getAbilities().instabuild) return false; // creative
        if (!player.isAlive()) return false;
        return true;
    }
}