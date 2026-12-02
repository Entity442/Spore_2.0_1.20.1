package com.Harbinger.Spore.Sentities.Matriarch;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

import java.util.Arrays;

public class IkMatriarchCoolingTendrils {
    protected final RandomSource randomSource = RandomSource.create();
    protected final Matriarch owner;
    protected final IkMatriarchBody body;
    protected final int bodyPart;
    protected final Vec3[] entities;
    protected final Vec3 defaultBodyOffset;
    protected final Vec3 defaultLimbOffset;
    protected final float[] sizes;
    protected final String id;
    protected final float[] wiggleTimers;
    protected final float[] wiggleSpeeds;
    protected final float[] wiggleAmplitudes;
    protected final float[] wiggleOffsets;
    protected final Vec3[] segmentVelocities;
    protected final float[] targetYaws;
    protected final float[] currentYaws;
    protected final MatriarchMultipart[] hitboxes;
    protected final Vec3[] velocities;
    protected Vec3 sitPosition = null;
    protected Vec3 lastSitPosition = null;
    protected Vec3 lastOwnerPosition = Vec3.ZERO;
    protected Vec3 ownerMovementDelta = Vec3.ZERO;
    protected float lastYaw = 0;
    protected float yawDelta = 0;
    protected float pitchDelta;
    protected int size;

    public IkMatriarchCoolingTendrils(Matriarch owner,IkMatriarchBody body,int bodyPart, int amount,int id, Vec3 defaultBodyOffset,
                                      Vec3 defaultLimbOffset) {
        this.owner = owner;
        this.body = body;
        this.bodyPart = bodyPart;
        this.entities = new Vec3[amount];
        this.wiggleTimers = new float[amount];
        this.wiggleSpeeds = new float[amount];
        this.wiggleAmplitudes = new float[amount];
        this.wiggleOffsets = new float[amount];
        this.segmentVelocities = new Vec3[amount];
        this.targetYaws = new float[amount];
        this.currentYaws = new float[amount];
        this.hitboxes = new MatriarchMultipart[amount];
        this.sizes = new float[amount];
        this.velocities = new Vec3[]{Vec3.ZERO,Vec3.ZERO,Vec3.ZERO};
        this.id = "c_tentacle"+id+"_";
        for(int i = 0; i < amount; i++){
            entities[i] = new Vec3(0,0,0);
            wiggleSpeeds[i] = 0.5f + randomSource.nextFloat() * getWiggleSpeed();
            wiggleAmplitudes[i] = 0.02f + randomSource.nextFloat() * getWiggleAmplitude();
            wiggleOffsets[i] = randomSource.nextFloat() * (float)Math.PI * 2;
            wiggleTimers[i] = randomSource.nextFloat() * 100;
            segmentVelocities[i] = new Vec3(0, 0, 0);
            targetYaws[i] = 0;
            currentYaws[i] = 0;
            float size = 1.0f - (0.8f * (i / (float)(amount - 1)));
            hitboxes[i] = new MatriarchMultipart(owner,this.id + i,size,size);
            sizes[i] = size;
        }
        this.defaultBodyOffset = defaultBodyOffset;
        this.defaultLimbOffset = defaultLimbOffset;
        owner.tempList.addAll(Arrays.asList(hitboxes));
        owner.cooling_tentacles.add(this);
    }

    public float[] getSizes(){
        return sizes;
    }

    public float getWiggleSpeed(){
        return 0.45f;
    }

    public float getWiggleAmplitude(){
        return 0.1f;
    }

    protected void updateWiggleTimers() {
        for (int i = 0; i < wiggleTimers.length; i++) {
            wiggleTimers[i] += 0.05f * wiggleSpeeds[i];
            if (wiggleTimers[i] > 1000) wiggleTimers[i] -= 1000;
        }
    }

    protected void applyIdleWiggle() {
        RandomSource rand = this.randomSource;
        for (int i = 1; i < entities.length - 1; i++) {
            Vec3 current = entities[i];
            float time = wiggleTimers[i] + wiggleOffsets[i];
            float xWiggle = (float)Math.sin(time * 0.7f) * wiggleAmplitudes[i];
            float yWiggle = (float)Math.sin(time * 1.2f + 1.5f) * wiggleAmplitudes[i] * 0.8f;
            float zWiggle = (float)Math.sin(time * 0.9f + 2.0f) * wiggleAmplitudes[i] * 0.6f;

            if (rand.nextFloat() < 0.05f) {
                xWiggle += (rand.nextFloat() - 0.5f) * 0.02f;
                yWiggle += (rand.nextFloat() - 0.5f) * 0.01f;
                zWiggle += (rand.nextFloat() - 0.5f) * 0.02f;
            }

            entities[i] = current.add(xWiggle, yWiggle, zWiggle);
        }
    }

    public Vec3[] getEntities() {
        return entities;
    }

    protected Vec3 calculateAngularVelocity(Vec3 pos, Vec3 pivot, float yaw, float pitch, float influence) {

        Vec3 rel = pos.subtract(pivot).scale(influence);

        double yawRad = yaw * Mth.DEG_TO_RAD;
        double pitchRad = pitch * Mth.DEG_TO_RAD;

        Vec3 yawVel = new Vec3(
                -yawRad * rel.z,
                0,
                yawRad * rel.x
        );

        Vec3 pitchVel = new Vec3(
                0,
                pitchRad * rel.z,
                -pitchRad * rel.y
        );

        return yawVel.add(pitchVel);
    }

    protected void applyMovement() {
        if (entities.length < 3){
            return;
        }
        for (int i = 0; i < 3; i++) {
            float t = (float)i / 3;

            float followStrength = Mth.lerp(t, 0.15f, 0.65f);

            Vec3 translational = ownerMovementDelta.scale(followStrength);

            Vec3 rotational = calculateAngularVelocity(
                    entities[i],
                    body.getCuppleOffsets()[bodyPart],
                    yawDelta * 0.25f,
                    pitchDelta * 0.25f,
                    t
            );

            Vec3 force = translational.add(rotational);

            velocities[i] = velocities[i]
                    .scale(0.82f)
                    .add(force);

            float maxVel = Mth.lerp(t, 0.2f, 0.9f);

            if (velocities[i].lengthSqr() > maxVel * maxVel) {
                velocities[i] = velocities[i].normalize().scale(maxVel);
            }

            entities[i] = entities[i].add(velocities[i]);
        }
    }

    public Vec3 applyYaw(Vec3 offset) {
        float spinRad = (owner.getRotation() - 270) * Mth.DEG_TO_RAD;
        return offset.yRot(spinRad);
    }
    public int getSize(){return size;}

    public Vec3 getHeadBasePos() {
        return body.getCuppleOffsets()[bodyPart].add(applyYaw(defaultLimbOffset));
    }
    public Vec3 getStartBasePos() {
        return body.getCuppleOffsets()[bodyPart].add(applyYaw(defaultLimbOffset.add(-2,2,0)));
    }
    public Vec3 getBodyOffset() {
        return body.getCuppleOffsets()[bodyPart].add(applyYaw(defaultBodyOffset));
    }

    protected void moveSegmentTowards(int index, Vec3 target) {
        entities[index] = (target);
    }

    protected void moveTipTowards(Vec3 target) {
        int tip = entities.length - 1;
        Vec3 currentPos = entities[tip];
        entities[tip] = currentPos.lerp(target, 0.15f);
    }
    protected void moveStartTowards(Vec3 target) {
        if (entities.length < 3){
            return;
        }
        Vec3 currentPos = entities[3];
        entities[3] = currentPos.lerp(target, 0.05f);
    }


    protected void updateOwnerMovementDelta() {
        Vec3 currentOwnerPos = body.getCuppleOffsets()[bodyPart];
        ownerMovementDelta = currentOwnerPos.subtract(lastOwnerPosition);
        lastOwnerPosition = currentOwnerPos;
        float currentYaw = (owner.getRotation() - 270) * Mth.DEG_TO_RAD;
        yawDelta = Mth.wrapDegrees(currentYaw - lastYaw);
        lastYaw = currentYaw;
    }

    protected Vec3 rotateAroundYaw(Vec3 pos, Vec3 pivot, float degrees) {
        double rad = degrees * Mth.DEG_TO_RAD;
        Vec3 rel = pos.subtract(pivot);
        Vec3 rotated = rel.yRot((float)-rad);
        return pivot.add(rotated);
    }

    // Apply progressive rotational lag - farther segments lag more
    protected void applyBodySpin() {
        if (Math.abs(yawDelta) < 0.001f) {
            // Gradually return tail to neutral position when not spinning
            for (int i = 1; i < entities.length; i++) {
                float t = (float) i / (entities.length - 1);
                float returnSpeed = 0.05f * (1 - t * 0.5f); // Tip returns slower
                currentYaws[i] = currentYaws[i] * (1 - returnSpeed);
                targetYaws[i] = targetYaws[i] * (1 - returnSpeed);
            }
            return;
        }

        int lastSegment = entities.length - 1;

        // Update target yaws with progressive delay
        for (int i = 1; i < entities.length; i++) {
            // Calculate delay factor - farther segments have more delay
            float t = (float) i / lastSegment; // 0 = base, 1 = tip
            float delayFactor = t * t; // Quadratic increase for more dramatic lag at tip

            // Base segment follows owner almost instantly, tip lags significantly
            float followSpeed = 1.0f - (delayFactor * 0.9f);
            followSpeed = Math.max(0.1f, followSpeed);

            // Update target yaw with delay
            targetYaws[i] = targetYaws[i] * (1 - followSpeed) + yawDelta * followSpeed;

            // Clamp to prevent extreme angles
            float maxAngle = 45.0f * (1 + t); // Tip can bend more
            targetYaws[i] = Mth.clamp(targetYaws[i], -maxAngle, maxAngle);

            // Smoothly interpolate current yaw toward target
            float smoothSpeed = 0.3f - (t * 0.15f); // Tip moves slower
            currentYaws[i] = currentYaws[i] * (1 - smoothSpeed) + targetYaws[i] * smoothSpeed;
        }

        // Apply rotation to each segment with its own lag value
        for (int i = 1; i < entities.length; i++) {
            float t = (float) i / lastSegment;

            // Apply the delayed rotation to this segment
            if (Math.abs(currentYaws[i]) > 0.01f) {
                // Rotate around the previous segment's position for natural chain motion
                Vec3 rotationPivot = entities[i - 1];
                entities[i] = rotateAroundYaw(entities[i], rotationPivot, currentYaws[i]);

                // Add some velocity for fluid motion
                float tSquared = t * t;
                float rotationalInfluence = tSquared * 0.5f;
                Vec3 tangentialVel = calculateTangentialVelocity(entities[i], rotationPivot, currentYaws[i], rotationalInfluence);
                segmentVelocities[i] = segmentVelocities[i].add(tangentialVel);

                // Cap velocity for tip
                float maxVel = 0.8f + t;
                if (segmentVelocities[i].length() > maxVel) {
                    segmentVelocities[i] = segmentVelocities[i].normalize().scale(maxVel);
                }
            }
        }

        // Apply damping to velocities
        for (int i = 1; i < segmentVelocities.length; i++) {
            float t = (float) i / lastSegment;
            float damping = 0.92f - (t * 0.04f); // Tip has less damping for more swing
            segmentVelocities[i] = segmentVelocities[i].scale(damping);
            entities[i] = entities[i].add(segmentVelocities[i]);
        }

        // Apply rotation to sit positions with maximum lag
        if (sitPosition != null && entities.length > 0) {
            Vec3 basePivot = entities[0];
            float tipLag = 0.95f; // Maximum lag for sit position
            float delayedYaw = yawDelta * (1 - tipLag);
            sitPosition = rotateAroundYaw(sitPosition, basePivot, delayedYaw);
        }

        if (lastSitPosition != null && entities.length > 0) {
            Vec3 basePivot = entities[0];
            float tipLag = 0.95f;
            float delayedYaw = yawDelta * (1 - tipLag);
            lastSitPosition = rotateAroundYaw(lastSitPosition, basePivot, delayedYaw);
        }
    }

    // Helper to calculate tangential velocity from rotation
    protected Vec3 calculateTangentialVelocity(Vec3 pos, Vec3 pivot, float angularVelocity, float strength) {
        if (Math.abs(angularVelocity) < 0.01f) return Vec3.ZERO;

        Vec3 relativePos = pos.subtract(pivot);
        double rad = angularVelocity * Mth.DEG_TO_RAD;

        // Tangential velocity = angular velocity × radius

        return new Vec3(
                -rad * relativePos.z * strength,
                0,
                rad * relativePos.x * strength
        );
    }
    public boolean shouldShrink(){
        if (bodyPart == 0){
            return owner.getSegment1HPR();
        }
        if (bodyPart == 1){
            return owner.getSegment2HPR();
        }
        if (bodyPart == 2){
            return owner.getSegment3HPR();
        }
        if (bodyPart == 3){
            return owner.getSegment4HPR();
        }
        return false;
    }
    protected void handleShrink(){
        boolean val = shouldShrink();
        if (val && size > 0){
            size--;
        }else{
            if (size < entities.length){
                size++;
            }
        }
    }
    public boolean isFullSize(){return size == entities.length;}
    public void applySmoke(){
        if (owner.level().isClientSide && size > 0 && owner.getHeat() > Matriarch.STOP_HEALING_HEAT){
            for (int i = 0;i<size;i++){
                Vec3 entity = entities[i];
                owner.level().addParticle(ParticleTypes.SMOKE,entity.x,entity.y,entity.z,0,0.1,0);
            }
        }
    }

    public void applyIK() {
        updateOwnerMovementDelta();
        if (entities == null || entities.length == 0) return;


        Vec3 basePos = getBodyOffset();
        Vec3 defaultTipPos = sitPosition == null ? getHeadBasePos() : sitPosition;
        handleShrink();
        applyBodySpin();
        applySmoke();
        moveTipTowards(defaultTipPos);
        moveStartTowards(getStartBasePos());

        // Forward pass (root to tip) - maintain segment lengths
        for (int i = entities.length - 2; i >= 0; i--) {
            Vec3 nextPos = entities[i + 1];
            Vec3 dir = entities[i].subtract(nextPos);

            float segmentLength = 1.0f;
            if (dir.lengthSqr() > 0.0001f) {
                dir = dir.normalize().scale(segmentLength);
            } else {
                dir = new Vec3(segmentLength, 0, 0);
            }

            Vec3 solvedPos = nextPos.add(dir);
            moveSegmentTowards(i, solvedPos);
        }

        // Ensure root is at correct position
        entities[0] = basePos;

        // Backward pass (tip to root) - refine positions
        for (int i = 1; i < entities.length; i++) {
            Vec3 prevPos = entities[i - 1];
            Vec3 dir = entities[i].subtract(prevPos);

            float segmentLength = 1.0f;
            if (dir.lengthSqr() > 0.0001f) {
                dir = dir.normalize().scale(segmentLength);
            } else {
                dir = new Vec3(segmentLength, 0, 0);
            }

            Vec3 solvedPos = prevPos.add(dir);
            moveSegmentTowards(i, solvedPos);
        }
        applyMovement();
        applyIdleWiggle();
        updateWiggleTimers();

        for (int i = 0;i<entities.length;i++){
            boolean val = shouldShrink();
            MatriarchMultipart multipart = hitboxes[i];
            Vec3 core = entities[0];
            Vec3 vec3 = entities[i];
            setupPositionHitbox(multipart,val ? core: vec3);
        }
    }


    public void setupPositionHitbox(MatriarchMultipart multipart, Vec3 vec3) {
        Vec3 prev = new Vec3(multipart.getX(), multipart.getY(), multipart.getZ());
        multipart.setPos(vec3.x, vec3.y - 0.45, vec3.z);
        multipart.xo = prev.x; multipart.yo = prev.y; multipart.zo = prev.z;
        multipart.xOld = prev.x; multipart.yOld = prev.y; multipart.zOld = prev.z;
    }
}