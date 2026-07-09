package com.Harbinger.Spore.Sentities.EvolvedInfected;

import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Sentities;
import com.Harbinger.Spore.Core.Ssounds;
import com.Harbinger.Spore.Damage.SdamageTypes;
import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.AI.CustomMeleeAttackGoal;
import com.Harbinger.Spore.Sentities.AI.FloatDiveGoal;
import com.Harbinger.Spore.Sentities.AI.HurtTargetGoal;
import com.Harbinger.Spore.Sentities.AI.LocHiv.BufferAI;
import com.Harbinger.Spore.Sentities.ArmedInfected;
import com.Harbinger.Spore.Sentities.BaseEntities.EvolvedInfected;
import com.Harbinger.Spore.Sentities.BaseEntities.Infected;
import com.Harbinger.Spore.Sentities.BasicInfected.InfectedPlayer;
import com.Harbinger.Spore.Sentities.EvolvingInfected;
import com.Harbinger.Spore.Sentities.Hyper.Inquisitor;
import com.Harbinger.Spore.Sentities.SporeVibrationParameters;
import com.Harbinger.Spore.Sentities.SporeVibrationUser;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.monster.warden.WardenAi;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.DynamicGameEventListener;
import net.minecraft.world.level.gameevent.EntityPositionSource;
import net.minecraft.world.level.gameevent.PositionSource;
import net.minecraft.world.level.gameevent.vibrations.VibrationSystem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.function.BiConsumer;

public class Charger extends EvolvedInfected implements VibrationSystem , SporeVibrationParameters, ArmedInfected,HasUsableSlot {
    private final DynamicGameEventListener<Listener> dynamicGameEventListener = new DynamicGameEventListener<>(new VibrationSystem.Listener(this));
    private final VibrationSystem.User vibrationUser = new SporeVibrationUser(this,this);
    private final VibrationSystem.Data vibrationData = new VibrationSystem.Data();
    public static final EntityDataAccessor<BlockPos> ATTACK_POSITION = SynchedEntityData.defineId(Charger.class, EntityDataSerializers.BLOCK_POS);
    private int earAnimationTick;
    private int meleeAttackTicks;
    private int meleeAttackTicksAnimation;
    public Charger(EntityType<? extends Monster> p_33002_, Level p_33003_) {
        super(p_33002_, p_33003_);
    }
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(2, new HurtTargetGoal(this , livingEntity -> {return TARGET_SELECTOR.test(livingEntity);}, Infected.class).setAlertOthers(Infected.class));
        this.goalSelector.addGoal(2,new CustomMeleeAttackGoal(this,1.5,true)
        {
            @Override
            public boolean canUse() {
                return super.canUse() && meleeAttackTicks > 0;
            }

            @Override
            public boolean canContinueToUse() {
                return super.canContinueToUse() && meleeAttackTicks > 0;
            }
        });
        this.goalSelector.addGoal(3,new RushToSoundGoal(this));
        this.goalSelector.addGoal(4 ,new BufferAI(this ));
        this.goalSelector.addGoal(4,new RandomStrollGoal(this,1));
        this.goalSelector.addGoal(6,new FloatDiveGoal(this));
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        playMeleeAnimation();
        return super.doHurtTarget(entity);
    }
    public void playMeleeAnimation(){
        meleeAttackTicksAnimation = 10;
        this.level().broadcastEntityEvent(this, (byte)4);
    }
    public int getMeleeAttackTicks(){return meleeAttackTicksAnimation;}

    @Override
    public void setTarget(@Nullable LivingEntity living) {
        super.setTarget(living);
        if (living != null && living.isAlive()){
            meleeAttackTicks = 200;
        }
    }

    @Override
    public List<? extends String> getDropList() {
        return SConfig.DATAGEN.inf_knight_loot.get();
    }
    @Override
    public DamageSource getCustomDamage(LivingEntity entity) {
        if (Math.random() < 0.3){
            return SdamageTypes.knight_damage(this);
        }
        return super.getCustomDamage(entity);
    }
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, SConfig.SERVER.knight_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, SConfig.SERVER.knight_damage.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR, SConfig.SERVER.knight_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 32)
                .add(Attributes.ATTACK_KNOCKBACK, 1);

    }
    protected void populateDefaultEquipmentSlots(RandomSource p_219059_, DifficultyInstance p_219060_) {
        InfectedPlayer.createName(this,SConfig.DATAGEN.name.get());
        InfectedPlayer.createItems(this,EquipmentSlot.HEAD,SConfig.DATAGEN.player_h.get());
        InfectedPlayer.createItems(this,EquipmentSlot.CHEST,SConfig.DATAGEN.player_c.get());
        InfectedPlayer.createItems(this,EquipmentSlot.LEGS,SConfig.DATAGEN.player_l.get());
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor serverLevelAccessor, DifficultyInstance instance, MobSpawnType p_21436_, @Nullable SpawnGroupData p_21437_, @Nullable CompoundTag p_21438_) {
        ((GroundPathNavigation)this.getNavigation()).setCanOpenDoors(true);
        this.populateDefaultEquipmentSlots(this.random, instance);
        return super.finalizeSpawn(serverLevelAccessor, instance, p_21436_, p_21437_, p_21438_);
    }
    @Override
    public void tick() {
        super.tick();
        if (this.level() instanceof ServerLevel serverLevel) {
            Ticker.tick(serverLevel, this.vibrationData, this.vibrationUser);
        }
        if (earAnimationTick > 0){
            earAnimationTick--;
        }
        if (meleeAttackTicks > 0){
            meleeAttackTicks--;
        }
        if (meleeAttackTicksAnimation > 0){
            meleeAttackTicksAnimation--;
        }
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ATTACK_POSITION,BlockPos.ZERO);
    }
    protected SoundEvent getAmbientSound() {
        return Ssounds.CHARGER_AMBIENT.get();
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
    public void updateDynamicGameEventListener(BiConsumer<DynamicGameEventListener<?>, ServerLevel> serverLevelBiConsumer) {
        Level level = this.level();
        if (level instanceof ServerLevel serverLevel) {
            serverLevelBiConsumer.accept(this.dynamicGameEventListener, serverLevel);
        }

    }
    @Override
    public @NotNull Data getVibrationData() {
        return vibrationData;
    }
    public void handleEntityEvent(byte value) {
        if (value == 4) {
            this.meleeAttackTicksAnimation = 10;
        }else if (value == 6) {
            this.earAnimationTick = 10;
        }else {
            super.handleEntityEvent(value);
        }
    }
    public int getEarAnimationTick(){
        return earAnimationTick;
    }
    @Override
    public @NotNull User getVibrationUser() {
        return vibrationUser;
    }
    @Override
    public void setTargetedLocation(ServerLevel serverLevel, BlockPos blockPos) {
        if (blockPos != BlockPos.ZERO){
            this.earAnimationTick = 10;
            this.level().broadcastEntityEvent(this, (byte)6);
            this.playSound(Ssounds.CHARGER_EARS.get());
        }
        entityData.set(ATTACK_POSITION,blockPos);
    }

    @Override
    public BlockPos getTargetLocation() {
        return entityData.get(ATTACK_POSITION);
    }

    @Override
    public PositionSource getPositionSource() {
        return new EntityPositionSource(this, this.getEyeHeight());
    }

    @Override
    public boolean hasUsableSlot(EquipmentSlot slot) {
        return slot != EquipmentSlot.FEET;
    }

    public class RushToSoundGoal extends Goal {

        private final Charger charger;
        private int checkTicks;

        public RushToSoundGoal(Charger charger) {
            this.charger = charger;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            return charger.getTarget() == null
                    && !charger.getTargetLocation().equals(BlockPos.ZERO);
        }

        @Override
        public boolean canContinueToUse() {
            return charger.getTarget() == null
                    && !charger.getNavigation().isDone()
                    && !charger.getTargetLocation().equals(BlockPos.ZERO);
        }

        @Override
        public void start() {
            checkTicks = 10;
            BlockPos pos = charger.getTargetLocation();

            charger.getNavigation().moveTo(
                    pos.getX() + 0.5,
                    pos.getY(),
                    pos.getZ() + 0.5,
                    1.5
            );
        }

        @Override
        public void tick() {

            if (charger.getNavigation().isDone()) {
                BlockPos pos = charger.getTargetLocation();

                charger.getNavigation().moveTo(
                        pos.getX() + 0.5,
                        pos.getY(),
                        pos.getZ() + 0.5,
                        1.5
                );
            }

            if (--checkTicks <= 0) {

                checkTicks = 10;

                List<LivingEntity> entities = charger.level().getEntitiesOfClass(
                        LivingEntity.class,
                        charger.getBoundingBox().inflate(2), living -> {return Utilities.TARGET_SELECTOR.Test(living);}
                );

                if (!entities.isEmpty()) {
                    charger.setTarget(entities.get(0));
                    stop();
                }
            }
            if (charger.blockPosition().closerThan(charger.getTargetLocation(), 2.0)) {
                charger.getEntityData().set(Charger.ATTACK_POSITION, BlockPos.ZERO);
                stop();
            }
        }

        @Override
        public void stop() {
            charger.getNavigation().stop();
            charger.playMeleeAnimation();
            if (level() instanceof ServerLevel serverLevel){
                this.charger.setTargetedLocation(serverLevel,BlockPos.ZERO);
            }
            List<LivingEntity> entities = charger.level().getEntitiesOfClass(
                    LivingEntity.class,
                    charger.getBoundingBox().inflate(2), living -> {return Utilities.TARGET_SELECTOR.Test(living);}
            );

            if (!entities.isEmpty()) {
                charger.setTarget(entities.get(0));
            }
        }
    }
}
