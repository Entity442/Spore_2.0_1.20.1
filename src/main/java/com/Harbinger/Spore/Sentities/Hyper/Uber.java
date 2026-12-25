package com.Harbinger.Spore.Sentities.Hyper;

import com.Harbinger.Spore.ExtremelySusThings.Utilities;
import com.Harbinger.Spore.Sentities.AI.AOEMeleeAttackGoal;
import com.Harbinger.Spore.Sentities.BaseEntities.Hyper;
import com.Harbinger.Spore.Sentities.BaseEntities.Infected;
import com.Harbinger.Spore.Sentities.BaseEntities.UtilityEntity;
import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Ssounds;
import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public class Uber extends Hyper {
    private int HealAnimationTick;
    private int attackAnimationTick;
    private LivingEntity patient;
    public final List<MobEffectInstance> badEffects = new ArrayList<>();
    public Uber(EntityType<? extends Infected> type, Level level) {
        super(type, level);
    }
    public void setPatient(LivingEntity patient){
        this.patient = patient;
    }
    public LivingEntity getPatient(){
        return this.patient;
    }

    public List<MobEffectInstance> getEffects(){
        List<MobEffectInstance> values = new ArrayList<>();
        for (String s : SConfig.SERVER.uber_effects.get()){
            String[] val = s.split("\\|");
            MobEffect effect = ForgeRegistries.MOB_EFFECTS.getValue(new ResourceLocation(val[0]));
            if (effect != null){
                values.add(new MobEffectInstance(effect,Integer.parseUnsignedInt(val[1]), Integer.parseUnsignedInt(val[2])));
            }
        }
        return values;
    }
    public int getHealAnimationTick(){
        return HealAnimationTick;
    }
    public int getAttackAnimationTick(){
        return attackAnimationTick;
    }

    public void checkForPatients(){
        AABB aabb = this.getBoundingBox().inflate(12,2,12);
        List<Entity> entities = level().getEntities(this,aabb, entity -> {return entity instanceof LivingEntity livingEntity && (livingEntity instanceof UtilityEntity || livingEntity instanceof Infected);});
        if (entities.isEmpty()){
            return;
        }
        for (Entity entity : entities){
            if (entity instanceof LivingEntity livingEntity && livingEntity.getHealth() < livingEntity.getMaxHealth()){
                if (livingEntity instanceof Matriarch){
                    continue;
                }
                setPatient(livingEntity);
                break;
            }
        }
    }
    public void InjectMedicine(List<MobEffectInstance> effects){
        LivingEntity entity = this.getPatient();
        if (entity != null){
            List<MobEffectInstance> ailments = new ArrayList<>();
            entity.heal(entity.getMaxHealth() * 0.2f);
            for (MobEffectInstance instance : effects){
                entity.addEffect(instance);
            }
            for (MobEffectInstance instance : entity.getActiveEffects()){
                if (!instance.getEffect().isBeneficial()){
                    ailments.add(instance);
                }
            }
            for (MobEffectInstance instance : ailments){
                entity.removeEffect(instance.getEffect());
                badEffects.add(instance);
            }
            this.HealAnimationTick = 10;
            this.level().broadcastEntityEvent(this, (byte)4);
            this.playSound(Ssounds.INEBRIATER_INJECT.get());
            setPatient(null);
        }
    }
    public void handleEntityEvent(byte value) {
        if (value == 4) {
            this.HealAnimationTick = 10;
        }if (value == 5) {
            this.attackAnimationTick = 10;
        } else {
            super.handleEntityEvent(value);
        }
    }
    @Override
    public List<? extends String> getDropList() {
        return SConfig.DATAGEN.uber_loot.get();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, SConfig.SERVER.uber_hp.get() * SConfig.SERVER.global_health.get())
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.ATTACK_DAMAGE, SConfig.SERVER.uber_damage.get() * SConfig.SERVER.global_damage.get())
                .add(Attributes.ARMOR, SConfig.SERVER.uber_armor.get() * SConfig.SERVER.global_armor.get())
                .add(Attributes.FOLLOW_RANGE, 32)
                .add(Attributes.ATTACK_KNOCKBACK, 1);
    }
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(2, new FollowPatientGoal(this, 1.5, 4.0f, 2.0f));
        this.goalSelector.addGoal(3, new AOEMeleeAttackGoal(this ,1.2,true, 1.2 ,3, livingEntity -> {return TARGET_SELECTOR.test(livingEntity);}));
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        super.registerGoals();
    }
    @Override
    public boolean doHurtTarget(Entity entity) {
        applyStoredEffects(entity);
        stealPositiveEffects(entity);
        this.attackAnimationTick = 10;
        this.level().broadcastEntityEvent(this, (byte)5);
        return super.doHurtTarget(entity);
    }
    public void applyStoredEffects(Entity entity){
        if (!(entity instanceof LivingEntity livingEntity)){
            return;
        }
        if (badEffects.isEmpty()){
            return;
        }
        MobEffectInstance instance = badEffects.get(random.nextInt(badEffects.size()));
        livingEntity.addEffect(instance);
        badEffects.remove(instance);
    }
    public void stealPositiveEffects(Entity entity){
        if (!(entity instanceof LivingEntity livingEntity)){
            return;
        }
        List<MobEffect> effects = new ArrayList<>();
        for (MobEffectInstance instance : livingEntity.getActiveEffects()){
            MobEffect effect = instance.getEffect();
            ResourceLocation id = ForgeRegistries.MOB_EFFECTS.getKey(effect);
            if (effect.isBeneficial() && id != null && !SConfig.SERVER.uber_blacklist.get().contains(id.toString())){
                effects.add(effect);
                this.addEffect(instance);
            }
        }
        if (effects.isEmpty()){
            return;
        }
        for (MobEffect effect : effects){
            livingEntity.removeEffect(effect);
        }
        this.HealAnimationTick = 10;
        this.level().broadcastEntityEvent(this, (byte)4);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.HealAnimationTick > 0) {
            --this.HealAnimationTick;
        }
        if (this.attackAnimationTick > 0) {
            --this.attackAnimationTick;
        }
        if (tickCount % 40 == 0 && !level().isClientSide){
            heal(1);
            checkForPatients();
            LivingEntity livingEntity = getPatient();
            if (livingEntity != null && (!livingEntity.isAlive())) {
                setPatient(null);
            }
            if (livingEntity != null){
                if (!livingEntity.isAlive()){
                    setPatient(null);
                }else {
                    if (livingEntity.distanceTo(this) < 8){
                        this.InjectMedicine(this.getEffects());
                    }
                }
            }
        }
    }

    public static class FollowPatientGoal extends Goal {
        private final Uber mob;
        private LivingEntity target;
        private final double speedModifier;
        private final float stopDistance;
        private final float startDistance;

        public FollowPatientGoal(Uber mob, double speedModifier, float startDistance, float stopDistance) {
            this.mob = mob;
            this.speedModifier = speedModifier;
            this.startDistance = startDistance;
            this.stopDistance = stopDistance;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            target = mob.getPatient();
            return target != null && target.isAlive() && mob.distanceTo(target) > startDistance;
        }

        @Override
        public boolean canContinueToUse() {
            return target != null && target.isAlive() && mob.distanceTo(target) > stopDistance;
        }

        @Override
        public void tick() {
            if (target != null && mob.tickCount % 20 == 0) {
                mob.getNavigation().moveTo(target, speedModifier);
            }
        }

        @Override
        public void stop() {
            target = null;
            mob.getNavigation().stop();
        }
    }

    protected SoundEvent getAmbientSound() {
        return Ssounds.UBER_AMBIENT.get();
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
}
