package com.Harbinger.Spore.Sentities.Fungoid;

import com.Harbinger.Spore.Core.*;
import com.Harbinger.Spore.Sentities.AI.AOEMeleeAttackGoal;
import com.Harbinger.Spore.Sentities.AI.FleeUntilUnseenGoal;
import com.Harbinger.Spore.Sentities.AI.HybridPathNavigation;
import com.Harbinger.Spore.Sentities.ArmorPersentageBypass;
import com.Harbinger.Spore.Sentities.BaseEntities.Fungoid;
import com.Harbinger.Spore.Sentities.MovementControls.SmoothLookControl;
import com.Harbinger.Spore.Sentities.MovementControls.WaterXlandMovement;
import com.Harbinger.Spore.Sentities.Projectile.ThrownTumor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;

import static com.Harbinger.Spore.ExtremelySusThings.Utilities.biomass;

public class Worker extends Fungoid implements RangedAttackMob , ArmorPersentageBypass {
    private static final EntityDataAccessor<Integer> ARM_TYPE = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> LEG_TYPE = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TAIL_TYPE = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> EXOSKELETON = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> MODEL_HEIGHT = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> FUNGOID_GROW_AN = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    public static final float SWIM_VALUE = -1.5f;
    public int shootTimeOut;
    public int legOffset = 0;
    public int attackTick = 0;
    public int meleeTimeOut = 0;
    public int waterTicks = 0;
    public int rangedTicks = 0;
    public int damageTicks = 0;
    public int stepUpTicks = 0;
    public Worker(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        jumpControl = new Worker.FungoidJumpControl(this);
        this.moveControl = new WaterXlandMovement(this);
        this.navigation = new HybridPathNavigation(this,this.level());
        this.lookControl = new SmoothLookControl(this,3.0f,2.0f, 0.1f);
    }
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MatriarchConfig.SERVER.worker_hp_small.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, MatriarchConfig.SERVER.worker_damage_small.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR, MatriarchConfig.SERVER.worker_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 48)
                .add(Attributes.ATTACK_KNOCKBACK, 1)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }
    public void updateAttributes(){
        int i = getLevel();
        AttributeInstance hp = getAttribute(Attributes.MAX_HEALTH);
        AttributeInstance damage = getAttribute(Attributes.ATTACK_DAMAGE);
        if (hp != null){
            hp.setBaseValue(getHealthPerLevel(i));
        }
        if (damage != null){
            damage.setBaseValue(getDamagePerLevel(i));
        }
    }
    private double getHealthPerLevel(int i){
        return switch (i) {
            case 1 -> MatriarchConfig.SERVER.worker_hp_medium.get() * SConfig.SERVER.global_health.get();
            case 2 -> MatriarchConfig.SERVER.worker_hp_big.get() * SConfig.SERVER.global_health.get();
            default -> MatriarchConfig.SERVER.worker_hp_small.get() * SConfig.SERVER.global_health.get();
        };
    }
    private double getDamagePerLevel(int i){
        return switch (i) {
            case 1 -> MatriarchConfig.SERVER.worker_damage_medium.get() * SConfig.SERVER.global_damage.get();
            case 2 -> MatriarchConfig.SERVER.worker_damage_big.get() * SConfig.SERVER.global_damage.get();
            default -> MatriarchConfig.SERVER.worker_damage_small.get() * SConfig.SERVER.global_damage.get();
        };
    }
    public void countCounters(){
        if (meleeTimeOut > 0) meleeTimeOut--;
        if (waterTicks > 0) waterTicks--;
        if (rangedTicks > 0) rangedTicks--;
        if (damageTicks > 0) damageTicks--;
        if (stepUpTicks > 0) stepUpTicks--;
        if (shootTimeOut > 0) shootTimeOut--;
    }
    public void travel(Vec3 vec3) {
        boolean lv1 = getLevel() == 0;
        float swimValue1 = getTailType() == WorkerTail.WATER.getLevel() ? 0.35f : 0;
        float swimValue2 = getLegType() == WorkerLegs.WATER.getLevel() ? 0.5f : 0;
        float combine = swimValue1 + swimValue2;
        if (this.isEffectiveAi() && this.isInFluidType()) {
            if (combine > 0){
                if (horizontalCollision){
                    this.addDeltaMovement(new Vec3(0,0.1,0));
                }
                this.moveRelative(0.1F, vec3);
                this.move(MoverType.SELF, this.getDeltaMovement());
                this.setDeltaMovement(this.getDeltaMovement().scale(combine));
            }else {
                super.travel(vec3);
            }
        } else {
            super.travel(swimValue2 > 0 || legOffset > 0 ? vec3.scale(0.1) : lv1 ? vec3.scale(1.1) : vec3);
        }
    }
    @Override
    public boolean removeWhenFarAway(double p_21542_) {
        return false;
    }
    @Override
    public boolean addEffect(MobEffectInstance instance, @org.jetbrains.annotations.Nullable Entity entity) {
        if (instance.getEffect().getCategory() == MobEffectCategory.HARMFUL && instance.getAmplifier() < 1){
            return false;
        }
        return super.addEffect(instance, entity);
    }

    public int getAttackAnimTicks(){
        return attackTick;
    }

    @Override
    public void onSyncedDataUpdated(@NotNull EntityDataAccessor<?> entityDataAccessor) {
        boolean val = LEG_TYPE.equals(entityDataAccessor);
        boolean levelUp = LEVEL.equals(entityDataAccessor);
        int i = getLevel();
        int e = getLegType();
        int stepUp = i > 0 ? 1 : 0;
        stepUp = e == 2 ? 2 : stepUp;
        if (levelUp || val){
            if (val){
                setMaxUpStep(stepUp);
            }
            refreshDimensions();
        }
        if (levelUp){
            updateAttributes();
            setFungoidGrowAn(20);
        }
        super.onSyncedDataUpdated(entityDataAccessor);
    }

    public float getSwimValue(){
        float height = entityData.get(MODEL_HEIGHT);
        boolean offset = legOffset > 0;
        if (getLegType() == WorkerLegs.WATER.getLevel() || offset){
            entityData.set(MODEL_HEIGHT, Mth.lerp(0.025f,height,SWIM_VALUE));
        }else {
            entityData.set(MODEL_HEIGHT, Mth.lerp(0.025f,height,0));
        }
        return entityData.get(MODEL_HEIGHT);
    }

    public void countUpMelee(int e){
        if (meleeTimeOut < 20){
            meleeTimeOut = meleeTimeOut + e;
        }
    }
    public void countUpWater(int i){
        if (waterTicks < 10){
            waterTicks = waterTicks + i;
        }
    }
    public void countUpRange(){
        if (rangedTicks < 20){
            rangedTicks++;
        }
    }
    public void countUpDamageTicks(int i){
        if (damageTicks < 20){
            damageTicks  = damageTicks +i;
        }
    }
    public void countUpStep(){
        if (stepUpTicks < 30 && getLevel() == FungoidLevels.LARGE.getLevel()){
            stepUpTicks = stepUpTicks + 5;
        }
    }

    @Override
    public boolean hurt(DamageSource source, float val) {
        if (val > 10 && getLevel() == FungoidLevels.LARGE.getLevel()){
            countUpDamageTicks(5);
        }
        if (getExoskeleton()){
            val = (float) (val * (1 - (0.01f * MatriarchConfig.SERVER.worker_hardening_reduction.get())));
        }
        return super.hurt(source, val);
    }

    protected void breakNearbyBlocks() {
        int i = getLevel();
        if (i <= 0){
            return;
        }
        double breaking = i == 1 ? SConfig.SERVER.hyper_bd.get() : SConfig.SERVER.calamity_bd.get();
        MoveControl moveControl1 = getMoveControl();
        boolean below = moveControl1.getWantedY() < getY()- 1;
        boolean above = moveControl1.getWantedY() > getY()+1;
        double digVal = below ? -1 : above ? 1.5 : 0.5;
        AABB aabb = getBoundingBox().inflate(0.2D).move(0, digVal, 0);
        if (above){
            countUpStep();
        }
        for (BlockPos pos : BlockPos.betweenClosed(
                Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ),
                Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {

            BlockState state = level().getBlockState(pos);
            float value = state.getDestroySpeed(this.level(),pos);
            if (breaking > value  || state.is(biomass)) {
                interactBlock(pos, level());
            }
        }
    }
    public boolean interactBlock(BlockPos blockPos, Level level) {
        BlockState state = level.getBlockState(blockPos);
        if (state.is(biomass)){
            return level.setBlock(blockPos, Sblocks.MEMBRANE_BLOCK.get().defaultBlockState(), 3);
        }
        return level.destroyBlock(blockPos, false, this);
    }

    @Override
    public void tick() {
        super.tick();
        if (attackTick > 0){
            attackTick--;
        }
        if (legOffset > 0){
            legOffset--;
        }
        tickAnim();

        if (tickCount % 20 == 0 && !level().isClientSide){
            boolean water = isInWater();
            if (horizontalCollision || (water && verticalCollisionBelow)){
                breakNearbyBlocks();
            }
            if (water){
                countUpWater(2);
            }
            if (tickCount % 40 == 0){
                if (getHealth() < getMaxHealth()){
                    heal(1);
                }
                countCounters();
                WorkerLegs legs;
                legs = waterTicks > 5 ? WorkerLegs.WATER : stepUpTicks > 5 ? WorkerLegs.ROUGH : WorkerLegs.NORMAL;
                setLegType(legs);
                setExoskeletonP(damageTicks > 0);
                WorkerTail tail;
                tail = rangedTicks > 0 ? WorkerTail.RANGED : waterTicks > 0 ? WorkerTail.WATER : WorkerTail.NORMAL;
                setTailType(tail);
                setArmType(meleeTimeOut > 10 ? WorkerArms.ATTACK : WorkerArms.NORMAL);
            }
            if (tickCount % 60 == 0 && shootTimeOut <= 0){
                LivingEntity target = getTarget();
                if (getTailType() == WorkerTail.RANGED.getLevel() && target != null && target.hasLineOfSight(target)){
                    for (int i = 0;i<random.nextInt(1,3);i++){
                        performRangedAttack(target,0);
                    }
                }
            }
        }
    }

    @Override
    protected void registerGoals() {
        addTargettingGoals();
        goalSelector.addGoal(2,new FleeUntilUnseenGoal(this){
            @Override
            public boolean canUse() {
                return !shouldAttack() && super.canUse();
            }
        });
        goalSelector.addGoal(3, new WorkerSplitGoal(this));
        goalSelector.addGoal(3, new WorkerMergeGoal(this));
        goalSelector.addGoal(4,new FungoidMeleeAttackGoal(this));
        goalSelector.addGoal(5, new RandomStrollGoal(this,1));
        goalSelector.addGoal(6, new RandomLookAroundGoal(this));
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        float inflation = getLevel() == FungoidLevels.SMALL.getLevel() ? 1f :  3f;
        if (getLegType() == WorkerLegs.WATER.getLevel()){
            inflation = 2f;
        }
        return super.getDimensions(pose).scale(inflation);
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        if (entity instanceof  LivingEntity living){
            if (living.getArmorValue() > 0){
                countUpMelee(5);
            }
            living.addEffect(new MobEffectInstance(Seffects.MYCELIUM.get(),200,1));
        }
        attackTick = 10;
        this.level().broadcastEntityEvent(this, (byte)4);
        return super.doHurtTarget(entity);
    }

    public void handleEntityEvent(byte value) {
        if (value == 4) {
            this.attackTick = 10;
        }else if (value == 5) {
            this.legOffset = 100;
        } else {
            super.handleEntityEvent(value);
        }
    }
    public boolean shouldAttack(){
        if (horizontalCollision){
            return true;
        }
        int level = getLevel();
        double health = getHealth();
        if (level == 0){
            return health > (getMaxHealth() * 0.75);
        }
        return health > (getMaxHealth() * 0.5);
    }

    public void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ARM_TYPE, WorkerArms.NORMAL.getLevel());
        this.entityData.define(LEG_TYPE, WorkerLegs.NORMAL.getLevel());
        this.entityData.define(TAIL_TYPE, WorkerTail.NORMAL.getLevel());
        this.entityData.define(EXOSKELETON, false);
        this.entityData.define(MODEL_HEIGHT, 0f);
        this.entityData.define(FUNGOID_GROW_AN, 0);
    }
    public int getGrowAnim(){return entityData.get(FUNGOID_GROW_AN);}
    public void setFungoidGrowAn(int val){entityData.set(FUNGOID_GROW_AN,val);}
    public void tickAnim(){
        int i = getGrowAnim();
        if (i > 0){
            setFungoidGrowAn(i-1);
        }
    }
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("arm_type", entityData.get(ARM_TYPE));
        tag.putInt("leg_type", entityData.get(LEG_TYPE));
        tag.putInt("tail_type", entityData.get(TAIL_TYPE));
        tag.putBoolean("exoskeleton", entityData.get(EXOSKELETON));
        tag.putFloat("height", entityData.get(MODEL_HEIGHT));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(ARM_TYPE, tag.getInt("arm_type"));
        this.entityData.set(LEG_TYPE, tag.getInt("leg_type"));
        this.entityData.set(TAIL_TYPE, tag.getInt("tail_type"));
        this.entityData.set(EXOSKELETON, tag.getBoolean("exoskeleton"));
        this.entityData.set(MODEL_HEIGHT, tag.getFloat("height"));
    }
    public int getArmType(){return entityData.get(ARM_TYPE);}
    public int getLegType(){return entityData.get(LEG_TYPE);}
    public int getTailType(){return entityData.get(TAIL_TYPE);}
    public boolean getExoskeleton(){return entityData.get(EXOSKELETON);}
    protected void setArmType(int type){entityData.set(ARM_TYPE,type);}
    protected void setLegType(int type){entityData.set(LEG_TYPE,type);}
    protected void setTailType(int type){entityData.set(TAIL_TYPE,type);}
    protected void setExoskeleton(boolean type){entityData.set(EXOSKELETON,type);}
    public void setExoskeletonP(boolean type){
        boolean value = getLevel() == FungoidLevels.LARGE.getLevel();
        if (value){
            setExoskeleton(type);
        }else {
            setExoskeleton(false);
        }
    }
    public void setArmType(WorkerArms type){
        if (getLevel() > FungoidLevels.SMALL.getLevel()){
            setArmType(type.getLevel());
        }
    }
    public void setLegType(WorkerLegs type){
        int i = getLegType();
        if (getLevel() == FungoidLevels.MEDIUM.getLevel() && type != WorkerLegs.ROUGH){
            triggerLegAnim(i,type);
            setLegType(type.getLevel());
        }else if (getLevel() == FungoidLevels.LARGE.getLevel()){
            triggerLegAnim(i,type);
            setLegType(type.getLevel());
        }
    }
    public void triggerLegAnim(int i,WorkerLegs type){
        if (i != type.getLevel() && !level().isClientSide){
            this.legOffset = 100;
            this.level().broadcastEntityEvent(this, (byte)5);
        }
    }
    public void setTailType(WorkerTail type){
        int e = getTailType();
        if (e == type.getLevel()){
            return;
        }
        if (getLevel() > FungoidLevels.SMALL.getLevel()){
            if (type.getLevel() == WorkerTail.RANGED.getLevel()){
                shootTimeOut = 3;
            }
            setTailType(type.getLevel());
        }
    }
    public boolean canUseItem(){
        return getLevel() > FungoidLevels.SMALL.getLevel() && getArmType() == WorkerArms.NORMAL.getLevel();
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor p_21434_, DifficultyInstance p_21435_, MobSpawnType p_21436_, @Nullable SpawnGroupData p_21437_, @Nullable CompoundTag p_21438_) {
        this.setItemSlot(EquipmentSlot.MAINHAND,new ItemStack(Items.BREAD));
        this.setItemSlot(EquipmentSlot.OFFHAND,new ItemStack(Items.PORKCHOP));
        return super.finalizeSpawn(p_21434_, p_21435_, p_21436_, p_21437_, p_21438_);
    }

    @Override
    public void performRangedAttack(LivingEntity livingEntity, float v) {
        Vec3 vec3 = (new Vec3(0.5, 3.5, 0.0D)).yRot(-this.getYRot() * ((float)Math.PI / 180F) - ((float)Math.PI / 2F));
        ThrownTumor tumor = new ThrownTumor(level(), this);
        double dx = livingEntity.getX() - this.getX();
        double dy = livingEntity.getY() + livingEntity.getEyeHeight();
        double dz = livingEntity.getZ() - this.getZ();
        tumor.setMobEffect(Seffects.MYCELIUM.get());
        tumor.moveTo(position().add(vec3));
        tumor.shoot(dx, dy - tumor.getY() + Math.hypot(dx, dz) * 0.1F, dz, 2f, 8.0F);
        level().addFreshEntity(tumor);
    }

    @Override
    public float amountOfDamage(float value) {
        if (getArmType() == WorkerArms.ATTACK.getLevel()){
            int i = getLevel();
            return (float) (0.1f * getDamagePerLevel(i));
        }
        return value;
    }

    private static class FungoidJumpControl extends JumpControl{
        private final Worker worker;
        public FungoidJumpControl(Worker mob) {
            super(mob);
            worker = mob;
        }

        @Override
        public void jump() {
            worker.countUpStep();
            super.jump();
        }
    }

    private class FungoidMeleeAttackGoal extends AOEMeleeAttackGoal{
        public FungoidMeleeAttackGoal(PathfinderMob mob) {
            super(mob, 2, true,1.2 ,5, livingEntity -> {return TARGET_SELECTOR.test(livingEntity);});
        }

        @Override
        public boolean canUse() {
            return shouldAttack() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return shouldAttack() && super.canContinueToUse();
        }

        @Override
        public void tick() {
            super.tick();
            if (tickCount % 5 == 0 && mob instanceof Worker worker){
                LivingEntity livingentity = this.mob.getTarget();
                if (livingentity != null && livingentity.distanceToSqr(mob) > 100 && (!mob.isInWater() || !livingentity.isInWater())){
                    worker.countUpRange();
                }
            }
        }
    }


    public static class WorkerSplitGoal extends Goal {
        private final Worker worker;
        public WorkerSplitGoal(Worker worker) {
            this.worker = worker;
            this.setFlags(EnumSet.noneOf(Flag.class));
        }

        @Override
        public boolean canUse() {
            if (worker.level().isClientSide) return false;
            if (worker.getLevel() == 0) return false;
            if (worker.shouldAttack()) return false;
            return worker.isAlive();
        }

        @Override
        public void start() {
            if (!(worker.level() instanceof ServerLevel serverLevel)) return;
            Vec3 center = worker.position();
            float yaw = worker.getYRot();
            serverLevel.sendParticles(ParticleTypes.EXPLOSION_EMITTER, center.x, center.y, center.z, 1, 0, 0, 0, 1);
            for (int i = 0;i<=worker.getLevel();i++){
                spawnChild(serverLevel, center, yaw, worker);
            }
            worker.discard();
        }

        private void spawnChild(ServerLevel level, Vec3 pos, float yaw, Worker parent) {
            float damage = parent.getMaxHealth() - parent.getHealth();
            damage = damage * 0.3f;
            Worker child = new Worker(Sentities.WORKER.get(), level);
            child.moveTo(pos.x, pos.y, pos.z, yaw, 0f);
            child.setHealth(child.getMaxHealth() - damage);
            level.addFreshEntity(child);
        }

        @Override
        public boolean canContinueToUse() {
            return false;
        }
    }
    public static class WorkerMergeGoal extends Goal {
        private static final double SEARCH_RANGE = 24.0;
        private static final double MERGE_DISTANCE_SQ = 4.0; // ~2 blocks

        private final Worker worker;
        private Worker mergeTarget;
        public WorkerMergeGoal(Worker worker) {
            this.worker = worker;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            if (worker.level().isClientSide) return false;
            if (worker.getLevel() > 0) return false;
            if (worker.getHealth() < worker.getMaxHealth()) return false;
            if (!worker.isAlive()) return false;

            Worker candidate = findMergePartner();
            if (candidate == null) return false;

            this.mergeTarget = candidate;
            return true;
        }

        private Worker findMergePartner() {
            AABB box = worker.getBoundingBox().inflate(SEARCH_RANGE);
            List<Worker> workers = worker.level().getEntitiesOfClass(
                    Worker.class, box,
                    w -> w != worker
                            && w.isAlive()
                            && (w.getLevel() < 2)
            );
            Worker best = null;
            double bestDist = Double.MAX_VALUE;
            for (Worker w : workers) {
                double d = worker.distanceToSqr(w);
                if (d < bestDist) {
                    bestDist = d;
                    best = w;
                }
            }
            return best;
        }

        @Override
        public boolean canContinueToUse() {
            if (mergeTarget == null || !mergeTarget.isAlive() || mergeTarget.getLevel() > 1) return false;
            if (worker.getLevel() > 0) return false;
            if (worker.getHealth() < worker.getMaxHealth()) return false;
            return !(worker.distanceToSqr(mergeTarget) > SEARCH_RANGE * SEARCH_RANGE);
        }

        @Override
        public void start() {
        }

        @Override
        public void tick() {
            if (mergeTarget == null && worker.tickCount % 10 != 0) return;

            worker.getLookControl().setLookAt(mergeTarget, 30f, 30f);

            double distSq = worker.distanceToSqr(mergeTarget);
            if (distSq <= MERGE_DISTANCE_SQ) {
                if (worker.random.nextInt(5) == 0 && mergeTarget.isAlive()){
                    performMerge();
                }
                return;
            }
            PathNavigation nav = worker.getNavigation();
            if (nav.isDone()) {
                nav.moveTo(mergeTarget.getX(), mergeTarget.getY(), mergeTarget.getZ(), 1.2);
            }
        }

        private void performMerge() {
            if (mergeTarget == null) return;
            int level = mergeTarget.getLevel();
            if (level < FungoidLevels.LARGE.getLevel()) {
                mergeTarget.setLevel(level == 0 ? FungoidLevels.MEDIUM : FungoidLevels.LARGE);
                mergeTarget.heal(25);
                worker.discard();
            }
            mergeTarget = null;
        }

        @Override
        public void stop() {
            mergeTarget = null;
            worker.getNavigation().stop();
        }
    }
}
