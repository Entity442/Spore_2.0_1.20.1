package com.Harbinger.Spore.Sentities.EvolvedInfected;

import com.Harbinger.Spore.Core.*;
import com.Harbinger.Spore.Sentities.AI.CustomMeleeAttackGoal;
import com.Harbinger.Spore.Sentities.AI.TransportInfected;
import com.Harbinger.Spore.Sentities.BaseEntities.EvolvedInfected;
import com.Harbinger.Spore.Sentities.BaseEntities.Infected;
import com.Harbinger.Spore.Sentities.Carrier;
import com.Harbinger.Spore.Sentities.EvolvingInfected;
import com.Harbinger.Spore.Sentities.Hyper.Ogre;
import com.Harbinger.Spore.Sentities.Projectile.ThrownBlockProjectile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class Brute extends EvolvedInfected implements Carrier, RangedAttackMob, EvolvingInfected {
    private static final EntityDataAccessor<Optional<BlockState>> DATA_CARRY_STATE = SynchedEntityData.defineId(Brute.class, EntityDataSerializers.OPTIONAL_BLOCK_STATE);
    public Brute(EntityType<? extends Infected> type, Level level) {
        super(type, level);
    }

    @Override
    public List<? extends String> getDropList() {
        return SConfig.DATAGEN.inf_brute_loot.get();
    }
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1,new TransportInfected<>(this,Mob.class, 1.1, List.of(MatriarchConfig.SERVER.ranged_users.get())));
        this.goalSelector.addGoal(2, new RangedAttackGoal(this,1.3,80,48){
            @Override
            public boolean canUse() {
                return super.canUse() && Brute.this.getCarriedBlock() != null && Brute.this.getTarget() != null && Brute.this.distanceToSqr(Brute.this.getTarget()) > 200.0D;
            }
        });
        this.goalSelector.addGoal(3, new CustomMeleeAttackGoal(this, 1.3, false) {
            @Override
            protected double getAttackReachSqr(LivingEntity entity) {
                return 3.0 + entity.getBbWidth() * entity.getBbWidth();
            }
        });

        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        super.registerGoals();
    }
    public void setCarriedBlock(@Nullable BlockState state) {

        this.entityData.set(DATA_CARRY_STATE, Optional.ofNullable(state));
    }

    @Nullable
    public BlockState getCarriedBlock() {
        return this.entityData.get(DATA_CARRY_STATE).orElse((BlockState)null);
    }


    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        BlockState blockstate = this.getCarriedBlock();
        if (blockstate != null) {
            tag.put("carriedBlockState", NbtUtils.writeBlockState(blockstate));
        }
    }

    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        BlockState blockstate = null;
        if (tag.contains("carriedBlockState", 10)) {
            blockstate = NbtUtils.readBlockState(this.level().holderLookup(Registries.BLOCK), tag.getCompound("carriedBlockState"));
            if (blockstate.isAir()) {
                blockstate = null;
            }
        }
        this.setCarriedBlock(blockstate);
    }

    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_CARRY_STATE, Optional.empty());
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> dataAccessor) {
        if (DATA_CARRY_STATE.equals(dataAccessor)){
            if (getCarriedBlock() != null){
                this.setItemSlot(EquipmentSlot.MAINHAND ,new ItemStack(getCarriedBlock().getBlock().asItem()));
            }else{
                this.setItemSlot(EquipmentSlot.MAINHAND,ItemStack.EMPTY);
            }
        }
        super.onSyncedDataUpdated(dataAccessor);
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
    public void tick() {
        super.tick();
        if (getCarriedBlock() == null && this.tickCount % 80 == 0 && !level().isClientSide()){
            this.setCarriedBlock(blocky());
        }
        this.tickHyperEvolution(this);
    }


    protected SoundEvent getAmbientSound() {
        return Ssounds.INF_PILLAGER_AMBIENT.get();
    }

    protected SoundEvent getDeathSound() {
        return Ssounds.INF_VILLAGER_DEATH.get();
    }


    protected SoundEvent getStepSound() {
        return SoundEvents.ZOMBIE_STEP;
    }

    protected void playStepSound(BlockPos p_34316_, BlockState p_34317_) {
        this.playSound(this.getStepSound(), 0.15F, 1.0F);
    }

    @Override
    public void performRangedAttack(LivingEntity livingEntity, float p_33318_) {
        if(!level().isClientSide && this.getCarriedBlock() != null) {
            ThrownBlockProjectile thrownBlockProjectile = new ThrownBlockProjectile(level(),this,10f,getCarriedBlock(),TARGET_SELECTOR);
            double dx = livingEntity.getX() - this.getX();
            double dy = livingEntity.getY() + livingEntity.getEyeHeight() - 1;
            double dz = livingEntity.getZ() - this.getZ();
            thrownBlockProjectile.moveTo(this.getX(),this.getY()+1.5,this.getZ());
            thrownBlockProjectile.shoot(dx, dy - thrownBlockProjectile.getY() + Math.hypot(dx, dz) * 0.05F, dz, 1f * 2, 12.0F);
            level().addFreshEntity(thrownBlockProjectile);
            this.setCarriedBlock(null);
        }
    }

    public BlockState blocky(){
        AABB aabb = this.getBoundingBox().inflate(0.2);
        for (BlockPos blockpos : BlockPos.betweenClosed(Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ), Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
            BlockState blockstate = this.level().getBlockState(blockpos);
            if (blockstate.getDestroySpeed(level(), blockpos) < 5 && blockstate.getDestroySpeed(level(), blockpos) >= 0) {
                level().destroyBlock(blockpos,false);
                return blockstate;
            }
        }
        return null;
    }

    @Override
    public void HyperEvolve(LivingEntity living) {
        Ogre ogre = new Ogre(Sentities.OGRE.get(),this.level());
        Collection<MobEffectInstance> collection = this.getActiveEffects();
        for(MobEffectInstance mobeffectinstance : collection) {
            ogre.addEffect(new MobEffectInstance(mobeffectinstance));
        }
        ogre.setKills(this.getKills());
        ogre.setEvoPoints(this.getEvoPoints()-SConfig.SERVER.min_kills_hyper.get());
        ogre.setCustomName(this.getCustomName());
        ogre.setPos(this.getX(),this.getY(),this.getZ());
        if (this.level() instanceof ServerLevel serverLevel)
            ogre.finalizeSpawn(serverLevel,serverLevel.getCurrentDifficultyAt(this.getOnPos()), MobSpawnType.CONVERSION,null,null);
        this.level().addFreshEntity(ogre);
        this.discard();
        EvolvingInfected.super.HyperEvolve(living);
    }
}
