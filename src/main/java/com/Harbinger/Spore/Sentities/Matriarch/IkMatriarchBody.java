package com.Harbinger.Spore.Sentities.Matriarch;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

public class IkMatriarchBody {
    protected final RandomSource randomSource = RandomSource.create();
    protected final Matriarch owner;
    protected final String headId;
    protected final Vec3[] entities;
    protected final Vec3[] cuppleOffsets;
    protected final Vec3[] renderPositions;
    protected final Vec3[] velocities;
    protected final MatriarchMultipart[] hitboxes;
    protected final float[] wiggleTimers;
    protected final float[] wiggleSpeeds;
    protected final float[] wiggleAmplitudes;
    protected final float[] wiggleOffsets;
    protected final static Vec3 pointOffset = new Vec3(0,3,0);
    protected final Vec3 defaultBodyOffset;
    protected final Vec3 defaultLimbOffset;
    protected final Vec3 screamOffset;
    protected final Vec3 deathOffset = new Vec3(0,48,0);

    protected Vec3 lastOwnerPosition = Vec3.ZERO;
    protected Vec3 ownerMovementDelta = Vec3.ZERO;

    protected float lastYaw;
    protected float lastPitch;

    protected float yawDelta;
    protected float pitchDelta;

    protected final static float segmentLength = 6f;

    public IkMatriarchBody(
            Matriarch owner, String headId,
            int amount,
            Vec3 defaultBodyOffset,
            Vec3 defaultLimbOffset, Vec3 screamOffset
    ) {
        this.owner = owner;
        this.headId = headId;

        this.defaultBodyOffset = defaultBodyOffset;
        this.defaultLimbOffset = defaultLimbOffset;

        this.entities = new Vec3[amount];
        this.cuppleOffsets = new Vec3[amount];
        this.renderPositions = new Vec3[amount];
        this.velocities = new Vec3[amount];

        this.wiggleTimers = new float[amount];
        this.wiggleSpeeds = new float[amount];
        this.wiggleAmplitudes = new float[amount];
        this.wiggleOffsets = new float[amount];
        this.hitboxes = new MatriarchMultipart[amount];
        this.screamOffset = screamOffset;
        Vec3 start = owner.position();

        for (int i = 0; i < amount; i++) {

            entities[i] = start;
            cuppleOffsets[i] = start;
            renderPositions[i] = start;
            velocities[i] = Vec3.ZERO;

            wiggleTimers[i] = randomSource.nextFloat() * 100f;
            wiggleSpeeds[i] = 0.5f + randomSource.nextFloat() * getWiggleSpeed();
            wiggleAmplitudes[i] = 0.01f + randomSource.nextFloat() * getWiggleAmplitude();
            wiggleOffsets[i] = randomSource.nextFloat() * Mth.TWO_PI;
            float size = 5 * getSegmentThickness(i);
            hitboxes[i] = new MatriarchMultipart(owner,headId + i,size,size);
        }

        lastOwnerPosition = owner.position();
        lastYaw = owner.getYRot();
        lastPitch = owner.getXRot();
    }

    public float getWiggleSpeed() {
        return 0.25f;
    }

    public float getWiggleAmplitude() {
        return 0.4f;
    }

    public Vec3[] getEntities() {
        return renderPositions;
    }
    public float getSegmentThickness(int index) {
        float progress = (float) index / (entities.length - 1);

        return Mth.lerp(progress, 0.75f, 0.5f);
    }

    public Vec3 applyYaw(Vec3 offset) {
        float spinRad = (owner.getRotation() - 270) * Mth.DEG_TO_RAD;
        return offset.yRot(spinRad);
    }
    public MatriarchMultipart[] getHitboxes() {
        return hitboxes;
    }
    public float getSpawnOffset(){
        return -32f + (32f/((float) Matriarch.SPAWN_TICK / owner.getSpawnTick()));
    }
    public Vec3 getBodyOffset() {
        if (owner.getSpawnTick() > 0){
            return owner.position().add(0,getSpawnOffset(),0);
        }
        return owner.position().add(applyYaw(defaultBodyOffset));
    }

    public Vec3 getHeadBasePos() {
        if (!owner.isAlive()){
            return owner.position().add(applyYaw(deathOffset));
        }
        if (owner.getSpawnTick() > 0){
            return owner.position().add(0,32+getSpawnOffset(),0);
        }
        if (owner.isScreaming()){
            return owner.position().add(applyYaw(screamOffset));
        }
        Vec3 extra = isMoving() ? new Vec3(1, 0, 0) : Vec3.ZERO;
        return owner.position().add(applyYaw(defaultLimbOffset.add(extra)));
    }

    protected void updateOwnerMovement() {

        Vec3 currentPos = owner.position();

        ownerMovementDelta = currentPos.subtract(lastOwnerPosition);

        lastOwnerPosition = currentPos;

        float currentYaw = owner.getYRot();
        float currentPitch = owner.getXRot();

        yawDelta = Mth.wrapDegrees(currentYaw - lastYaw);
        pitchDelta = Mth.wrapDegrees(currentPitch - lastPitch);

        yawDelta = Mth.clamp(yawDelta, -8f, 8f);
        pitchDelta = Mth.clamp(pitchDelta, -6f, 6f);

        lastYaw = currentYaw;
        lastPitch = currentPitch;
    }

    protected boolean isMoving() {
        return ownerMovementDelta.lengthSqr() > 0.0001 || Math.abs(yawDelta) > 0.05f;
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

        int last = entities.length - 1;

        Vec3 pivot = owner.position();

        for (int i = 0; i < entities.length; i++) {

            float t = (float)i / last;

            float followStrength = Mth.lerp(t, 0.15f, 0.65f);

            Vec3 translational = ownerMovementDelta.scale(followStrength);

            Vec3 rotational = calculateAngularVelocity(
                    entities[i],
                    pivot,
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

    protected void solveFABRIK(Vec3 root, Vec3 target) {

        int tip = entities.length - 1;
        int middle = entities.length - 4;
        entities[middle] = entities[middle].add(0,0.1,0);
        entities[tip] = entities[tip].lerp(target, 0.05f);

        for (int i = tip - 1; i >= 0; i--) {

            Vec3 next = entities[i + 1];

            Vec3 dir = entities[i]
                    .subtract(next);

            if (dir.lengthSqr() < 0.0001f) {
                dir = new Vec3(segmentLength, 0, 0);
            }

            dir = dir.normalize().scale(segmentLength);

            Vec3 solved = next.add(dir);

            entities[i] = solved;
        }

        entities[0] = root;

        for (int i = 1; i < entities.length; i++) {

            Vec3 prev = entities[i - 1];

            Vec3 dir = entities[i]
                    .subtract(prev);

            if (dir.lengthSqr() < 0.0001f) {
                dir = new Vec3(segmentLength, 0, 0);
            }

            dir = dir.normalize().scale(segmentLength);

            Vec3 solved = prev.add(dir);

            entities[i] = solved;
        }
    }
    protected void validateChainDistance() {

        Vec3 root = getBodyOffset();

        for (int i = 0; i < entities.length; i++) {

            if (entities[i].distanceToSqr(root) > 900.0D) {

                Vec3 resetPos = root.add(0, 0.25 * i, 0);

                entities[i] = resetPos;
                renderPositions[i] = resetPos;
                velocities[i] = Vec3.ZERO;
            }
        }
    }

    protected void applyHeadTracking(Vec3 target) {

        int tip = entities.length - 1;

        Vec3 current = entities[tip];

        Vec3 error = target.subtract(current);

        velocities[tip] = velocities[tip]
                .scale(0.72f)
                .add(error.scale(0.12f));

        entities[tip] = current.add(velocities[tip]);
    }

    protected void updateWiggleTimers() {

        for (int i = 0; i < wiggleTimers.length; i++) {

            wiggleTimers[i] += 0.05f * wiggleSpeeds[i];

            if (wiggleTimers[i] > 1000f) {
                wiggleTimers[i] -= 1000f;
            }
        }
    }

    protected void applyIdleWiggle() {

        if (isMoving()) {
            return;
        }

        for (int i = 1; i < entities.length - 1; i++) {

            float time = wiggleTimers[i] + wiggleOffsets[i];

            float x =
                    Mth.sin(time * 0.7f)
                            * wiggleAmplitudes[i];

            float y =
                    Mth.sin(time * 1.1f)
                            * wiggleAmplitudes[i]
                            * 0.6f;

            float z =
                    Mth.sin(time * 0.9f)
                            * wiggleAmplitudes[i]
                            * 0.4f;

            Vec3 target = entities[i].add(x, y, z);

            entities[i] = entities[i].lerp(target, 0.1f);
        }
    }

    protected void dampVelocities() {

        for (int i = 0; i < velocities.length; i++) {
            velocities[i] = velocities[i].scale(0.88f);
        }
    }

    protected void updateRenderPositions() {

        for (int i = 0; i < renderPositions.length; i++) {
            renderPositions[i] = renderPositions[i].lerp(entities[i], 0.35f);
        }
    }
    public Vec3[] getCuppleOffsets(){return cuppleOffsets;}
    protected void updatePoints(){
        for (int i = 0;i<entities.length;i++){
            cuppleOffsets[i] = entities[i].add(applyYaw(pointOffset));
        }
    }

    public void applyIK() {
        if (entities.length == 0) {
            return;
        }

        validateChainDistance();

        updateOwnerMovement();

        Vec3 root = getBodyOffset();

        Vec3 target = getHeadBasePos();

        applyMovement();

        applyHeadTracking(target);

        solveFABRIK(root, target);

        applyIdleWiggle();

        dampVelocities();

        updateRenderPositions();

        updateWiggleTimers();

        updatePoints();

        makeExplosionsOnDeath();

        for (int i = 0;i<entities.length;i++){
            MatriarchMultipart multipart = hitboxes[i];
            Vec3 vec3 = entities[i];
            setupPositionHitbox(multipart,vec3);
        }
    }
    public void makeExplosionsOnDeath(){
        if (!(owner.level() instanceof ServerLevel serverLevel) || owner.isAlive()){
            return;
        }
        for (Vec3 vec3 : entities){
            double random = (randomSource.nextDouble() - randomSource.nextDouble()) * 3;
            serverLevel.sendParticles(ParticleTypes.EXPLOSION_EMITTER,vec3.x+random,vec3.y+random,vec3.z+random,1,0,0,0,1);
        }
    }

    public void setupPositionHitbox(MatriarchMultipart multipart, Vec3 vec3) {
        Vec3 prev = new Vec3(multipart.getX(), multipart.getY(), multipart.getZ());
        multipart.setPos(vec3.x, vec3.y - 0.45, vec3.z);
        multipart.xo = prev.x; multipart.yo = prev.y; multipart.zo = prev.z;
        multipart.xOld = prev.x; multipart.yOld = prev.y; multipart.zOld = prev.z;
    }
}