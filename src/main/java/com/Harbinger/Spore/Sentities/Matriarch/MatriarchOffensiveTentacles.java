package com.Harbinger.Spore.Sentities.Matriarch;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Ssounds;
import com.Harbinger.Spore.ExtremelySusThings.MatriarchDataStorage;
import com.Harbinger.Spore.ExtremelySusThings.Package.MatriarchSyncTentaclesPackage;
import com.Harbinger.Spore.ExtremelySusThings.SporePacketHandler;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.Matriarch.MatriarchNeocortex.NeocortexSynapse;
import com.Harbinger.Spore.Sentities.Projectile.ThrownTumor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.*;

public class MatriarchOffensiveTentacles {
    protected final Matriarch matriarch;
    protected final int slot;
    protected final List<Vec3> entities = new ArrayList<>();
    protected final Map<Integer, Integer> segmentEffectIds = new HashMap<>();

    protected final List<AABB> hitboxes = new ArrayList<>();
    private final Set<UUID> hitEntities = new HashSet<>();
    protected final Vec3 bodyOffset;
    protected final Vec3 tipOffset;

    private float idleTime;
    private static final float idleSpeed     = 0.035f;
    private static final float idleStrength  = 0.18f;
    private static final float idleFrequency = 0.45f;

    private LivingEntity lockedTarget;
    private int lockedTargetId = -1;
    private Vec3 lockedStrikePos = null;

    private Vec3 smoothedBasePos = null;   // base end (last index)
    private Vec3 smoothedTipPos  = null;   // tip end  (index 0)

    private ATTACK_TYPE attackType = null;
    private int attackDelay = 0;
    private int attackTicks = 0;
    private int preparation  = 0;
    private int activeTicks  = 0;
    private Vec3 stagingPos  = null;
    private boolean attackImpactFired = false;

    private TIP_MODE tipMode = TIP_MODE.IDLE;

    private Vec3 attackCenter;
    private Vec3 attackSide;


    private static final float CRASH_HEIGHT    = 8.0f;
    private static final float RANGED_HEIGHT   = 12.0f;
    private static final double SWIPE_RADIUS   = 15.0;

    private static final float BASE_LERP    = 0.25f;
    private static final float REBUILD_LERP = 0.30f;
    private static final float SEGMENT_LENGTH = 1.0f;

    private enum TIP_MODE {
        IDLE, WINDUP, STRIKE, RECOVER
    }

    public MatriarchOffensiveTentacles(Matriarch matriarch, int slot, Vec3 bodyOffset, Vec3 tipOffset) {
        this.matriarch = matriarch;
        this.slot = slot;
        this.bodyOffset = bodyOffset;
        this.tipOffset = tipOffset;
    }

    // ------------------------------------------------------------------
    // Accessors
    // ------------------------------------------------------------------
    public LivingEntity getLockedTarget() { return lockedTarget; }
    public int getLockedTargetId() { return lockedTargetId; }
    public ATTACK_TYPE getAttackType() { return attackType; }
    public int getSlot() { return slot; }
    public List<Vec3> getEntities() { return entities; }


    public boolean isAvailable() {
        return attackType == null && attackDelay <= 0;
    }

    public Vec3 applyYaw(Vec3 offset) {
        float yawRad = matriarch.getYRot() * Mth.DEG_TO_RAD;
        return offset.yRot(-yawRad - Mth.HALF_PI);
    }


    public Vec3 getBaseWorldPos() {
        if (matriarch.getSpawnTick() > 0){
            return matriarch.position().add(0,-5,0);
        }
        return matriarch.position().add(applyYaw(bodyOffset));
    }


    public Vec3 getTipWorldPos() {
        if (!matriarch.isAlive()){
            Vec3 vec3 = new Vec3(tipOffset.x,-2,tipOffset.z);
            return matriarch.position().add(applyYaw(vec3));
        }
        if (matriarch.getSpawnTick() > 0){
            Vec3 vec3 = new Vec3(tipOffset.x,matriarch.getSpawnTick(),tipOffset.z);
            return matriarch.position().add(applyYaw(vec3));
        }
        return matriarch.position().add(applyYaw(tipOffset));
    }

    public Vec3 getTipBasePos() { return getTipWorldPos(); }
    public Vec3 getBodyOffset() { return getBaseWorldPos(); }


    public MatriarchValueMaps.AbsorbedMobEffects getEffectForSegment(int segmentIndex) {
        int id = segmentEffectIds.getOrDefault(segmentIndex, -1);
        if (id < 0) return null;
        return MatriarchValueMaps.MOBS_MAP.get(id);
    }

    private int pickEffectFor(ATTACK_TYPE type, int authoredIndex) {
        List<Integer> candidates = collectCandidates(type);

        if (candidates.isEmpty()) return -1;

        shuffle(candidates);

        if (matriarch.getRandom().nextFloat() >= getChance(authoredIndex, entities.size())) {
            return -1;
        }
        return candidates.get(matriarch.getRandom().nextInt(candidates.size()));
    }

    private List<Integer> collectCandidates(ATTACK_TYPE type) {
        List<Integer> sourceIds = resolveSourceIds();
        if (sourceIds == null || sourceIds.isEmpty()) {
            return filterByAttackType(type, MatriarchValueMaps.MOBS_MAP.keySet());
        }
        return filterByAttackType(type, sourceIds);
    }

    private List<Integer> resolveSourceIds() {
        String entityId = lockedTarget instanceof Player ? null : lockedTarget.getEncodeId();
        UUID uuid = lockedTarget instanceof Player player ? player.getUUID() : null;

        NeocortexSynapse synapse = uuid == null ? MatriarchDataStorage.getDataForMob(entityId, null) : MatriarchDataStorage.getDataForMob(null, uuid);

        if (synapse == null) return null;

        List<String> values = synapse.getEffectiveMobs();
        if (values.isEmpty()) return null;

        List<Integer> ids = new ArrayList<>();
        for (String value : values) {
            Integer id = parseMobId(value);
            if (id != null) ids.add(id);
        }
        return ids.isEmpty() ? null : ids;
    }

    private static Integer parseMobId(String value) {
        String[] parts = value.split("\\|");
        if (parts.length < 2) return null;
        String key = parts[0] + "|" + parts[1];
        return MatriarchValueMaps.ID_MAP.get(key);
    }

    private static List<Integer> filterByAttackType(ATTACK_TYPE type, Collection<Integer> ids) {
        List<Integer> result = new ArrayList<>();
        for (int id : ids) {
            MatriarchValueMaps.AbsorbedMobEffects fx = MatriarchValueMaps.MOBS_MAP.get(id);
            if (fx != null && matchesAttackType(type, fx)) {
                result.add(id);
            }
        }
        return result;
    }

    private static boolean matchesAttackType(ATTACK_TYPE type, MatriarchValueMaps.AbsorbedMobEffects fx) {
        return switch (type) {
            case RANGED -> fx.hasTheCapacityForRangedAttacks();
            case SWIPE, CRASH -> !fx.hasTheCapacityForRangedAttacks();
            default -> false;
        };
    }

    private void shuffle(List<Integer> list) {
        RandomSource random = matriarch.getRandom();
        for (int i = list.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int tmp = list.get(i);
            list.set(i, list.get(j));
            list.set(j, tmp);
        }
    }

    public float getChance(int authoredIndex, int total) {
        float progress = (float) authoredIndex / Math.max(1, total - 1);
        return Mth.lerp(progress, 1.0f, 0.1f);
    }

    // ------------------------------------------------------------------
    // Attack lifecycle
    // ------------------------------------------------------------------
    public boolean beginAttack(ATTACK_TYPE type, LivingEntity victim) {
        if (!isAvailable()) return false;
        if (victim == null || !victim.isAlive()) return false;

        hitEntities.clear();
        this.attackType   = type;
        this.lockedTarget = victim;
        this.lockedTargetId = victim.getId();
        this.attackTicks  = 0;
        this.preparation  = type.preparation;
        this.activeTicks  = type.duration;
        this.attackDelay  = 0;
        this.attackImpactFired = false;

        this.segmentEffectIds.clear();
        int nominal = matriarch.getRandom().nextInt(12,21);
        for (int authored = 2; authored < nominal; authored++) {
            segmentEffectIds.put(authored,pickEffectFor(type, authored));
        }

        Vec3 victimCenter = victim.position().add(0, victim.getBbHeight() * 0.5, 0);
        Vec3 outDir = victim.position().subtract(getBaseWorldPos());
        if (outDir.lengthSqr() > 1.0E-6) outDir = outDir.normalize();
        Vec3 forward = victim.position().subtract(getBaseWorldPos());

        switch (type) {
            case SWIPE -> {
                this.matriarch.playSoundsPlayerServer(Ssounds.MATRIARCH_TELEGRAPH_MELEE.get(),null);
                this.attackCenter = victimCenter.add(forward.scale(0.1));
                forward = new Vec3(forward.x, 0, forward.z);
                if (forward.lengthSqr() < 1.0E-6) forward = new Vec3(0, 0, 1);
                forward = forward.normalize();
                this.attackSide = matriarch.getRandom().nextBoolean()
                        ? new Vec3(-forward.z, 0, forward.x)
                        : new Vec3( forward.z, 0, -forward.x);
                this.stagingPos = victimCenter.subtract(attackSide.scale(SWIPE_RADIUS)).add(0, 1.0, 0);
                this.lockedStrikePos = victimCenter.add(attackSide.scale(-SWIPE_RADIUS));
                this.tipMode = TIP_MODE.WINDUP;
            }
            case CRASH -> {
                this.matriarch.playSoundsPlayerServer(Ssounds.MATRIARCH_TELEGRAPH_MELEE.get(),null);
                this.stagingPos = victimCenter.add(0, CRASH_HEIGHT, 0).add(forward.scale(0.1));
                this.lockedStrikePos = victimCenter.add(0, -CRASH_HEIGHT, 0).add(forward.scale(0.1));
                this.tipMode = TIP_MODE.WINDUP;
            }
            case RANGED -> {
                this.matriarch.playSoundsPlayerServer(Ssounds.MATRIARCH_TELEGRAPH_RANGED.get(),null);
                this.stagingPos = getBaseWorldPos().add(0, RANGED_HEIGHT, 0).add(outDir.scale(-2));
                this.lockedStrikePos = victimCenter.add(0, RANGED_HEIGHT, 0).add(outDir.scale(-1));
                this.tipMode = TIP_MODE.WINDUP;
            }
            case GRAB, FLY_GRAB -> {
                this.stagingPos = victimCenter;
                this.lockedStrikePos = victimCenter;
                this.tipMode = TIP_MODE.WINDUP;
            }
            case STAND -> {
                this.stagingPos = getTipWorldPos();
                this.lockedStrikePos = this.stagingPos;
                this.tipMode = TIP_MODE.IDLE;
            }
        }
        return true;
    }

    private void tickAttack() {
        if (attackDelay > 0) attackDelay--;
        if (attackType == null) return;

        attackTicks++;

        if (preparation > 0) {
            tipMode = TIP_MODE.WINDUP;
            preparation--;
            return;
        }
        if (attackTicks % 20 == 0 && attackType == ATTACK_TYPE.SWIPE && !entities.isEmpty()){
            matriarch.playSoundsPlayerServer(Ssounds.MATRIARCH_SWIPE.get(),null);
        }

        if (activeTicks > 0) {
            tipMode = TIP_MODE.STRIKE;
            activeTicks--;
            if (!attackImpactFired) attackImpactFired = true;

            if (attackType == ATTACK_TYPE.RANGED && lockedTarget != null) {
                commitRangedAttack(lockedTarget);
                return;
            }
            // Fire AOE effects from every segment that carries one.
            // Now iterates forward — index 0 is the tip, index size-1 is the base.
            for (int idx = 0; idx < entities.size(); idx++) {
                MatriarchValueMaps.AbsorbedMobEffects fx = getEffectForSegment(idx);
                if (fx == null || !fx.hasTheCapacityForAOEAttacks()) continue;
                Vec3 origin = entities.get(idx);
                if (fx.canCast(matriarch.level(), origin)) {
                    fx.castAttack(matriarch, origin);
                }
            }
            if (attackType == ATTACK_TYPE.GRAB
                    && lockedTarget != null && lockedTarget.isAlive()
                    && !entities.isEmpty()
                    && !matriarch.hasPassenger(lockedTarget)) {
                // Tip is index 0 now.
                Vec3 tip = entities.get(0);
                if (lockedTarget.position().distanceToSqr(tip) < 32.0D) {
                    matriarch.setGrabbedTarget(lockedTarget.getId());
                    matriarch.setGrabbedSlot(new Vector3f((float) tip.x, (float) tip.y, (float) tip.z));
                    lockedTarget.startRiding(matriarch, true);
                    matriarch.playSoundsPlayerServer(Ssounds.MATRIARCH_GRAB.get(),lockedTarget);
                }
            }
            if (attackType == ATTACK_TYPE.FLY_GRAB
                    && lockedTarget != null && lockedTarget.isAlive()
                    && !entities.isEmpty()
                    && !matriarch.hasPassenger(lockedTarget)) {
                // Tip is index 0 now.
                Vec3 tip = entities.get(0);
                if (lockedTarget.position().distanceToSqr(tip) < 32.0D) {
                    matriarch.setGrabbedTarget(lockedTarget.getId());
                    matriarch.setGrabbedSlot(new Vector3f((float) tip.x, (float) tip.y, (float) tip.z));
                    lockedTarget.startRiding(matriarch, true);
                }
            }
            return;
        }

        tipMode = TIP_MODE.RECOVER;
        if (attackTicks > attackType.preparation + attackType.duration + attackType.timeOut) {
            finishAttack();
        }
    }

    private void finishAttack() {
        attackDelay = attackType.timeOut;
        this.matriarch.playSoundsPlayerServer(Ssounds.MATRIARCH_RETRACT.get(),null);
        if (attackType == ATTACK_TYPE.GRAB || attackType == ATTACK_TYPE.FLY_GRAB) {
            if (lockedTarget != null && matriarch.hasPassenger(lockedTarget)) {
                // Tip is index 0.
                Vec3 drop = entities.isEmpty() ? getTipWorldPos() : entities.get(0);
                lockedTarget.stopRiding();
                lockedTarget.teleportTo(drop.x, drop.y, drop.z);
            }
            matriarch.setGrabbedTarget(-1);
            matriarch.setGrabbedSlot(new Vector3f());
        }

        attackType = null;
        lockedTarget = null;
        lockedTargetId = -1;
        lockedStrikePos = null;
        stagingPos = null;
        preparation = 0;
        activeTicks = 0;
        tipMode = TIP_MODE.IDLE;
        attackImpactFired = false;
        hitEntities.clear();
        this.segmentEffectIds.clear();
    }

    public List<AABB> getHitboxes() { return hitboxes; }

    public void commitRangedAttack(LivingEntity living) {
        if (living == null || !living.isAlive()) return;
        if (entities.isEmpty()) return;

        Level level = matriarch.level();
        // Iterate from tip (0) to base, skip the last segment (attached end).
        for (int idx = 0; idx < entities.size() - 1; idx++) {
            MatriarchValueMaps.AbsorbedMobEffects fx = getEffectForSegment(idx);
            if (fx == null || !fx.hasTheCapacityForRangedAttacks()) continue;

            Vec3 origin = entities.get(idx);
            if (fx.canShoot()) {
                fx.rangeAttack(living, matriarch, origin);
                if (fx.protectorRound()){
                    segmentEffectIds.put(idx,-1);
                }
            } else {
                if (matriarch.tickCount % 40 == 0 && idx <= 12 && Math.random() < 0.25) {
                    Vec3 dir = living.position().add(0, living.getBbHeight() * 0.5, 0)
                            .subtract(origin).normalize();
                    ThrownTumor tumor = new ThrownTumor(level, matriarch);
                    tumor.moveTo(origin);
                    tumor.shoot(dir.x, dir.y, dir.z, 1f, 1f);
                    level.addFreshEntity(tumor);
                }
            }
        }
    }

    // ------------------------------------------------------------------
    // Victim filtering / hitboxes
    // ------------------------------------------------------------------
    private boolean isValidVictim(LivingEntity e) {
        if (e == matriarch || !e.isAlive()) return false;
        if (e instanceof Player player) {
            return !player.getAbilities().instabuild && !player.isSpectator();
        }
        return Utilities.TARGET_SELECTOR.Test(e);
    }

    private void updateSegmentHitboxes() {
        hitboxes.clear();
        if (entities.size() < 2) return;
        for (int i = 0; i < entities.size() - 1; i++) {
            hitboxes.add(new AABB(entities.get(i), entities.get(i + 1)).inflate(2));
        }
    }

    private void applySegmentImpacts() {
        if (matriarch.level().isClientSide) return;
        if (attackType == null || tipMode != TIP_MODE.STRIKE) return;
        if (attackType == ATTACK_TYPE.RANGED || attackType == ATTACK_TYPE.STAND || attackType == ATTACK_TYPE.GRAB) return;

        float baseDamage = (float) (MatriarchConfig.SERVER.matriarch_melee_damage.get()
                * SConfig.SERVER.global_damage.get());
        for (int i = 0; i < entities.size() - 1; i++) {
            int effectId = segmentEffectIds.getOrDefault(i, -1);
            MatriarchValueMaps.AbsorbedMobEffects fx =
                    effectId >= 0 ? MatriarchValueMaps.MOBS_MAP.get(effectId) : null;

            AABB box = hitboxes.size() > i ? hitboxes.get(i) : null;
            if (box == null) continue;

            List<LivingEntity> victims = matriarch.level().getEntitiesOfClass(
                    LivingEntity.class, box, this::isValidVictim);

            for (LivingEntity victim : victims) {
                UUID key = UUID.nameUUIDFromBytes((victim.getUUID() + ":" + i).getBytes());
                if (hitEntities.contains(key)) continue;

                if (fx != null) {
                    fx.doMeleeDamage(victim, matriarch, baseDamage);
                } else {
                    victim.hurt(matriarch.damageSources().mobAttack(matriarch), baseDamage);
                }
                if (matriarch.tickCount % 10 == 0){
                    matriarch.playSoundsPlayerServer(Ssounds.MATRIARCH_IMPACT.get(),null);
                }
                hitEntities.add(key);
            }
        }
    }

    /** Returns the world-space position the TIP should be at this tick. */
    private Vec3 computeRawTip() {
        Vec3 defaultTip = getTipWorldPos();
        if (attackType == null) return defaultTip;

        Vec3 strikePos = lockedStrikePos != null ? lockedStrikePos : defaultTip;
        if (tipMode == TIP_MODE.IDLE || tipMode == TIP_MODE.RECOVER) return defaultTip;
        if (tipMode == TIP_MODE.WINDUP) return stagingPos != null ? stagingPos : defaultTip;

        double progress = 1.0 - activeTicks / (double) Math.max(1, attackType.duration);
        progress = Mth.clamp(progress, 0.0, 1.0);

        switch (attackType) {
            case SWIPE -> {
                double angle = Math.PI * progress;
                return attackCenter.add(attackSide.scale(-Math.cos(angle) * SWIPE_RADIUS));
            }
            case CRASH -> {
                Vec3 start = stagingPos != null ? stagingPos : strikePos.add(0, CRASH_HEIGHT, 0);
                double eased = Math.min(1.0, progress * progress * 6);
                return start.lerp(strikePos, eased);
            }
            case GRAB, FLY_GRAB -> {
                if (lockedTarget == null || !lockedTarget.isAlive()) return strikePos;

                // If grabbed and being dragged back, run the curve.
                if (matriarch.hasPassenger(lockedTarget) && !entities.isEmpty()) {
                    if (progress >= 0.85) {
                        lockedTarget.stopRiding();
                    } else {
                        Vec3 tip = entities.get(0);
                        Vec3[] bodyChain = matriarch.getMatriarchBody().getEntities();
                        Vec3 face = bodyChain[bodyChain.length - 1].add(0,2,0);
                        if (attackType == ATTACK_TYPE.FLY_GRAB){
                            face = new Vec3(face.x,matriarch.getY(),face.z);
                        }
                        Vec3 towardFace = face.subtract(tip);
                        Vec3 direction = towardFace.lengthSqr() > 1.0E-7D
                                ? towardFace.normalize() : new Vec3(0, 0, 1);

                        Vec3 faceTarget = face.subtract(direction.scale(1.2D));
                        Vec3 start = stagingPos != null ? stagingPos : tip;

                        double t = Mth.clamp((progress - 0.15D) / 0.70D, 0.0D, 1.0D);
                        double eased = t * t * (3.0D - 2.0D * t);
                        Vec3 control = start.lerp(faceTarget, 0.5D).add(0.0D, 1.2D, 0.0D);
                        double inv = 1.0D - eased;

                        Vec3 curved = start.scale(inv * inv)
                                .add(control.scale(2.0D * inv * eased))
                                .add(faceTarget.scale(eased * eased));

                        matriarch.setGrabbedSlot(new Vector3f(
                                (float) tip.x, (float) tip.y, (float) tip.z));
                        return curved;
                    }
                    return strikePos;
                }

                Vec3 victimCenter = lockedTarget.position()
                        .add(0, lockedTarget.getBbHeight() * 0.5, 0);
                return victimCenter.add(lockedTarget.getDeltaMovement().scale(4.0));
            }
            case RANGED -> { return strikePos; }
            case STAND  -> { return defaultTip; }
        }
        return defaultTip;
    }

    private Vec3 moveTipSmoothly(Vec3 current, Vec3 target) {
        Vec3 delta = target.subtract(current);
        double distance = delta.length();
        if (distance < 0.01D) return target;
        double speed = Mth.clamp(distance * 0.01D, 0.015D, 0.22D);
        return current.lerp(target, speed);
    }

    // ------------------------------------------------------------------
    // Chain maintenance — entities is TIP-FIRST.
    //   index 0          = tip  (driven by computeRawTip)
    //   index size - 1   = base (driven by getBaseWorldPos)
    // ------------------------------------------------------------------
    private void maintainChain(Vec3 rawBase, Vec3 rawTip) {
        if (smoothedBasePos == null) smoothedBasePos = rawBase;
        if (smoothedTipPos  == null) smoothedTipPos  = rawTip;
        smoothedBasePos = smoothedBasePos.lerp(rawBase, BASE_LERP);

        double distance = smoothedBasePos.distanceTo(smoothedTipPos);
        int desiredSegments = Math.max(3, (int) Math.ceil(distance / SEGMENT_LENGTH * 1.25));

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

        // Axis from base (last) to tip (0).
        Vec3 base = entities.get(entities.size() - 1);
        Vec3 tip  = entities.get(0);
        Vec3 axis = tip.subtract(base);
        if (axis.lengthSqr() < 1e-6) return;
        axis = axis.normalize();

        Vec3 reference = Math.abs(axis.y) < 0.9 ? new Vec3(0, 1, 0) : new Vec3(1, 0, 0);
        Vec3 side = axis.cross(reference).normalize();
        Vec3 up   = axis.cross(side).normalize();

        int count = entities.size();
        // Middle segments only — tip and base are pinned by the solver.
        for (int i = 1; i < count - 1; i++) {
            Vec3 point = entities.get(i);
            // Envelope peaks in the middle, zero at both ends.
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
        tickAttack();
        Vec3 basePos = getBaseWorldPos();
        Vec3 rawTip  = computeRawTip();
        if (smoothedTipPos == null) smoothedTipPos = rawTip;
        else smoothedTipPos = moveTipSmoothly(smoothedTipPos, rawTip);

        maintainChain(basePos, smoothedTipPos);
        if (entities.size() < 3) return;
        applyIdleMovement();

        int last = entities.size() - 1;

        // Step 1: pin base to smoothedBasePos.
        entities.set(last, smoothedBasePos);

        for (int i = last - 1; i >= 0; i--) {
            Vec3 parent = entities.get(i + 1);
            Vec3 dir = entities.get(i).subtract(parent);
            if (dir.lengthSqr() < 1e-6) dir = new Vec3(SEGMENT_LENGTH, 0, 0);
            dir = dir.normalize().scale(SEGMENT_LENGTH);
            moveSegmentTowards(i, parent.add(dir));
        }

        // Step 3: pin tip to smoothedTipPos.
        entities.set(0, smoothedTipPos);

        // Step 4: walk back from tip toward base, enforcing length again.
        for (int i = 1; i <= last; i++) {
            Vec3 parent = entities.get(i - 1);
            Vec3 dir = entities.get(i).subtract(parent);
            if (dir.lengthSqr() < 1e-6) dir = new Vec3(SEGMENT_LENGTH, 0, 0);
            dir = dir.normalize().scale(SEGMENT_LENGTH);
            moveSegmentTowards(i, parent.add(dir));
        }

        updateSegmentHitboxes();
        applySegmentImpacts();
        syncTentacles();
    }
    public void syncTentacles() {
        Level level = matriarch.level();
        if (!(level instanceof ServerLevel serverLevel)) return;

        List<ServerPlayer> players = serverLevel.players();
        if (players.isEmpty()) return;
        List<TentacleVectorHelper> helpers = new ArrayList<>();

        for (int i = 0; i < entities.size(); i++) {
            Vec3 vec3P = entities.get(i);
            helpers.add(new TentacleVectorHelper(vec3P, segmentEffectIds.getOrDefault(i, -1)));
        }
        for (ServerPlayer player : players) {
            if (player.position().distanceTo(matriarch.position()) < 1024) {
                SporePacketHandler.sendToClient(
                        new MatriarchSyncTentaclesPackage(
                                matriarch.getId(), this.slot, helpers),
                        player);
            }
        }
    }

    public enum ATTACK_TYPE {
        SWIPE(40, 100, 40),
        CRASH(60, 80, 60),
        RANGED(200, 20, 60),
        GRAB(120, 200, 20),
        FLY_GRAB(240, 20, 20),
        STAND(60, 20, 20);

        public final int duration;
        public final int timeOut;
        public final int preparation;

        ATTACK_TYPE(int duration, int timeOut, int preparation) {
            this.duration = duration;
            this.timeOut = timeOut;
            this.preparation = preparation;
        }
    }
}