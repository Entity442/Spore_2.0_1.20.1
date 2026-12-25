package com.Harbinger.Spore.Sentities.Matriarch;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.Sentities.BaseEntities.EvolvedInfected;
import com.Harbinger.Spore.Sentities.BaseEntities.Hyper;
import com.Harbinger.Spore.Sentities.BaseEntities.Infected;
import com.Harbinger.Spore.Sentities.Matriarch.Others.Cradle;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

import java.util.*;

public class CradleGrabTentacle {
    protected final Cradle matriarch;
    protected final List<Vec3> entities = new ArrayList<>();

    protected final Vec3 bodyOffset;
    protected final Vec3 tipOffset;

    private float idleTime;
    private static final float idleSpeed     = 0.035f;
    private static final float idleStrength  = 0.18f;
    private static final float idleFrequency = 0.45f;
    private Vec3 smoothedBasePos;
    private Vec3 smoothedTipPos  = null;

    private static final float BASE_LERP    = 0.25f;
    private static final float REBUILD_LERP = 0.30f;
    private static final float SEGMENT_LENGTH = 1.0f;

    public CradleGrabTentacle(Cradle matriarch, Vec3 bodyOffset, Vec3 tipOffset) {
        this.matriarch = matriarch;
        this.bodyOffset = bodyOffset;
        this.tipOffset = tipOffset;
    }


    public List<Vec3> getEntities() { return entities; }

    public Vec3 applyYaw(Vec3 offset) {
        float yawRad = matriarch.getYRot() * Mth.DEG_TO_RAD;
        return offset.yRot(-yawRad - Mth.HALF_PI);
    }


    public Vec3 getBaseWorldPos() {
        return matriarch.position().add(applyYaw(bodyOffset));
    }


    public Vec3 getTipWorldPos() {
        return matriarch.position().add(applyYaw(tipOffset));
    }

    public Vec3 getTipBasePos() { return getTipWorldPos(); }
    public Vec3 getBodyOffset() { return getBaseWorldPos(); }

    public int getBiomass(Entity entity){
        if (entity instanceof Hyper){
            return MatriarchConfig.SERVER.cradleHyperBiomass.get();
        }
        if (entity instanceof EvolvedInfected){
            return MatriarchConfig.SERVER.cradleEvoBiomass.get();
        }
        return MatriarchConfig.SERVER.cradleDefBiomass.get();
    }
    public Vec3 moveTowardsLocation(){
        if (entities.isEmpty()){
            return null;
        }
        boolean nonClient = !matriarch.level().isClientSide;
        Entity entity = matriarch.getSyncTarget();
        if (matriarch.isVehicle()){
            if (entity instanceof Infected infected && nonClient && infected.distanceToSqr(getBaseWorldPos()) < 4){
                matriarch.playSound(SoundEvents.GENERIC_EAT);
                matriarch.addBiomass(getBiomass(infected));
                infected.discard();
            }
            return getBaseWorldPos();
        }
        if (entity instanceof Infected infected){
            Vec3 tip = entities.get(0);
            Vec3 position = infected.position().subtract(tip);
            position.normalize();
            position.multiply(2,2,2);
            if (tip.distanceTo(infected.position()) < 2 && nonClient && infected.getVehicle() == null){
                infected.startRiding(matriarch,true);
            }
            return tip.add(position);
        }
        return null;
    }


    private Vec3 moveTipSmoothly(Vec3 current, Vec3 target) {
        Vec3 delta = target.subtract(current);
        double distance = delta.length();
        if (distance < 0.01D) return target;
        double speed = Mth.clamp(distance * 0.01D, 0.015D, 0.22D);
        return current.lerp(target, speed);
    }

    // ------------------------------------------------------------------
    private void maintainChain(Vec3 rawBase, Vec3 rawTip) {
        if (smoothedBasePos == null) smoothedBasePos = rawBase;
        if (smoothedTipPos  == null) smoothedTipPos  = rawTip;
        smoothedBasePos = smoothedBasePos.lerp(rawBase, BASE_LERP);

        double distance = smoothedBasePos.distanceTo(smoothedTipPos);
        int desiredSegments = Math.max(3, (int) Math.ceil(distance / SEGMENT_LENGTH * 1.5));

        if (entities.isEmpty()) {
            for (int i = 0; i < desiredSegments; i++) {
                double t = (double) i / (desiredSegments - 1);
                entities.add(smoothedTipPos.lerp(smoothedBasePos, t));
            }
            return;
        }

        if (desiredSegments != entities.size()) {
            List<Vec3> resampled = resampleChain(desiredSegments);
            while (entities.size() < desiredSegments) {
                // Grow at the base end.
                entities.add(entities.get(entities.size() - 1).lerp(smoothedBasePos, 0.5));
            }
            while (entities.size() > desiredSegments) {
                entities.remove(entities.size() - 1);
            }
            for (int i = 0; i < desiredSegments; i++) {
                entities.set(i, entities.get(i).lerp(resampled.get(i), REBUILD_LERP));
            }
        }
    }


    private List<Vec3> resampleChain(int targetCount) {
        List<Vec3> out = new ArrayList<>(targetCount);
        int n = entities.size();
        if (n == 0) return out;
        if (n == 1) {
            for (int i = 0; i < targetCount; i++) out.add(entities.get(0));
            return out;
        }
        double[] cumulative = new double[n];
        for (int i = 1; i < n; i++) {
            cumulative[i] = cumulative[i - 1] + entities.get(i).distanceTo(entities.get(i - 1));
        }
        double total = cumulative[n - 1];
        if (total < 1e-6) {
            for (int i = 0; i < targetCount; i++) out.add(entities.get(0));
            return out;
        }
        for (int k = 0; k < targetCount; k++) {
            double targetS = total * k / Math.max(1, targetCount - 1);
            int seg = 0;
            while (seg < n - 2 && cumulative[seg + 1] < targetS) seg++;
            double segLen = cumulative[seg + 1] - cumulative[seg];
            double localT = segLen < 1e-6 ? 0 : (targetS - cumulative[seg]) / segLen;
            out.add(entities.get(seg).lerp(entities.get(seg + 1), localT));
        }
        return out;
    }

    protected void applyIdleMovement() {
        idleTime += idleSpeed;
        if (entities.size() < 3) return;

        Vec3 base = entities.get(entities.size() - 1);
        Vec3 tip  = entities.get(0);
        Vec3 axis = tip.subtract(base);
        if (axis.lengthSqr() < 1e-6) return;
        axis = axis.normalize();

        Vec3 reference = Math.abs(axis.y) < 0.9 ? new Vec3(0, 1, 0) : new Vec3(1, 0, 0);
        Vec3 side = axis.cross(reference).normalize();
        Vec3 up   = axis.cross(side).normalize();

        int count = entities.size();
        for (int i = 1; i < count - 1; i++) {
            Vec3 point = entities.get(i);
            double progress = (double) i / (count - 1);
            double envelope = Math.sin(progress * Math.PI);

            double sway = Math.sin(idleTime + i * idleFrequency) * idleStrength * envelope;
            double secondary = Math.cos(idleTime * 0.7 + i * idleFrequency) * idleStrength * 0.5 * envelope;

            entities.set(i, point.add(side.scale(sway)).add(up.scale(secondary)));
        }
    }

    protected void moveSegmentTowards(int index, Vec3 target) {
        entities.set(index, target);
    }


    public void applyIK() {
        Vec3 basePos = getBaseWorldPos();
        Vec3 posTip = moveTowardsLocation();
        Vec3 rawTip  = posTip == null ? getTipBasePos() : posTip;
        if (smoothedTipPos == null) smoothedTipPos = rawTip;
        else smoothedTipPos = moveTipSmoothly(smoothedTipPos, rawTip);

        maintainChain(basePos, smoothedTipPos);
        if (entities.size() < 3) return;
        applyIdleMovement();

        int last = entities.size() - 1;

        entities.set(last, smoothedBasePos);

        for (int i = last - 1; i >= 0; i--) {
            Vec3 parent = entities.get(i + 1);
            Vec3 dir = entities.get(i).subtract(parent);
            if (dir.lengthSqr() < 1e-6) dir = new Vec3(SEGMENT_LENGTH, 0, 0);
            dir = dir.normalize().scale(SEGMENT_LENGTH);
            moveSegmentTowards(i, parent.add(dir));
        }

        entities.set(0, smoothedTipPos);

        for (int i = 1; i <= last; i++) {
            Vec3 parent = entities.get(i - 1);
            Vec3 dir = entities.get(i).subtract(parent);
            if (dir.lengthSqr() < 1e-6) dir = new Vec3(SEGMENT_LENGTH, 0, 0);
            dir = dir.normalize().scale(SEGMENT_LENGTH);
            moveSegmentTowards(i, parent.add(dir));
        }

    }

}