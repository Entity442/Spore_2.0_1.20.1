package com.Harbinger.Spore.Sentities.Fungoid;

import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Sentities.BaseEntities.Fungoid;
import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Worker extends Fungoid {
    private static final EntityDataAccessor<Integer> ARM_TYPE = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> LEG_TYPE = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TAIL_TYPE = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> EXOSKELETON = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> MODEL_HEIGHT = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.FLOAT);
    public static final float SWIM_VALUE = -1.5f;
    public int legOffset = 0;
    public int attackTick = 0;
    public Worker(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, SConfig.SERVER.brute_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, SConfig.SERVER.brute_damage.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR, SConfig.SERVER.brute_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 64)
                .add(Attributes.ATTACK_KNOCKBACK, 1)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1);

    }
    public void travel(Vec3 vec3) {
        if (this.isEffectiveAi() && this.isInFluidType()) {
            float swimValue1 = getTailType() == WorkerTail.WATER.getLevel() ? 0.35f : 0;
            float swimValue2 = getLegType() == WorkerLegs.WATER.getLevel() ? 0.5f : 0;
            float combine = swimValue1 + swimValue2;
            if (combine > 0){
                this.moveRelative(0.1F, vec3);
                this.move(MoverType.SELF, this.getDeltaMovement());
                this.setDeltaMovement(this.getDeltaMovement().scale(combine));
            }else {
                super.travel(vec3);
            }
        } else {
            super.travel(vec3);
        }
    }
    @Override
    public boolean removeWhenFarAway(double p_21542_) {
        return false;
    }

    public int getAttackAnimTicks(){
        return attackTick;
    }

    @Override
    public void onSyncedDataUpdated(@NotNull EntityDataAccessor<?> entityDataAccessor) {
        if (LEVEL.equals(entityDataAccessor) || LEG_TYPE.equals(entityDataAccessor)){
            refreshDimensions();
        }
        super.onSyncedDataUpdated(entityDataAccessor);
    }

    public float getSwimValue(){
        float height = entityData.get(MODEL_HEIGHT);
        boolean offset = legOffset > 0;
        if (getLegType() == WorkerLegs.WATER.getLevel() || offset){
            entityData.set(MODEL_HEIGHT, Mth.lerp(0.025f,height,SWIM_VALUE));
            if (offset){
                legOffset--;
            }
        }else {
            entityData.set(MODEL_HEIGHT, Mth.lerp(0.025f,height,0));
        }
        return entityData.get(MODEL_HEIGHT);
    }


    @Override
    public void tick() {
        super.tick();
        if (attackTick > 0){
            attackTick--;
        }
        //For Swing Testing
        if (tickCount % 200 == 0 && !level().isClientSide){
            this.level().broadcastEntityEvent(this, (byte)4);
            attackTick = 10;
            int i = getLevel();
            if (i > 0){
                setArmType(Util.getRandom(WorkerArms.values(), this.random));
                setLegType(Util.getRandom(WorkerLegs.values(), this.random));
                setTailType(Util.getRandom(WorkerTail.values(), this.random));
                setExoskeletonP(Math.random() < 0.5f);
            }
        }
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

    public void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ARM_TYPE, WorkerArms.NORMAL.getLevel());
        this.entityData.define(LEG_TYPE, WorkerLegs.NORMAL.getLevel());
        this.entityData.define(TAIL_TYPE, WorkerTail.NORMAL.getLevel());
        this.entityData.define(EXOSKELETON, false);
        this.entityData.define(MODEL_HEIGHT, 0f);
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
        if (getLevel() > FungoidLevels.SMALL.getLevel()){
            setTailType(type.getLevel());
        }
    }
    public boolean canUseItem(){
        return getLevel() > FungoidLevels.SMALL.getLevel() && getArmType() == WorkerArms.NORMAL.getLevel();
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor p_21434_, DifficultyInstance p_21435_, MobSpawnType p_21436_, @Nullable SpawnGroupData p_21437_, @Nullable CompoundTag p_21438_) {
        setLevel(Util.getRandom(FungoidLevels.values(), this.random));
        return super.finalizeSpawn(p_21434_, p_21435_, p_21436_, p_21437_, p_21438_);
    }
}
