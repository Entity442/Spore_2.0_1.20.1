package com.Harbinger.Spore.Sentities.Matriarch;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class MatriarchOffensiveTentacles {
    protected final RandomSource randomSource = RandomSource.create();
    protected final Matriarch matriarch;
    protected final List<Vec3> entities = new ArrayList<>();
    protected final Vec3 bodyOffset;
    protected final Vec3 tipOffset;
    private float idleTime;
    private static final float idleSpeed = 0.035f;
    private static final float idleStrength = 0.18f;
    private static final float idleFrequency = 0.45f;
    public MatriarchOffensiveTentacles(Matriarch matriarch, Vec3 bodyOffset, Vec3 tipOffset) {
        this.matriarch = matriarch;
        this.bodyOffset = bodyOffset;
        this.tipOffset = tipOffset;
    }
    public List<Vec3> getEntities(){
        return entities;
    }

    public Vec3 applyYaw(Vec3 offset) {
        float yawRad = matriarch.getYRot() * Mth.DEG_TO_RAD;
        return offset.yRot(-yawRad - Mth.HALF_PI);
    }

    public Vec3 getTipBasePos() {
        Vec3 pivot = matriarch.position();
        return pivot.add(applyYaw(tipOffset));
    }

    public Vec3 getBodyOffset() {
        Vec3 pivot = matriarch.position();
        return pivot.add(applyYaw(bodyOffset));
    }

    public float getSegmentThickness(int index) {
        float progress = (float) index / (entities.size() - 1);

        return Mth.lerp(progress, 4.0f, 0.5f);
    }

    protected void applyIdleMovement() {
        idleTime += idleSpeed;

        if (entities.size() < 3) return;

        Vec3 base = entities.get(0);
        Vec3 tip = entities.get(entities.size() - 1);

        Vec3 axis = tip.subtract(base);
        if (axis.lengthSqr() < 0.0001) return;

        axis = axis.normalize();

        Vec3 reference = Math.abs(axis.y) < 0.9
                ? new Vec3(0, 1, 0)
                : new Vec3(1, 0, 0);

        Vec3 side = axis.cross(reference).normalize();
        Vec3 up = axis.cross(side).normalize();

        int count = entities.size();

        for (int i = 1; i < count - 1; i++) {
            Vec3 point = entities.get(i);

            double progress = (double) i / (count - 1);
            double envelope = Math.sin(progress * Math.PI);

            double sway = Math.sin(idleTime + i * idleFrequency)
                    * idleStrength * envelope;

            double secondary = Math.cos(idleTime * 0.7 + i * idleFrequency)
                    * idleStrength * 0.5 * envelope;

            Vec3 offset = side.scale(sway).add(up.scale(secondary));

            entities.set(i, point.add(offset));
        }
    }
    protected void moveSegmentTowards(int index, Vec3 target) {
        entities.set(index,target);
    }
    public void applyIK() {
        Vec3 basePos = getBodyOffset();
        Vec3 tip = getTipBasePos();
        rebuildChain(basePos, tip);
        if (entities.size() < 3) return;
        applyIdleMovement();
        moveSegmentTowards(entities.size()-1, tip);
        for (int i = entities.size() - 2; i >= 0; i--) {
            Vec3 nextPos = entities.get(i + 1);
            Vec3 dir = entities.get(i).subtract(nextPos);

            float segmentLength = 1.0f;
            if (dir.lengthSqr() > 0.0001f) {
                dir = dir.normalize().scale(segmentLength);
            } else {
                dir = new Vec3(segmentLength, 0, 0);
            }

            Vec3 solvedPos = nextPos.add(dir);
            moveSegmentTowards(i, solvedPos);
        }
        entities.set(0,basePos);

        for (int i = 1; i < entities.size(); i++) {
            Vec3 prevPos = entities.get(i - 1);
            Vec3 dir = entities.get(i).subtract(prevPos);

            float segmentLength = 1;
            if (dir.lengthSqr() > 0.0001f) {
                dir = dir.normalize().scale(segmentLength);
            } else {
                dir = new Vec3(segmentLength, 0, 0);
            }

            Vec3 solvedPos = prevPos.add(dir);
            moveSegmentTowards(i, solvedPos);
        }
    }
    private void rebuildChain(Vec3 start, Vec3 end){

        double distance = start.distanceTo(end);

        int desiredSegments = (int)(distance * 1.5);
        if(desiredSegments == entities.size()) return;

        entities.clear();

        for(int i = 0; i < desiredSegments; i++){

            double t = (double)i/(desiredSegments-1);

            entities.add(new Vec3(
                    Mth.lerp(t,start.x,end.x),
                    Mth.lerp(t,start.y,end.y),
                    Mth.lerp(t,start.z,end.z)
            ));
        }
    }
}
