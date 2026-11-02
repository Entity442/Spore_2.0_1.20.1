package com.Harbinger.Spore.Sentities.Matriarch;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.ExtremelySusThings.Package.MatriarchSyncTentaclesPackage;
import com.Harbinger.Spore.ExtremelySusThings.SporePacketHandler;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.Projectile.ThrownTumor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.*;

public class MatriarchOffensiveTentacles {
    protected final Matriarch matriarch;
    protected final int slot;                        // this tentacle's array index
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

    private Vec3 smoothedBasePos = null;
    private Vec3 smoothedTipPos  = null;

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

    private final List<Integer> activeEffectId = new ArrayList<>();

    private static final float CRASH_HEIGHT    = 8.0f;
    private static final float RANGED_HEIGHT   = 12.0f;
    private static final double SWIPE_RADIUS   = 15.0;

    private static final float BASE_LERP    = 0.25f;
    private static final float TIP_LERP     = 0.35f;
    private static final float REBUILD_LERP = 0.30f;
    private static final float SEGMENT_LENGTH = 1.0f;

    private List<TentacleVectorHelper> cachedHelpers = null;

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

    public Map<Integer, Integer> getSegmentEffectIds() {
        return Collections.unmodifiableMap(segmentEffectIds);
    }

    public List<TentacleVectorHelper> getEntityHelpers() {
        if (cachedHelpers == null || cachedHelpers.size() != entities.size()) {
            cachedHelpers = new ArrayList<>(entities.size());
            for (int i = 0; i < entities.size(); i++) {
                int id = segmentEffectIds.getOrDefault(i, -1);
                cachedHelpers.add(new TentacleVectorHelper(entities.get(i), id));
            }
        } else {
            for (int i = 0; i < entities.size(); i++) {
                int id = segmentEffectIds.getOrDefault(i, -1);
                cachedHelpers.set(i, new TentacleVectorHelper(entities.get(i), id));
            }
        }
        return cachedHelpers;
    }

    public boolean isAvailable() {
        return attackType == null && attackDelay <= 0;
    }

    public Vec3 applyYaw(Vec3 offset) {
        float yawRad = matriarch.getYRot() * Mth.DEG_TO_RAD;
        return offset.yRot(-yawRad - Mth.HALF_PI);
    }

    public Vec3 getTipBasePos() {
        return matriarch.position().add(applyYaw(tipOffset));
    }

    public Vec3 getBodyOffset() {
        return matriarch.position().add(applyYaw(bodyOffset));
    }

    // ------------------------------------------------------------------
    // FAILSAFE: activeEffectId helpers
    // ------------------------------------------------------------------

    /** Safe accessor that clamps or falls back to a default effect id. */
    private int safeActiveEffectId(int index) {
        if (activeEffectId.isEmpty()) return -1;
        if (index < 0) index = 0;
        if (index >= activeEffectId.size()) index = activeEffectId.size() - 1;
        return activeEffectId.get(index);
    }

    /** Picks an effect id for a target segment count, growing the list if needed. */
    private int effectIdForSegment(int segmentIndex, int totalSegments) {
        // Fill with a fallback if the list is somehow empty so we never OOB.
        if (activeEffectId.isEmpty()) {
            int id = pickEffectFor(attackType != null ? attackType : ATTACK_TYPE.STAND);
            activeEffectId.add(id);
        }
        // Map a segment index in [0, totalSegments) to an index in activeEffectId.
        int src;
        if (totalSegments <= 1) {
            src = 0;
        } else {
            double t = (double) segmentIndex / (totalSegments - 1);
            src = Mth.clamp((int) Math.round(t * (activeEffectId.size() - 1)),
                    0, activeEffectId.size() - 1);
        }
        return activeEffectId.get(src);
    }

    /** Ensures activeEffectId is sized to match the current chain, without losing ids. */
    private void ensureActiveEffectIdSize(int desired) {
        if (desired <= 0) return;
        if (activeEffectId.isEmpty()) {
            int fallback = pickEffectFor(attackType != null ? attackType : ATTACK_TYPE.STAND);
            activeEffectId.add(fallback);
        }
        while (activeEffectId.size() < desired) {
            activeEffectId.add(activeEffectId.get(activeEffectId.size() - 1));
        }
        while (activeEffectId.size() > desired) {
            activeEffectId.remove(activeEffectId.size() - 1);
        }
    }

    // ------------------------------------------------------------------
    // Effect assignment
    // ------------------------------------------------------------------
    public void applyEffectIdToAllSegments(int id) {
        segmentEffectIds.clear();
        for (int i = 0; i < entities.size(); i++)
            segmentEffectIds.put(i, id);
        // FAILSAFE: keep activeEffectId in sync so later remaps have a source.
        activeEffectId.clear();
        for (int i = 0; i < Math.max(1, entities.size()); i++)
            activeEffectId.add(id);
        cachedHelpers = null;
    }

    public void applyEffectIdToAllSegments(List<Integer> ids) {
        segmentEffectIds.clear();
        // FAILSAFE: tolerate null/empty input by delegating to the sentinel form.
        if (ids == null || ids.isEmpty()) {
            applyEffectIdToAllSegments(-1);
            return;
        }
        for (int i = 0; i < entities.size(); i++) {
            // FAILSAFE: clamp index into ids instead of assuming equal length.
            int src = (i < ids.size()) ? i : ids.size() - 1;
            segmentEffectIds.put(i, ids.get(src));
        }
        activeEffectId.clear();
        activeEffectId.addAll(ids);
        cachedHelpers = null;
    }

    public MatriarchValueMaps.AbsorbedMobEffects getEffectForSegment(int segmentIndex) {
        int id = segmentEffectIds.getOrDefault(segmentIndex, -1);
        if (id < 0) return null;
        return MatriarchValueMaps.MOBS_MAP.get(id);
    }

    private int pickEffectFor(ATTACK_TYPE type) {
        List<Integer> candidates = new ArrayList<>();
        for (Map.Entry<Integer, MatriarchValueMaps.AbsorbedMobEffects> e
                : MatriarchValueMaps.MOBS_MAP.entrySet()) {
            MatriarchValueMaps.AbsorbedMobEffects fx = e.getValue();
            boolean ok = switch (type) {
                case RANGED -> fx.hasTheCapacityForRangedAttacks();
                case SWIPE, CRASH, GRAB, STAND -> true;
            };
            if (ok) candidates.add(e.getKey());
        }
        if (candidates.isEmpty()) return -1;
        return candidates.get(matriarch.getRandom().nextInt(candidates.size()));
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

        // FAILSAFE: clear before seeding so repeated calls can't append.
        this.activeEffectId.clear();
        for (int i = 1; i < entities.size(); i++) {
            int primary =Math.random() < 0.75f ? pickEffectFor(type) : -1;
            this.activeEffectId.add(primary);
        }
        applyEffectIdToAllSegments(this.activeEffectId);

        Vec3 victimCenter = victim.position().add(0, victim.getBbHeight() * 0.5, 0);
        Vec3 outDir = victim.position().subtract(getBodyOffset());
        if (outDir.lengthSqr() > 1.0E-6) outDir = outDir.normalize();
        Vec3 forward = victim.position().subtract(getBodyOffset());

        switch (type) {
            case SWIPE -> {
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
                this.stagingPos = victimCenter.add(0, CRASH_HEIGHT, 0).add(forward.scale(0.1));
                this.lockedStrikePos = victimCenter.add(0, -CRASH_HEIGHT, 0).add(forward.scale(0.1));
                this.tipMode = TIP_MODE.WINDUP;
            }
            case RANGED -> {
                this.stagingPos = getBodyOffset().add(0, RANGED_HEIGHT, 0).add(outDir.scale(-2));
                this.lockedStrikePos = victimCenter.add(0, RANGED_HEIGHT, 0).add(outDir.scale(-1));
                this.tipMode = TIP_MODE.WINDUP;
            }
            case GRAB -> {
                this.stagingPos = victimCenter;
                this.lockedStrikePos = victimCenter;
                this.tipMode = TIP_MODE.WINDUP;
            }
            case STAND -> {
                this.stagingPos = getTipBasePos();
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

        if (activeTicks > 0) {
            tipMode = TIP_MODE.STRIKE;
            activeTicks--;
            if (!attackImpactFired) attackImpactFired = true;

            if (attackType == ATTACK_TYPE.RANGED && lockedTarget != null) {
                commitRangedAttack(lockedTarget);
            }

            if (attackType == ATTACK_TYPE.GRAB
                    && lockedTarget != null && lockedTarget.isAlive()
                    && !entities.isEmpty()
                    && !matriarch.hasPassenger(lockedTarget)) {
                Vec3 tip = entities.get(entities.size() - 1);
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

        if (attackType == ATTACK_TYPE.GRAB) {
            if (lockedTarget != null && matriarch.hasPassenger(lockedTarget)) {
                Vec3 drop = entities.isEmpty()
                        ? getTipBasePos()
                        : entities.get(entities.size() - 1);
                lockedTarget.stopRiding();
                lockedTarget.teleportTo(drop.x,drop.y,drop.z);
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

        applyEffectIdToAllSegments(-1);
    }

    public List<AABB> getHitboxes() { return hitboxes; }

    public void commitRangedAttack(LivingEntity living) {
        if (living == null || !living.isAlive()) return;
        if (entities.isEmpty()) return;

        Level level = matriarch.level();
        int val = Math.min(entities.size(), 12);

        for (int i = 1; i < val; i++) {
            int idx = entities.size() - i;
            MatriarchValueMaps.AbsorbedMobEffects fx = getEffectForSegment(idx);
            if (fx == null || !fx.hasTheCapacityForRangedAttacks()) continue;

            Vec3 origin = entities.get(idx);
            if (fx.canShoot()) {
                fx.rangeAttack(living, matriarch, origin);
            } else {
                if (matriarch.tickCount % 40 == 0 && Math.random() < 0.25) {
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
        if (attackType == ATTACK_TYPE.RANGED || attackType == ATTACK_TYPE.STAND) return;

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
                // Track by (segment, victim) so each segment can hit once.
                UUID key = UUID.nameUUIDFromBytes(
                        (victim.getUUID() + ":" + i).getBytes());
                if (hitEntities.contains(key)) continue;

                if (fx != null) {
                    fx.doMeleeDamage(victim, matriarch, baseDamage);
                } else {
                    victim.hurt(matriarch.damageSources().mobAttack(matriarch), baseDamage);
                }
                hitEntities.add(key);
            }
        }
    }

    private Vec3 computeRawTip() {
        Vec3 defaultTip = getTipBasePos();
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
            case GRAB -> {
                if (lockedTarget == null) return strikePos;

                if (progress >= 0.85 && matriarch.hasPassenger(lockedTarget)) {
                    lockedTarget.stopRiding();
                }

                if (matriarch.hasPassenger(lockedTarget) && !entities.isEmpty()) {
                    Vec3 tip = entities.get(entities.size() - 1);
                    Vec3[] bodyChain = matriarch.getMatriarchBody().getEntities();
                    Vec3 face = bodyChain[bodyChain.length - 1];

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
    // Chain maintenance — keep segmentEffectIds in sync with entity count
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
                entities.add(smoothedBasePos.lerp(smoothedTipPos, t));
                // FAILSAFE: was activeEffectId.get(desiredSegments) — always OOB.
                segmentEffectIds.put(i, effectIdForSegment(i, desiredSegments));
            }
            cachedHelpers = null;
            return;
        }

        if (desiredSegments != entities.size()) {
            int oldCount = entities.size();

            List<Vec3> resampled = resampleChain(desiredSegments);
            Map<Integer, Integer> remapped = remapSegmentEffectIds(oldCount, desiredSegments);

            while (entities.size() < desiredSegments) {
                entities.add(entities.get(entities.size() - 1).lerp(smoothedTipPos, 0.5));
            }
            while (entities.size() > desiredSegments) {
                entities.remove(entities.size() - 1);
            }
            for (int i = 0; i < desiredSegments; i++) {
                entities.set(i, entities.get(i).lerp(resampled.get(i), REBUILD_LERP));
            }

            segmentEffectIds.clear();
            segmentEffectIds.putAll(remapped);
            cachedHelpers = null;
        }

        segmentEffectIds.keySet().removeIf(k -> k < 0 || k >= entities.size());
    }

    private Map<Integer, Integer> remapSegmentEffectIds(int oldCount, int newCount) {
        Map<Integer, Integer> out = new HashMap<>();
        // FAILSAFE: guarantee a non-empty source list before remapping.
        ensureActiveEffectIdSize(Math.max(1, Math.min(oldCount, newCount)));
        if (oldCount <= 0) {
            for (int k = 0; k < newCount; k++) {
                out.put(k, effectIdForSegment(k, newCount));
            }
            return out;
        }
        for (int k = 0; k < newCount; k++) {
            double t = newCount == 1 ? 0.0 : (double) k / (newCount - 1);
            int srcIdx = Mth.clamp((int) Math.round(t * (oldCount - 1)), 0, oldCount - 1);
            int id = segmentEffectIds.getOrDefault(srcIdx, -1);
            // FAILSAFE: only fall back to activeEffectId if the remap yielded nothing valid.
            if (id < 0) {
                id = effectIdForSegment(k, newCount);
            }
            out.put(k, id);
        }
        return out;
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

    // ------------------------------------------------------------------
    // Idle sway
    // ------------------------------------------------------------------
    protected void applyIdleMovement() {
        idleTime += idleSpeed;
        if (entities.size() < 3) return;

        Vec3 base = entities.get(0);
        Vec3 tip  = entities.get(entities.size() - 1);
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
        cachedHelpers = null;
    }

    protected void moveSegmentTowards(int index, Vec3 target) {
        entities.set(index, target);
        cachedHelpers = null;
    }

    // ------------------------------------------------------------------
    // Main IK tick
    // ------------------------------------------------------------------
    public void applyIK() {
        tickAttack();

        Vec3 basePos = getBodyOffset();
        Vec3 rawTip  = computeRawTip();

        if (smoothedTipPos == null) smoothedTipPos = rawTip;
        else smoothedTipPos = moveTipSmoothly(smoothedTipPos, rawTip);

        maintainChain(basePos, smoothedTipPos);
        if (entities.size() < 3) return;

        // FAILSAFE: cheap tripwire — should never fire; enable asserts when tuning.
        assert !activeEffectId.isEmpty()
                : "activeEffectId empty while chain has " + entities.size() + " segments";

        applyIdleMovement();

        Vec3 tipTarget = smoothedTipPos;
        int tipIdx = entities.size() - 1;
        entities.set(tipIdx, entities.get(tipIdx).lerp(tipTarget, TIP_LERP));

        for (int i = entities.size() - 2; i >= 0; i--) {
            Vec3 nextPos = entities.get(i + 1);
            Vec3 dir = entities.get(i).subtract(nextPos);
            if (dir.lengthSqr() < 1e-6) dir = new Vec3(SEGMENT_LENGTH, 0, 0);
            dir = dir.normalize().scale(SEGMENT_LENGTH);
            moveSegmentTowards(i, nextPos.add(dir));
        }

        entities.set(0, smoothedBasePos);

        for (int i = 1; i < entities.size(); i++) {
            Vec3 prevPos = entities.get(i - 1);
            Vec3 dir = entities.get(i).subtract(prevPos);
            if (dir.lengthSqr() < 1e-6) dir = new Vec3(SEGMENT_LENGTH, 0, 0);
            dir = dir.normalize().scale(SEGMENT_LENGTH);
            moveSegmentTowards(i, prevPos.add(dir));
        }

        cachedHelpers = null;

        updateSegmentHitboxes();
        applySegmentImpacts();
        syncTentacles();
    }

    public void syncTentacles() {
        Level level = matriarch.level();
        if (!(level instanceof ServerLevel serverLevel)) return;

        List<ServerPlayer> players = serverLevel.players();
        if (players.isEmpty()) return;

        List<TentacleVectorHelper> helpers = getEntityHelpers();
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