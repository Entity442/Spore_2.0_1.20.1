package com.Harbinger.Spore.Sentities.Matriarch.Others;

import com.Harbinger.Spore.Core.MatriarchConfig;
import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Sentities;
import com.Harbinger.Spore.Core.Ssounds;
import com.Harbinger.Spore.Sentities.BaseEntities.Infected;
import com.Harbinger.Spore.Sentities.BaseEntities.Organoid;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import com.Harbinger.Spore.Sentities.Fungoid.FungoidBlob;
import com.Harbinger.Spore.Sentities.Matriarch.CradleGrabTentacle;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;

public class Cradle extends Organoid {
    public static final EntityDataAccessor<Integer> BIOMASS = SynchedEntityData.defineId(Cradle.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> TARGET = SynchedEntityData.defineId(Cradle.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Vector3f> ARM = SynchedEntityData.defineId(Cradle.class, EntityDataSerializers.VECTOR3);
    private final CradleGrabTentacle tentacle;
    public Cradle(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        tentacle = new CradleGrabTentacle(this,new Vec3(0,1.5,0),new Vec3(0,7.5,0));
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return Ssounds.CRADLE_AMBIENT.get();
    }

    @Override
    public List<? extends String> getDropList() {
        return SConfig.DATAGEN.cradle_loot.get();
    }



    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(BIOMASS,0);
        entityData.define(TARGET,0);
        entityData.define(ARM,new Vector3f());
    }
    public int getTargetId(){
        return entityData.get(TARGET);
    }
    public Entity getSyncTarget(){
        return level().getEntity(getTargetId());
    }
    public int getBiomass(){return entityData.get(BIOMASS);}
    public void addBiomass(int val){
        int biomass = getBiomass();
        entityData.set(BIOMASS,biomass+val);
    }
    public void removeBiomass(int val){
        int biomass = getBiomass();
        entityData.set(BIOMASS,biomass-val);
    }
    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("biomass", this.entityData.get(BIOMASS));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(BIOMASS, tag.getInt("biomass"));
    }
    @Override
    public void setTarget(@Nullable LivingEntity living) {
        if (living instanceof Player){
            return;
        }
        super.setTarget(living);
        this.entityData.set(TARGET,living == null ? -1 : living.getId());
    }

    @Override
    public boolean removeWhenFarAway(double p_21542_) {
        return false;
    }

    @Override
    protected void registerGoals() {
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>
                (this, Infected.class,  true){
            @Override
            public boolean canUse() {
                return getBiomass() < 100 && super.canUse();
            }

            @Override
            protected AABB getTargetSearchArea(double value) {
                return this.mob.getBoundingBox().inflate(value, value, value);
            }
        });
    }

    @Override
    protected void positionRider(Entity entity, MoveFunction moveFunction) {
        Vector3f vector3f = entityData.get(ARM);
        moveFunction.accept(entity, vector3f.x(), vector3f.y(), vector3f.z());
    }

    @Override
    public void tick() {
        super.tick();
        tentacle.applyIK();
        if (!level().isClientSide){
            Vec3 vec3 = tentacle.getEntities().get(0);
            entityData.set(ARM,new Vector3f(vec3.toVector3f()));
            if (tickCount % 200 == 0){
                int biomass = MatriarchConfig.SERVER.cradleBiomassCost.get();
                if (getBiomass() > biomass){
                    summonBlob();
                    removeBiomass(biomass);
                }
            }
            if (tickCount % 100 == 0){
                entityData.set(BIOMASS,entityData.get(BIOMASS)+1);
            }
        }
    }
    public void summonBlob(){
        double randomX = (random.nextFloat() - random.nextFloat()) * 0.5f;
        double randomZ = (random.nextFloat() - random.nextFloat()) * 0.5f;
        FungoidBlob blob = new FungoidBlob(Sentities.FUNGOID_BLOB.get(),level());
        blob.moveTo(this.position().add(0,3.5,0));
        blob.setDeltaMovement(new Vec3(randomX,0.1,randomZ));
        blob.setFungoidType(0);
        level().addFreshEntity(blob);
    }
    public CradleGrabTentacle getTentacle(){return tentacle;}

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MatriarchConfig.SERVER.cradle_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0)
                .add(Attributes.ARMOR, MatriarchConfig.SERVER.cradle_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 16)
                .add(Attributes.KNOCKBACK_RESISTANCE, 10)
                .add(Attributes.ATTACK_KNOCKBACK, 3);

    }
}
