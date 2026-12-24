package com.Harbinger.Spore.Sentities.Hyper;

import com.Harbinger.Spore.Core.Ssounds;
import com.Harbinger.Spore.Sentities.AI.AOEMeleeAttackGoal;
import com.Harbinger.Spore.Sentities.AI.CustomMeleeAttackGoal;
import com.Harbinger.Spore.Sentities.AI.NeuralProcessing.Experimental.ExpAirPathNavigation;
import com.Harbinger.Spore.Sentities.BaseEntities.Hyper;
import com.Harbinger.Spore.Sentities.BaseEntities.Infected;
import com.Harbinger.Spore.Sentities.FlyingInfected;
import com.Harbinger.Spore.Sentities.MovementControls.InfectedArialMovementControl;
import com.Harbinger.Spore.Sentities.Projectile.VomitPteroBall;
import com.Harbinger.Spore.Core.SConfig;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.entity.PartEntity;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class Ptero extends Hyper implements FlyingInfected, RangedAttackMob {
    private static final EntityDataAccessor<Integer> CHARGE = SynchedEntityData.defineId(Ptero.class, EntityDataSerializers.INT);
    private final PteroMultipart[] subEntities;
    public final PteroMultipart head;
    public final PteroMultipart rightWing;
    public final PteroMultipart leftWing;
    public final PteroMultipart tail;
    public Ptero(EntityType<? extends Infected> type, Level level) {
        super(type, level);
        this.head = new PteroMultipart(this, "head", 1f, 1f);
        this.rightWing = new PteroMultipart(this, "right_wing", 2f, 1f);
        this.leftWing = new PteroMultipart(this, "left_wing", 2f, 1f);
        this.tail = new PteroMultipart(this, "tail", 1f, 1f);
        this.moveControl = new InfectedArialMovementControl(this , 20,false);
        this.navigation = new ExpAirPathNavigation(this,level);
        this.subEntities = new PteroMultipart[]{ this.head, this.rightWing,this.leftWing,this.tail};
        this.setId(ENTITY_COUNTER.getAndAdd(this.subEntities.length + 1) + 1);
    }
    @Override
    public void setId(int p_20235_) {
        super.setId(p_20235_);
        for (int i = 0; i < this.subEntities.length; i++)
            this.subEntities[i].setId(p_20235_ + i + 1);
    }
    @Override
    public boolean isMultipartEntity() {
        return true;
    }

    @Override
    public @Nullable PartEntity<?>[] getParts() {
        return subEntities;
    }

    protected void tickPart(PteroMultipart part, Vec3 vec3i) {
        Vec3 vec3 = (vec3i).yRot(-this.getYRot() * ((float)Math.PI / 180F) - ((float)Math.PI / 2F));
        part.setPos(this.getX() + vec3.x, this.getY() + vec3.y, this.getZ() + vec3.z);
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return Ssounds.PTERA_AMBIENT.get();
    }

    @Override
    public void aiStep() {
        Vec3[] avec3 = new Vec3[this.subEntities.length];
        for(int j = 0; j < this.subEntities.length; ++j) {
            avec3[j] = new Vec3(this.subEntities[j].getX(), this.subEntities[j].getY(), this.subEntities[j].getZ());
        }
        this.tickPart(head,new Vec3(2.5,1.5,0));
        this.tickPart(tail,new Vec3(-1.5,1.25,0));
        this.tickPart(rightWing,new Vec3(0.5,0.25,-2.25));
        this.tickPart(leftWing,new Vec3(0.5,0.25,2.25));
        for(int l = 0; l < this.subEntities.length; ++l) {
            this.subEntities[l].xo = avec3[l].x;
            this.subEntities[l].yo = avec3[l].y;
            this.subEntities[l].zo = avec3[l].z;
            this.subEntities[l].xOld = avec3[l].x;
            this.subEntities[l].yOld = avec3[l].y;
            this.subEntities[l].zOld = avec3[l].z;
        }
        super.aiStep();
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        if (entity instanceof LivingEntity living){
            living.addEffect(new MobEffectInstance(MobEffects.HUNGER,1200,0));
        }
        return super.doHurtTarget(entity);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, SConfig.SERVER.ptero_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, SConfig.SERVER.ptero_damage.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR,  SConfig.SERVER.ptero_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 48)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.ATTACK_KNOCKBACK, 1)
                .add(Attributes.FLYING_SPEED, 0.6);
    }
    @Override
    public List<? extends String> getDropList() {
        return SConfig.DATAGEN.ptero_loot.get();
    }
    public boolean causeFallDamage(float p_147105_, float p_147106_, DamageSource p_147107_) {
        return false;
    }
    @Override
    public void travel(Vec3 vec) {
        if (this.isEffectiveAi() && !this.onGround()) {
            this.moveRelative(0.1F, vec);
            this.move(MoverType.SELF, this.getDeltaMovement().scale(isInWater() ? 0.2 : 1f));
            this.setDeltaMovement(this.getDeltaMovement().scale(0.85D));
        } else {
            super.travel(vec);
        }
        this.setDeltaMovement(getDeltaMovement().add(0,-0.01,0));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(CHARGE, 0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("charge",this.entityData.get(CHARGE));
    }
    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.entityData.set(CHARGE,tag.getInt("charge"));
    }
    public int getCharge(){
        return entityData.get(CHARGE);
    }
    public void setCharge(int i){
        entityData.set(CHARGE,i);
    }
    public void countCharge(){
        int i = getCharge();
        if (i < 20){
            setCharge(i+1);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (tickCount % 20 == 0){
            countCharge();
        }
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1,new RangedAttackGoal(this,1.5,40,8){
            @Override
            public boolean canUse() {
                return getCharge() >= 20 && super.canUse();
            }

            @Override
            public void start() {
                super.start();
                Ptero.this.addDeltaMovement(new Vec3(0,0.3,0));
            }
        });
        this.goalSelector.addGoal(2, new AOEMeleeAttackGoal(this ,1.2,true, 1.2 ,3, livingEntity -> {return TARGET_SELECTOR.test(livingEntity);}){

        @Override
            public void start() {
                super.start();
                Ptero.this.addDeltaMovement(new Vec3(0,0.2,0));
            }
        });
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 1));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
    }

    @Override
    public void performRangedAttack(LivingEntity livingEntity, float v) {
        VomitPteroBall.shoot(this,livingEntity,(float) (SConfig.SERVER.ptero_ranged_damage.get() * SConfig.SERVER.global_damage.get()));
        setCharge(0);
        playSound(Ssounds.PTERA_SHOT.get());
    }
}
