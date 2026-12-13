package com.Harbinger.Spore.Sentities.Fungoid;

import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Sentities.BaseEntities.Fungoid;
import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;

public class Worker extends Fungoid {
    private static final EntityDataAccessor<Integer> ARM_TYPE = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> LEG_TYPE = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TAIL_TYPE = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> EXOSKELETON = SynchedEntityData.defineId(Worker.class, EntityDataSerializers.BOOLEAN);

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

    @Override
    public boolean removeWhenFarAway(double p_21542_) {
        return false;
    }

    public int getAttackAnimTicks(){
        return attackTick;
    }

    @Override
    public void tick() {
        super.tick();
        if (attackTick > 0){
            attackTick--;
        }
        //For Swing Testing
        if (tickCount % 200 == 0){
            attackTick = 10;
        }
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
    }
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("arm_type", entityData.get(ARM_TYPE));
        tag.putInt("leg_type", entityData.get(LEG_TYPE));
        tag.putInt("tail_type", entityData.get(TAIL_TYPE));
        tag.putBoolean("exoskeleton", entityData.get(EXOSKELETON));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(ARM_TYPE, tag.getInt("arm_type"));
        this.entityData.set(LEG_TYPE, tag.getInt("leg_type"));
        this.entityData.set(TAIL_TYPE, tag.getInt("tail_type"));
        this.entityData.set(EXOSKELETON, tag.getBoolean("exoskeleton"));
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
        }else {
            setArmType(0);
        }
    }
    public void setLegType(WorkerLegs type){
        if (getLevel() == FungoidLevels.MEDIUM.getLevel() && type != WorkerLegs.ROUGH){
            setLegType(type.getLevel());
        }else if (getLevel() == FungoidLevels.LARGE.getLevel()){
            setLegType(type.getLevel());
        }else {
            setLegType(0);
        }
    }
    public void setTailType(WorkerTail type){
        if (getLevel() > FungoidLevels.SMALL.getLevel()){
            setTailType(type.getLevel());
        }else {
            setTailType(0);
        }
    }
    public boolean canUseItem(){
        if (getLevel() == FungoidLevels.LARGE.getLevel()){
            return true;
        }
        return getLevel() == FungoidLevels.MEDIUM.getLevel() && getArmType() == WorkerArms.NORMAL.getLevel();
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor p_21434_, DifficultyInstance p_21435_, MobSpawnType p_21436_, @Nullable SpawnGroupData p_21437_, @Nullable CompoundTag p_21438_) {
        setLevel(Util.getRandom(FungoidLevels.values(), this.random));
        setArmType(Util.getRandom(WorkerArms.values(), this.random));
        setLegType(Util.getRandom(WorkerLegs.values(), this.random));
        setTailType(Util.getRandom(WorkerTail.values(), this.random));
        setExoskeletonP(Math.random() < 0.5f);
        return super.finalizeSpawn(p_21434_, p_21435_, p_21436_, p_21437_, p_21438_);
    }
}
