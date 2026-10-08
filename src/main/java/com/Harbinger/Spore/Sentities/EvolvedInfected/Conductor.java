package com.Harbinger.Spore.Sentities.EvolvedInfected;

import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Ssounds;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.AI.CustomMeleeAttackGoal;
import com.Harbinger.Spore.Sentities.AmbientSparks;
import com.Harbinger.Spore.Sentities.BaseEntities.EvolvedInfected;

import com.Harbinger.Spore.Sentities.Projectile.ChainProjectile;
import com.Harbinger.Spore.Sentities.VariantKeeper;
import com.Harbinger.Spore.Sentities.Variants.ConductorVariants;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class Conductor extends EvolvedInfected implements VariantKeeper {
    private int attackAnimationTick;
    protected List<AmbientSparks> sparks = new ArrayList<>();
    private static final EntityDataAccessor<Float> CHARGE = SynchedEntityData.defineId(Conductor.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> DATA_ID = SynchedEntityData.defineId(Conductor.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_ID_TYPE_VARIANT = SynchedEntityData.defineId(Conductor.class, EntityDataSerializers.INT);
    private int beamTicks;

    public Conductor(EntityType<? extends EvolvedInfected> p_33002_, Level p_33003_) {
        super(p_33002_, p_33003_);
    }
    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(3, new CustomMeleeAttackGoal(this, 1.2, false) {
            @Override
            protected double getAttackReachSqr(LivingEntity entity) {
                return 3.0 + entity.getBbWidth() * entity.getBbWidth();}
        });

        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }
    public List<AmbientSparks> getSparks(){
        return sparks;
    }
    @Override
    public List<? extends String> getDropList() {
        return SConfig.DATAGEN.conductor_loot.get();
    }
    public float getCharge(){
        return entityData.get(CHARGE);
    }
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, SConfig.SERVER.conductor_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, SConfig.SERVER.conductor_damage.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR, SConfig.SERVER.conductor_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 32);

    }
    public void handleEntityEvent(byte value) {
        if (value == 4) {
            this.attackAnimationTick = 10;
        }else if (value == 7) {
            this.beamTicks = 20;
        } else {
            super.handleEntityEvent(value);
        }
    }
    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor serverLevelAccessor, DifficultyInstance difficulty, MobSpawnType p_21436_, @Nullable SpawnGroupData p_21437_, @Nullable CompoundTag p_21438_) {
        this.populateDefaultEquipmentSlots(this.random, difficulty);
        setVariant(Util.getRandom(ConductorVariants.values(), random));
        return super.finalizeSpawn(serverLevelAccessor, difficulty, p_21436_, p_21437_, p_21438_);
    }
    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(CHARGE,0f);
        entityData.define(DATA_ID,-1);
        entityData.define(DATA_ID_TYPE_VARIANT,0);
    }
    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(DATA_ID_TYPE_VARIANT, tag.getInt("Variant"));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Variant", this.getTypeVariant());
    }
    @Override
    public boolean doHurtTarget(Entity entity) {
        this.attackAnimationTick = 10;
        this.level().broadcastEntityEvent(this, (byte)4);
        return super.doHurtTarget(entity);
    }

    public void shootChain(LivingEntity target){
        if (level().isClientSide){
            return;
        }
        double spawnX = this.getX();
        double spawnY = this.getY() + 1.5D;
        double spawnZ = this.getZ();
        ChainProjectile chainProjectile = new ChainProjectile(level(),this);
        chainProjectile.moveTo(spawnX, spawnY, spawnZ);
        double dx = target.getX() - this.getX();
        double dy = target.getY() + target.getEyeHeight() - 2;
        double dz = target.getZ() - this.getZ();
        chainProjectile.shoot(dx, dy - chainProjectile.getY() + Math.hypot(dx, dz) * 0.2F, dz, 2, 4.0F);
        level().addFreshEntity(chainProjectile);
    }

    @Override
    public void tick() {
        super.tick();
        boolean client = level().isClientSide;
        if (getTypeVariant() == 1){
            Entity entity = level().getEntity(getAttackedId());
            if (tickCount % 40 == 0 && entity == null){
                LivingEntity target = getTarget();
                if (target != null && hasLineOfSight(target)){
                    shootChain(target);
                }
            }
            if (tickCount % 20 == 0){
                if (entity != null && hasLineOfSight(entity) && entity instanceof LivingEntity living){
                    float dmg = (float) (SConfig.SERVER.conductor_el_small_damage.get() * SConfig.SERVER.global_damage.get());
                    if (living.hurt(level().damageSources().lightningBolt(), dmg)) {
                        if (random.nextFloat() < 0.2f) {
                            living.setRemainingFireTicks(40);
                        }
                        this.playSound(Ssounds.ELECTRIC.get());
                    }
                    entityData.set(CHARGE, 1f);
                }else {
                    setAttackId(-1);
                    entityData.set(CHARGE, 0f);
                }
            }
            return;
        }


        // ----- Passive charge gain from nearby entities (variant 2) -----
        if (tickCount % 20 == 0 && getTypeVariant() == 2) {
            List<LivingEntity> nearby = level().getEntitiesOfClass(
                    LivingEntity.class,
                    this.getBoundingBox().inflate(6, 1, 6),
                    entity -> entity != this && TARGET_SELECTOR.test(entity));
            for (LivingEntity livingEntity : nearby) {
                livingEntity.addEffect(new MobEffectInstance(
                        MobEffects.MOVEMENT_SLOWDOWN, 40, 0, false, false));
                if (!client) {
                    entityData.set(CHARGE, Mth.clamp(getCharge() + 1f, 0f, 20f));
                }
            }
        }

        // ----- Charge drift based on aggression -----
        if (isAggressive()) {
            if (getCharge() < 20f) {
                entityData.set(CHARGE, Math.min(20f, getCharge() + 0.1f));
            }
        } else if (getCharge() > 0f) {
            entityData.set(CHARGE, Math.max(0f, getCharge() - 0.1f));
        }

        // ----- Ambient electric sparks (visual + minor damage) -----
        if (tickCount % 5 == 0 && getCharge() > 0f) {
            float range = Math.abs(getCharge() * 0.15f);
            double inflation = 1.0 + range;
            List<Entity> nearbyEntities = level().getEntities(
                    this, this.getBoundingBox().inflate(inflation));
            int charge = (int) range * 3;
            this.playSound(Ssounds.ELECTRIC.get());

            int sparkCount = random.nextInt(3 + Math.max(0, charge));
            for (int i = 0; i < sparkCount; i++) {
                Vec3 vec3 = Utilities.generatePositionAway(
                        this.position().add(0, 2.2, 0), 1 + range);

                Entity entity = nearbyEntities.isEmpty()
                        ? null
                        : nearbyEntities.get(random.nextInt(nearbyEntities.size()));

                LivingEntity living = null;
                if (entity instanceof LivingEntity livingEntity
                        && livingEntity != this
                        && TARGET_SELECTOR.test(livingEntity)
                        && this.hasLineOfSight(livingEntity)) {
                    living = livingEntity;
                }

                if (client) {
                    AmbientSparks ambientSparks = new AmbientSparks(
                            vec3, living, this, random.nextInt(5, 10));
                    sparks.add(ambientSparks);
                } else if (living != null) {
                    entityData.set(CHARGE, Math.max(0f, getCharge() - 1f));
                    this.playSound(Ssounds.ELECTRIC_SPARK.get());
                    float dmg = (float) (SConfig.SERVER.conductor_el_small_damage.get()
                            * SConfig.SERVER.global_damage.get());
                    if (living.hurt(level().damageSources().lightningBolt(), dmg)) {
                        if (random.nextFloat() < 0.2f) {
                            living.setRemainingFireTicks(40);
                        }
                    }
                }
            }
        }


        // ----- Surge discharge (the big attack) -----
        if (getCharge() >= isSurge()) {
            LivingEntity target = getTarget();
            if (target != null && hasLineOfSight(target)){
                setAttackId(target.getId());
            }

            if (getAttackedId() != -1) {
                Entity clientTarget = level().getEntity(getAttackedId());

                int voltageModifier = target instanceof IronGolem ? 3 : 1;
                if (getTypeVariant() == 2) {
                    voltageModifier *= 2;
                }
                if (clientTarget == null){
                    return;
                }
                if (getTypeVariant() == 3) {
                    // ----- Chain lightning (variant 3) -----
                    List<LivingEntity> victims = level().getEntitiesOfClass(
                            LivingEntity.class, clientTarget.getBoundingBox().inflate(6, 1, 6),
                            entity -> entity != this && TARGET_SELECTOR.test(entity));
                    victims.sort(Comparator.comparingDouble(this::distanceToSqr));

                    LivingEntity owner = this;
                    int chains = Math.min(victims.size(), 3);
                    float dmg = (float) (SConfig.SERVER.conductor_el_discharge_damage.get()
                            * SConfig.SERVER.global_damage.get()
                            * voltageModifier * 0.5);
                    for (int i = 0; i < chains; i++) {
                        LivingEntity living = victims.get(i);

                        if (client) {
                            Vec3 vec3 = Utilities.generatePositionAway(
                                    living.position().add(0, living.getBbHeight() * 0.9, 0),
                                    2);
                            AmbientSparks ambientSparks = new AmbientSparks(
                                    vec3, living, owner, 20);
                            sparks.add(ambientSparks);
                            owner = living;
                        } else {
                            if (living.hurt(level().damageSources().lightningBolt(), dmg)) {
                                living.setRemainingFireTicks(40);
                            }
                        }
                    }
                } else {
                    // ----- Single-target discharge -----
                    if (!client) {
                        beamTicks = 20;
                        level().broadcastEntityEvent(this, (byte) 7);
                        float dmg = (float) (SConfig.SERVER.conductor_el_discharge_damage.get()
                                * SConfig.SERVER.global_damage.get()
                                * voltageModifier);
                        if (clientTarget.hurt(level().damageSources().lightningBolt(), dmg)) {
                            clientTarget.setRemainingFireTicks(100);
                        }
                    }
                }

                if (!client) {
                    entityData.set(CHARGE, Math.max(0f, getCharge() - 10f));
                }
                this.playSound(Ssounds.ELECTRIC_DISCHARGE.get());
            }
        }

        // ----- Client-side spark lifecycle -----
        if (client && !sparks.isEmpty()) {
            Iterator<AmbientSparks> it = sparks.iterator();
            while (it.hasNext()) {
                AmbientSparks spark = it.next();
                spark.TickSpark();
                if (spark.life >= spark.maxLife) {
                    it.remove();
                }
            }
        }
    }
    public int isSurge(){
        return getTypeVariant() == 2 ? 20 : 10;
    }

    public int getAttackedId(){
        return entityData.get(DATA_ID);
    }
    public void setAttackId(int i){
        entityData.set(DATA_ID,i);
    }
    public void setAttackId(LivingEntity i){
        entityData.set(DATA_ID,i == null ? -1 : i.getId());
    }
    public int getBeamTicks(){
        return beamTicks;
    }
    @Override
    public void aiStep() {
        super.aiStep();
        if (this.attackAnimationTick > 0) {
            --this.attackAnimationTick;
        }
        if(beamTicks > 0){
            beamTicks--;
            if (beamTicks <= 1){
                setAttackId(-1);
            }
        }
    }

    @Override
    public boolean addEffect(MobEffectInstance effectInstance, @Nullable Entity entity) {
        if (effectInstance.getEffect().isBeneficial()){
            return super.addEffect(effectInstance, entity);
        }
        return false;
    }


    public int getAttackAnimationTick(){
        return attackAnimationTick;
    }

    protected SoundEvent getAmbientSound() {
        return Ssounds.SCIENTIST_AMBIENT.get();
    }

    protected SoundEvent getDeathSound() {
        return Ssounds.INF_DAMAGE.get();
    }

    protected SoundEvent getStepSound() {
        return SoundEvents.ZOMBIE_STEP;
    }

    protected void playStepSound(BlockPos p_34316_, BlockState p_34317_) {
        this.playSound(this.getStepSound(), 0.15F, 1.0F);
    }

    public ConductorVariants getVariant() {
        return ConductorVariants.byId(this.getTypeVariant() & 255);
    }

    public int getTypeVariant() {
        return this.entityData.get(DATA_ID_TYPE_VARIANT);
    }

    @Override
    public void setVariant(int i) {
        this.entityData.set(DATA_ID_TYPE_VARIANT,
                (i >= 0 && i < ConductorVariants.values().length) ? i : 0);
    }

    @Override
    public int amountOfMutations() {
        return ConductorVariants.values().length;
    }

    private void setVariant(ConductorVariants variant) {
        this.entityData.set(DATA_ID_TYPE_VARIANT, variant.getId() & 255);
    }
}
